public abstract class Item
{
    private String name;
    private int price;

    public Item(String name, int price)
    {
        this.name=name;
        this.price=price;
    }

    public abstract void useItem(Player player);
}