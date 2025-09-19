package Factory;

import Products.Creep;

public abstract class Factory
{
    public enum FactoryType
    {
        RADIANCE, DARE
    }
    public enum CreepType
    {
        MELEE, RANGER, SIEGE
    }

    public Creep createCreeps(CreepType type)
    {
        Creep unit = createCreepInternal(type);
        unit.setType(getFactoryType());
        return unit;
    }

    protected  abstract Creep createCreepInternal(CreepType type);
    protected abstract FactoryType getFactoryType();
}
