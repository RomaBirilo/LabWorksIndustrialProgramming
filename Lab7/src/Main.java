import java.time.ZoneId;
import java.util.Scanner;
import java.util.ArrayList;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.ResourceBundle;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.PropertyResourceBundle;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;

public class Main{

    private static final ResourceBundle.Control UTF8_CONTROL = new ResourceBundle.Control() {
        @Override
        public ResourceBundle newBundle(String baseName, Locale locale, String format,
                                        ClassLoader loader, boolean reload)
                throws IllegalAccessException, InstantiationException, IOException {
            String bundleName = toBundleName(baseName, locale);
            String resourceName = toResourceName(bundleName, "properties");
            try (InputStream stream = loader.getResourceAsStream(resourceName)) {
                if (stream == null) return null;
                try (InputStreamReader isr = new InputStreamReader(stream, java.nio.charset.StandardCharsets.UTF_8)) {
                    return new PropertyResourceBundle(isr);
                }
            }
        }
    };


    public static void main(String[] args) throws UnsupportedEncodingException{

        PrintStream out = new PrintStream(System.out, true, "UTF-8");
        String localeArg = args.length > 0 ? args[0] : "ru-RU";
        Locale locale = parseLocale(localeArg);

        ResourceBundle bundle = ResourceBundle.getBundle("Messages", locale, UTF8_CONTROL);

        ArrayList<Transport> transports = new ArrayList<>();
        String ch = "yes";
        DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm").withZone(ZoneId.systemDefault());
        Scanner in = new Scanner(System.in);

            while ("yes".equals(ch)) {
                out.println(bundle.getString("select.transport"));
                out.println("1." + bundle.getString("option.bus") + "("+bundle.getString("route.range.bus")+")");
                out.println("2." + bundle.getString("option.trolleybus") + "("+bundle.getString("route.range.trolleybus")+")");
                out.println("3." + bundle.getString("option.tram") + "("+bundle.getString("route.range.tram")+")");
                out.print(bundle.getString("prompt.input"));
                int num = in.nextInt();
                int interval = in.nextInt();
                int route_num = in.nextInt();

                try {
                    switch (num) {
                        case 1:
                            transports.add(new Bus(bundle.getString("option.bus"), interval, route_num));
                            break;
                        case 2:
                            transports.add(new Trolleybus(bundle.getString("option.trolleybus"), interval, route_num));
                            break;
                        case 3:
                            transports.add(new Tram(bundle.getString("option.tram"), interval, route_num));
                            break;
                    }
                }
                catch(IllegalArgumentException e){
                    out.println(e.getMessage());
                }

                out.print(bundle.getString("prompt.continue"));
                in.nextLine();
                ch = in.nextLine();
            }

        out.println(bundle.getString("your.transports"));
        for (Transport tr : transports) {
            out.println(tr.getName() + " " + tr.getInterval() + " " + tr.getRouteNumber() + " " + format.format(tr.getCreateTime()));
        }
        out.print(bundle.getString("prompt.break.select"));
        int route_num = in.nextInt();
        boolean first = true;
        for (Transport tr : transports) {

            if(first && tr.getRouteNumber() == route_num){
                tr.breakdown();
                first = false;
            }
            else if(tr.getRouteNumber() == route_num){
                tr.SetInterval(tr.getInterval() + 5);
            }
        }
        out.println(bundle.getString("your.transports"));
        for (Transport tr : transports) {
            if(tr.isBroken)
                out.println(tr.getName() + " " + tr.getInterval() + " " + tr.getRouteNumber() +  " " + format.format(tr.getCreateTime()) + bundle.getString("label.broken"));
            else
                out.println(tr.getName() + " " + tr.getInterval() + " " + tr.getRouteNumber() + " " + format.format(tr.getCreateTime()));
        }

        try {
            out.print(bundle.getString("prompt.filename"));
            in.nextLine();
            String filename = in.nextLine();
            Connector.WriteToFile(filename, transports);
            ArrayList<Transport> transports_from_file = new ArrayList<>();
            transports_from_file = (ArrayList<Transport>) Connector.ReadFromFile(filename);
            out.println(bundle.getString("transports.from.file") + filename);
            for (Transport tr : transports_from_file) {
                out.println(tr.getName() + " " + tr.getInterval() + " " + tr.getRouteNumber() + " " + format.format(tr.getCreateTime()));
            }
        }
        catch(IllegalArgumentException e){
            out.println(e.getMessage());
        }
    }

    private static Locale parseLocale(String tag) {
        if (tag == null || tag.isBlank()) return Locale.getDefault();
        String t = tag.replace('_', '-');
        String[] parts = t.split("-", 2);
        if (parts.length == 1) return new Locale(parts[0]);
        return new Locale(parts[0], parts[1]);
    }

}
