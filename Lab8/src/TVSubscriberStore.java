import java.util.*;
import java.io.*;

public class TVSubscriberStore implements Closeable {
    private  RandomAccessFile data_raf;
    private  File data_file;
    private  String index_field;
    private  TreeMap<String, List<Long>> index = new TreeMap();

    TVSubscriberStore(String file_name, String index_field) throws IOException{
        if (!"region".equals(index_field) && !"payment".equals(index_field) && !"payment_date".equals(index_field)) {
            throw new IllegalArgumentException("Index must be one of: region, payment, payment_date");
        }
        this.index_field = index_field;
        this.data_file = new File(file_name+".bin");
        this.data_raf = new RandomAccessFile(this.data_file, "rw");
        RebuildIndex();
    }

    private byte[] serializeToBytes(TVSubscriber s) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try (ObjectOutputStream oos = new ObjectOutputStream(baos)) {
            oos.writeObject(s);
            oos.flush();
        }
        return baos.toByteArray();
    }

    private TVSubscriber deserializeFromBytes(byte[] b) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(b))) {
            Object obj = ois.readObject();
            return (TVSubscriber) obj;
        }
    }

    private String getKey(TVSubscriber subscriber){
        switch(index_field){
            case "region": return subscriber.getRegion();
            case "payment": return subscriber.getPayment();
            case "payment_date": return subscriber.getPayment_date();
            default: return "";
        }
    }

    private void addToIndex(TVSubscriber subscriber, long offset){
        String key = getKey(subscriber);
        this.index.computeIfAbsent(key, k -> new ArrayList<>()).add(offset);
    }

    private TVSubscriber readAtOffset(long offset) throws IOException, ClassNotFoundException{
        this.data_raf.seek(offset);
        boolean active;
        try{
            active = this.data_raf.readBoolean();
        }
        catch(EOFException eof) {
            return null;
        }
        if(!active)
            return null;
        int size = this.data_raf.readInt();
        if(size < 0)
            throw new IllegalArgumentException("Negative length at offset " + offset);

        byte[] s = new byte[size];
        this.data_raf.readFully(s);
        try {
            return deserializeFromBytes(s);
        }
        catch(ClassNotFoundException cnf){
            return null;
        }
    }


    public void WriteToFile(List<TVSubscriber> subscribers) throws IOException {
        for(TVSubscriber s : subscribers){
            byte[] bytes = serializeToBytes(s);
            long offset = this.data_raf.length();
            this.data_raf.seek(offset);
            this.data_raf.writeBoolean(true);
            this.data_raf.writeInt(bytes.length);
            this.data_raf.write(bytes);
            addToIndex(s,offset);
        }
    }

    public List<TVSubscriber> ReadFromFile() throws IOException, ClassNotFoundException{
        List<TVSubscriber> subscribers = new ArrayList<>();
        long pos = 0;
        long length = this.data_raf.length();
        while(pos < length){
            this.data_raf.seek(pos);

            boolean active;
            try{
                active = this.data_raf.readBoolean();
            }
            catch(EOFException eof){
                break;
            }

            int size = this.data_raf.readInt();
            if(size < 0)
                throw new IllegalArgumentException("Negative length at pos " + pos);

            byte[] s = new byte[size];
            this.data_raf.readFully(s);

            if(active){
                subscribers.add(deserializeFromBytes(s));
            }
            pos = this.data_raf.getFilePointer();

        }

        return subscribers;
    }

    public void RebuildIndex() throws IOException{
        this.index.clear();
        List<TVSubscriber> subscribers = new ArrayList<>();
        long pos = 0;
        long length = this.data_raf.length();
        while(pos < length) {
            this.data_raf.seek(pos);

            boolean active;
            try {
                active = this.data_raf.readBoolean();
            } catch (EOFException eof) {
                break;
            }

            int size = this.data_raf.readInt();
            if (size < 0)
                throw new IOException("Negative length at pos " + pos);

            byte[] s = new byte[size];
            this.data_raf.readFully(s);

            if (active) {
                TVSubscriber subs;
                try {
                    subs = deserializeFromBytes(s);
                    String key = getKey(subs);
                    index.computeIfAbsent(key == null ? "" : key, k -> new ArrayList<>()).add(pos);
                }
                catch (ClassNotFoundException cnf) {
                }
            }
            pos = this.data_raf.getFilePointer();

        }
    }

    public List<TVSubscriber> GetByOrderIndex(boolean order) throws  ClassNotFoundException{
        List<TVSubscriber> subscribers = new ArrayList<>();
        NavigableSet<String> keys = order ? this.index.navigableKeySet() : this.index.descendingKeySet();
        for(String key : keys){
            List<Long> offsets = this.index.get(key);
            if(offsets.isEmpty())
                continue;
            for(long offset : offsets){
                try{
                    subscribers.add(readAtOffset(offset));
                }
                catch(IOException e){
                    throw new IllegalArgumentException(e.getMessage());
                }
            }
        }
        return subscribers;
    }

    public List<TVSubscriber> FindByIndex(String ind) throws ClassNotFoundException{
        List<TVSubscriber> subscribers = new ArrayList<>();
        List<Long> offsets = this.index.get(ind);
        for(long offset : offsets){
            try{
                subscribers.add(readAtOffset(offset));
            }
            catch(IOException e){
                throw new IllegalArgumentException(e.getMessage());
            }
        }
        return subscribers;
    }

    public List<TVSubscriber> FindByIndexGreater(String key, boolean inclusive) throws IOException, ClassNotFoundException {
        List<TVSubscriber> subscribers = new ArrayList<>();
        NavigableMap<String, List<Long>> tail = inclusive ? index.tailMap(key, true) : index.tailMap(key, false);
        for (Map.Entry<String, List<Long>> e : tail.entrySet()) {
            for (Long off : e.getValue()) {
                subscribers.add(readAtOffset(off));
            }
        }
        return subscribers;
    }

    public  List<TVSubscriber> FindByIndexLess(String givenKey, boolean inclusive) throws IOException, ClassNotFoundException {
        List<TVSubscriber> subscribers = new ArrayList<>();
        NavigableMap<String, List<Long>> head = inclusive ? index.headMap(givenKey, true) : index.headMap(givenKey, false);
        for (Map.Entry<String, List<Long>> e : head.entrySet()) {
            for (Long off : e.getValue()) {
                subscribers.add(readAtOffset(off));
            }
        }
        return subscribers;
    }



    public void DeleteByIndex(String ind) throws IOException{
        List<TVSubscriber> subscribers = new ArrayList<>();
        List<Long> offsets = this.index.get(ind);
        for(long offset : offsets){
            this.data_raf.seek(offset);
            boolean active;
            try{
                active = this.data_raf.readBoolean();
            }
            catch(EOFException eof){
                continue;
            }
            if(!active)
                continue;
            this.data_raf.seek(offset);
            this.data_raf.writeBoolean(false);
        }
        index.remove(ind);
    }

    @Override
    public void close() throws IOException {
        try {
            this.data_raf.close();
        }
        catch (IOException e) {
            throw new IllegalArgumentException("Can't to close the file");
        }
    }
}
