public class Player extends Entity implements ICombat
{
    private boolean isCheater;
    private Weapon weapon;
    private Armor armor;

    Backpack backpack =new Backpack();


    public Player(String name, int health, int maxHealth,int mana,int maxMana, int power,int defence,int money)
    {
        super(name, health, maxHealth, mana, maxMana, power, defence,money);
        this.isCheater=false;
        this.weapon= new Weapon("Yumruk", 0, 0);
        this.armor= new Armor("Tshirt" , 0 , 0);
    }

    private class Backpack

    {
        private int healthPotionCount;
        private int manaPotionCount;

        public Backpack()
        {
            this.healthPotionCount = 3;//Varsayılan olarak 3 İksir ile oluştur.
            this.manaPotionCount= 3;
        }

        public void usePotion() throws InvalidMoveException// anlık canı 20 arttıran ve 1 iksiri kullanan komut
        {
            if(healthPotionCount>0)
            {
                System.out.println(backpack.healthPotionCount+ " tane can iksirin var.");
                healthPotionCount--;//iksir sayısını azalt.
                setHealth(getHealth()+20);//Oyuncunun canını 20 arttır.
                System.out.println("1 can iksirini kullanıyorsun.");
                if (getHealth()>getMaxHealth())
                {
                    setHealth(getMaxHealth());
                    System.out.println("Gluk Gluk... Tüh! İksirini verimli kullanamadın.");// :(
                }
                else
                {
                    System.out.println("Gluk Gluk... İksir Canını arttırdı");//:D
                }
                System.out.println(backpack.healthPotionCount+ " tane iksirin kaldı.");
                System.out.println();
            }
            else
            {
                throw new InvalidMoveException("İksirin Kalmamış.");
            }

        }
        public void addPotion()
        {
            healthPotionCount++;

        }

        public void useManaPotion ()throws InvalidMoveException
        {
            if(manaPotionCount>0)
            {
                System.out.println(backpack.manaPotionCount+ " tane mana iksirin var.");
                manaPotionCount--;//iksir sayısını azalt.
                setMana(getMana()+40);//Oyuncunun manasını 40 arttır.
                System.out.println("1 mana iksirini kullanıyorsun.");
                if (getMana()>getMaxMana())
                {
                    setMana(getMaxMana());
                    System.out.println("Gluk Gluk... Tüh! İksirini verimli kullanamadın.");// :(
                }
                else
                {
                    System.out.println("Gluk Gluk... İksir Mananı arttırdı");//:D
                }
                System.out.println(backpack.manaPotionCount+ " tane mana iksirin kaldı.");
                System.out.println();
            }
            else
            {
                throw new InvalidMoveException("İksirin Kalmamış.");
            }
        }
        public void addManaPotion()
        {
            manaPotionCount++;
        }
    }

    public void attack(Entity target)
    {
        int damageDealt= calculateDamage(false, target);
        target.takeDamage( damageDealt);
        System.out.println( this.getName() + ", " + target.getName() + "'ya saldırdı.");
            System.out.println( target.getName() + "'ın canı "+ damageDealt + " kadar hasar yiyerek " + target.getHealth() + "'e düştü.");
        kickCheater(target);
    }

    public void attack(Entity target, boolean isCritical)
    {
        int damageDealt = calculateDamage(isCritical, target);
        if(isCritical && spendMana(20))//Kritik vuruş ve mananın yeterli(yeterli var ise mana harcanarak) olup olmadığı kontrolü yapılır.
        {
                System.out.println("Kritik bir vuruş için 20 mana harcadın.");//Harcadığı manayı oyuncuya belirtir.
                target.takeDamage(damageDealt);//toplam hasarı 1.25 ile çarpıp o değeri yuvarlayarak hasar ve silah hasarının toplam hasarını verir.
                System.out.println( this.getName() + ", " + target.getName() + "'ya kritik bir hasar verdi.");
                System.out.println( target.getName() + "'ın canı "+ damageDealt +" kadar hasar yiyerek " + target.getHealth() + "'e düştü.");

        }
        else
        {
            if (isCritical)
            {
                System.out.println("Yetersiz manan var kritik yerine normal saldırdın!");
            }
            target.takeDamage( damageDealt);//toplam hasar verilir.
            System.out.println( this.getName() + ", " + target.getName() + "'ya saldırdı.");
            System.out.println( target.getName() + "'ın canı "+ damageDealt +" kadar hasar yiyerek " + target.getHealth() + "'e düştü.");

        }
        kickCheater(target);
    }

    public void heal()throws InvalidMoveException
    {
        backpack.usePotion();
        System.out.println(toString());//Oyuncu bilgilerini aktar.
    }

    public void heal(Entity target)//oyundaki gizli iyileşme hilesinin fonksiyonu
    {
        isCheater=true;
        setHealth(1000);
        System.out.println(toString());
        System.out.println("Ne bu menüyü nerden buldun... Yoksa sen HİLE Mİ YAPTIN!!!!!!");
        System.out.println("Sana bir şans veriyorum o" + target.getName()+ "'ni öldürdün öldürdün.");
        System.out.println("Yoksa bu oyunda yerin yok!");

    }

    public void manaRegen() throws InvalidMoveException
    {
        backpack.useManaPotion();
        System.out.println(toString());
    }

    public void addHealPotion()
    {
        backpack.addPotion();
        System.out.println("1 can iksiri elde ettiniz.");
    }
    public void addManaRegenPotion()
    {
        backpack.addManaPotion();
        System.out.println("1 mana iksiri elde ettiniz.");
    }

    public void kickCheater(Entity target)
    {
        if (isCheater && target.isAlive())//hilecinin hile yapmasına rağmen kazanma durumu öğrenilir.
        {
            System.out.println("Hileyle bile oyunu kazanamıyorsun HAHAHAHA!");
            System.out.println("Ben hileyle bile tekte kazanamayan bir oyuncuyu oyunumda istemem.");
            System.out.println("Hadi ikile şimdi.");

            System.exit(0);//oyun kapatılır.
        }
    }

    public void wearWeapon(Weapon weapon)
    {
        this.weapon = weapon;//silahı kuşanır.
    }

    public void wearArmor(Armor armor)
    {
        this.armor = armor;//zırhı kuşanır.
        System.out.println("zırh kuşanıldı.");

    }

    public int calculateDamage(boolean isCritical,Entity target)
    {
        float totalDamage;
        int totalPower = getPower()+ weapon.getDamageBonus();//Toplam güç hesaplanır
        if (isCritical)
        {

            totalDamage = (float)(totalPower*1.25);//Kritikse hasar 1.25 ile çarpılır.

        }
        else
        {
            totalDamage = (float)(totalPower);
        }
        float totalDefence = (float)(target.getTotalDefence()*0.7);//Giyilen zırhın bonusunun 0.7'si defans olarak hesaplanır.
        return Math.round(totalDamage-totalDefence);// Hasar ile defans birbirinden çıkarılıp yuvarlanır.
    }
    @Override
    public int getTotalDefence()
    {
        if (this.armor != null)
        {
            return this.getDefence()+this.armor.getDefenceBonus();
        }
        return this.getDefence();
    }

}