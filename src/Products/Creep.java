package Products;

import Factory.Factory.FactoryType;

public abstract class Creep
{

    private String name;
    private FactoryType type;


    public Creep(String name)
    {
        this.name = name;
    }

    public FactoryType getType() {
        return type;
    }

    public void setType(FactoryType type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract void Attack();

    @Override
    public String toString() {
        return getType().toString() + " " + getName();
    }
}
