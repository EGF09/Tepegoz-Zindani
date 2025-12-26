public class Enemy extends Entity implements ICombat
{


    public Enemy(String name, int health, int maxHealth, int mana,int maxMana, int power,int defence,int money)
    {
        super(name ,health ,maxHealth ,mana, maxMana, power,defence,money);

    }


    public void attack(Entity target)
    {
        int damageDealt = calculateDamage(false, target);
        System.out.println();
        System.out.println("Sıra " + this.getName() + "'da!");
        target.takeDamage(damageDealt);
        System.out.println( this.getName() + ", " + target.getName() + "'ya saldırdı.");
        System.out.println( target.getName() + "'ın canı "+ damageDealt +" kadar hasar yiyerek " + target.getHealth() + "'e düştü.");
        System.out.println();

    }

    public int calculateDamage(boolean isCritical,Entity target)
    {
        float totalDamage = (float) (getPower());
        float totalDefence = (float)(target.getTotalDefence()*0.7);//defansın 0.7'si total defans olarak hesaplanır.
        return Math.round(totalDamage-totalDefence);// hasar ile defans birbirinden çıkarılıp yuvarlanır.
    }
}