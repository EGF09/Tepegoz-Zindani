public abstract class Entity
{
    private String name;
    private int health;
    private int maxHealth;
    private int mana;
    private int maxMana;
    private int power;
    private int defence;
    private int money;

    public Entity(String name, int health,int maxHealth, int mana, int maxMana, int power, int defence, int money)
    {
        this.name = name;
        this.health = health;
        this.maxHealth = maxHealth;
        this.mana=mana;
        this.maxMana=maxMana;
        this.power = power;
        this.defence = defence;
        this.money=money;
    }

    public abstract int calculateDamage(boolean isCritical,Entity target);

    public String getName()
    {
        return name;
    }

    public int getHealth()
    {
        return health;
    }

    public void setHealth(int health)
    {
        this.health = health;
    }

    public int getMaxHealth()
    {
        return maxHealth;
    }

    public int getMana()
    {
        return mana;
    }

    public void setMana(int mana)
    {
        this.mana = mana;
    }

    public int getMaxMana()
    {
        return maxMana;
    }

    public int getPower()
    {
        return power;
    }

    public int getDefence()
    {
        return defence;
    }

    public int getMoney()
    {
        return money;
    }

    public void setMoney(int money)
    {
        this.money = money;
    }

    public void takeDamage(int damage)
    {
        this.health -= damage;
        if(health < 0 )
        {
            health = 0;
        }
    }

    public boolean isAlive()
    {
        if (health>0)
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    public boolean spendMana(int requiredMana)
    {
        if (requiredMana<=getMana())
        {
            setMana(getMana()-requiredMana);
            return true;
        }
        else
        {
            return false;
        }
    }

    @Override
    public String toString()
    {
        return "İsim: "+ this.getName() + " Can: "+ getHealth() + "/" + getMaxHealth()+ " | Mana: " + getMana()+ "/" + getMaxMana();
    }

    public int getTotalDefence()
    {
        return this.getDefence();
    }
}