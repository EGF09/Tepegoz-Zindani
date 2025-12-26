public class Weapon extends Item
{
    private int damageBonus;

    public Weapon(String name, int price, int damageBonus)
    {
        super(name, price);
        this.damageBonus=damageBonus;
    }

    public int getDamageBonus()
    {
        return damageBonus;
    }

    @Override
    public void useItem(Player player)
    {
        player.wearWeapon(this);
    }
}