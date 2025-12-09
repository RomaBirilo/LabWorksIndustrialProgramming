import java.io.Serializable;


public class TVSubscriber implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private String region;
    private String address;
    private String phone_number;
    private String contract_number;
    private String contract_date;
    private String payment;
    private String payment_date;


    TVSubscriber(String name, String region, String address,
                String phone_number, String contract_number,
                String contract_date, String payment, String payment_date){
        this.name = name;
        this.region = region;
        this.address = address;
        this.phone_number = phone_number;
        this.contract_number = contract_number;
        this.contract_date = contract_date;
        this.payment = payment;
        this.payment_date = payment_date;
    }

    public String getName() { return name; }
    public String getRegion() { return region; }
    public String getAddress() { return address; }
    public String getPhone_number() { return phone_number; }
    public String getContract_number() { return contract_number; }
    public String getContract_date() { return contract_date; }
    public String getPayment() { return payment; }
    public String getPayment_date() { return payment_date; }

    @Override
    public String toString() {
        return "TVSubscriber{" +
                "name='" + name + '\'' +
                ", region='" + region + '\'' +
                ", address='" + address + '\'' +
                ", phone_number='" + phone_number + '\'' +
                ", contract_number='" + contract_number + '\'' +
                ", contract_date='" + contract_date + '\'' +
                ", payment='" + payment + '\'' +
                ", payment_date='" + payment_date + '\'' +
                '}';
    }




}
