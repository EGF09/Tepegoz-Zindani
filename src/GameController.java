import java.util.InputMismatchException;
import java.util.Scanner;


public class GameController
{
    private Player player;
    private Dungeon dungeon;
    private Scanner scanner;


    public GameController()
    {
        player = new Player("Oyuncu",100,100,100,100,15,10,100);
        dungeon = new Dungeon();
        scanner = new Scanner(System.in);
    }

    public void run()
    {
        String direction;
        String locationInfo;
        while (player.isAlive())
        {
            dungeon.printMap();
            pressEnter();

            System.out.print("Lütfen hareket edeceğiniz yönü seçiniz (W,A,S,D):");
            cleanInputBuffer();
            direction = scanner.nextLine();
            System.out.println();
            System.out.println();

            locationInfo = dungeon.movePlayer(direction);

            switch (locationInfo)//bulunulan konumdaki varlık kontrol edilir.
            {

                case "fight_goblin":
                    startBattle(new Enemy("Goblin", 110,110,50,50,10,10,100));
                    break;
                case "fight_wolf":
                    startBattle(new Enemy("Kurt",120,120, 70,70, 15,10,250));
                    break;
                case "fight_boss":
                    startBattle(new Enemy("TEPEGÖZ",400,400, 120,120,30,15,500));
                    break;
                case "market":
                    openMarket();
                    break;
                case "safe":
                    System.out.println("Güvenli bir şekilde hareket ettin.");
                    break;
            }

        }
        System.out.println("Zindanın karanlığında kayboldun.");
    }

    private void startBattle(Enemy enemy)
    {
        System.out.println("Karşına vahşi bir " + enemy.getName());
        while (player.isAlive()&& enemy.isAlive())
        {
            pressEnter();
            battleMenu(enemy);
            if (!enemy.isAlive())
            {
                if (enemy.getName().equals("TEPEGÖZ"))
                {
                    System.out.println("TEBRİKLER! Zindanı kötü canavarlardan arındırdın.");
                    System.exit(0);//oyunun bitişi ve oyundan çıkış
                }

                System.out.println(enemy.getName()+" canavarınının üstünü arıyorsun...");
                player.setMoney(player.getMoney()+enemy.getMoney());//paranı artırır
                pressEnter();
                System.out.println(enemy.getName()+" canavarının üstünden "+ enemy.getMoney()+ " altın sikkesi çıktı.");
                pressEnter();
                System.out.println("Artık "+ player.getMoney()+" altın sikken var.");
                pressEnter();


                int chance =(int) (Math.random()*100);


                if (chance<30)
                {
                    player.addHealPotion();
                    System.out.println(enemy.getName() + " canavarının üstünde bir can iksiri buldun.");
                }
                else if (chance>30&& chance<50)
                {
                    player.addManaRegenPotion();
                    System.out.println(enemy.getName() + " canavarının üstünde bir mana iksiri buldun.");
                }
                break;
            }
            enemy.attack(player);

            if (!player.isAlive())
            {
                break;
            }
        }
        System.out.println("Savaş bitti!");
        System.out.println();
        if (player.isAlive())
        {
            System.out.println("Savaşı " + player.getName() + " Kazandı!!!");
            pressEnter();
        }
        else
        {
            System.out.println("Savaşı " + enemy.getName() + " Kazandı!!!");
            pressEnter();
        }
    }
    private void battleMenu(Enemy enemy)
    {
        boolean isInLoop = true;


        System.out.println(player.toString());

        System.out.println(enemy.toString());


        System.out.println("İşte senin zamanın!");

        System.out.println("1-Normal Saldır.");

        System.out.println("2-Kritik At.");

        System.out.println("3-Can iksiri iç.");

        System.out.println("4-Mana iksiri iç.");

        System.out.println("5-Oyundan Çık.");


        while (isInLoop) {

            try
            {
                int choice =-1;

                cleanInputBuffer();
                String input = scanner.nextLine();
                try
                {
                choice= Integer.parseInt(input);
                }
                catch (NumberFormatException e)
                {
                    System.out.println("Lütfen geçerli bir sayı giriniz.");
                    continue;
                }
                    switch (choice) {
                        case 1:
                            player.attack(enemy);
                            isInLoop = false;
                            break;
                        case 2:
                            player.attack(enemy, true);
                            isInLoop = false;
                            break;
                        case 3:
                            try {
                                player.heal();
                                isInLoop = false;
                            } catch (InvalidMoveException e) {
                                System.out.println(e.getMessage());
                            }
                            break;
                        case 4:
                            try {
                                player.manaRegen();
                                isInLoop = false;
                            } catch (InvalidMoveException e) {
                                System.out.println(e.getMessage());
                            }
                            break;
                        case 5:
                            System.exit(0);
                            isInLoop = false;
                            break;
                        case 99:
                            player.heal(enemy);
                            isInLoop = false;
                            break;
                        default:
                            System.out.println("Lütfen doğru bir değer girin.");
                            break;
                    }
            }
            catch (InputMismatchException e)
            {
                    System.out.println("Lütfen bir sayı girin.");
                    scanner.nextLine();
            }
        }
    }

    private void openMarket()
    {
        String input;
        int choice=1;

        System.out.println("Hoşgeldin Yolcu, Markete hoşgeldin!");
       pressEnter();
        System.out.println("O "+ player.getMoney()+"cık altınla ne alacaksın bakalım?");

        while (choice != 5)
        {
            System.out.println("1- Can iksiri - 50 Altın");
            System.out.println("2- Mana iksiri - 100 Altın");
            System.out.println("3- Kılıç - 250 Altın");
            System.out.println("4- Çelik Yelek - 250 Altın");
            System.out.println("5- Çıkış");

            input=scanner.nextLine();
            try
            {
                choice= Integer.parseInt(input);}
            catch (NumberFormatException e)
            {
                System.out.println("Lütfen geçerli bir sayı giriniz.");
                continue;
            }
            switch (choice)
            {
                case 1:
                    if (player.getMoney()>= 50)
                    {
                        player.setMoney(player.getMoney()-50);
                        player.addHealPotion();
                    }
                    else
                    {
                        System.out.println("Para bul da gel!");
                    }
                    break;
                case 2:
                    if (player.getMoney()>= 100)
                    {
                        player.setMoney(player.getMoney()-100);
                        player.addManaRegenPotion();
                    }
                    else
                    {
                        System.out.println("Para bul da gel!");
                    }
                    break;
                case 3:
                    if (player.getMoney()>= 250)
                    {
                        player.setMoney(player.getMoney()-250);
                        player.wearWeapon(new Weapon("Kılıç", 250,20));

                        System.out.println("Kılıcı alıp üstüne kuşandın.");
                    }
                    else
                    {
                        System.out.println("Para bul da gel!");
                    }
                    break;
                case 4:
                    if (player.getMoney()>= 250)
                    {
                        player.setMoney(player.getMoney()-250);
                        player.wearArmor(new Armor("Çelik Yelek", 250,20));

                        System.out.println("Çelik Yeleği aldıp kuşandın.");
                    }
                    else
                    {
                        System.out.println("Para bul da gel!");
                    }
                    break;
                default:
                    System.out.println("Lütfen doğru bir değer giriniz.");
            }

        }
    }
    public void cleanInputBuffer()
    {
        try
        {
            while (System.in.available()>0);
        } catch (Exception e)
        {

        }
    }

    public void pressEnter()
    {
        System.out.println("Devam etmek için Enter'a bas...");
        scanner.nextLine();
    }
}