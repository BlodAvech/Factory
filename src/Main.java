import Factory.DareFactory;
import Factory.RadianceFactory;

public class Main
{
    public static void main(String[] args) {

        RadianceFactory radianceFactory = new RadianceFactory();
        DareFactory dareFactory = new DareFactory();

        Client client = new Client();

        client.CreateCreeps(dareFactory , radianceFactory);
    }
}