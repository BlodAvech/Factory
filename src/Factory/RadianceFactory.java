package Factory;

import Products.Melee;
import Products.Ranger;
import Products.Creep;
import Products.Siege;

public class RadianceFactory extends Factory
{
    @Override
    protected Creep createCreepInternal(CreepType type) {
        return switch (type)
        {
            case MELEE -> new Melee("Melee");
            case RANGER -> new Ranger("Ranger");
            case SIEGE -> new Siege("Siege");
        };
    }

    @Override
    protected FactoryType getFactoryType() {
        return FactoryType.RADIANCE;
    }
}
