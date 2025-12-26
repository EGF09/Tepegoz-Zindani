public class Armor extends Item
{
    private int defenceBonus;

    public Armor(String name, int price, int defenceBonus)
    {
        super(name, price);
        this.defenceBonus=defenceBonus;
    }

    public int getDefenceBonus()
    {
        return defenceBonus;
    }

    @Override
    public void useItem(Player player)
    {
        player.wearArmor(this);
    }
}