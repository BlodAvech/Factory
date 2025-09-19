import Factory.DareFactory;
import Factory.Factory;
import Factory.RadianceFactory;
import Products.Creep;

public class Client
{
    public void CreateCreeps(DareFactory dareFactory , RadianceFactory radianceFactory)
    {
        Creep dareMelee = dareFactory.createCreeps(Factory.CreepType.MELEE);
        Creep radianceSiege = radianceFactory.createCreeps(Factory.CreepType.SIEGE);
        Creep dareRanger = dareFactory.createCreeps(Factory.CreepType.RANGER);

        System.out.println(dareMelee.toString());
        System.out.println(radianceSiege.toString());
        System.out.println(dareRanger.toString());
    }
}
