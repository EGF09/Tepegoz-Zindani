public class Dungeon
{
    private String[][] map;
    private int playerX;
    private int playerY;
    private final int MAP_SIZE = 9;

    public Dungeon()
    {
        this.map = new String[9][9];
        this.playerX = 1;
        this.playerY = 1;

        for (int i = 0; i < MAP_SIZE; i++)
        {
            for (int j = 0; j < MAP_SIZE; j++)
            {
                if ((i == 1) && j == 1)
                {
                    this.map[i][j] = "  üs   ";
                    continue;
                }
                if ((i == 2 && j == 1) || (i == 2 && j == 4))
                {
                    this.map[i][j] = "Goblin ";
                    continue;
                }
                if (i == 5 && j == 4)
                {
                    this.map[i][j] = " Kurt  ";
                    continue;
                }
                if (i == 6 && j == 4)
                {
                    this.map[i][j] = "Market ";
                    continue;
                }
                if (i == 7 && j == 7)
                {
                    this.map[i][j] = "TEPEGÖZ";
                    continue;
                }
                this.map[i][j] = "[--x--]";

            }

        }
    }

    public void printMap(){
        for (int i = 0; i < MAP_SIZE; i++)
        {
            for (int j = 0; j < MAP_SIZE; j++)
            {
                if(i==this.playerY&&j==this.playerX)
                {
                    System.out.print(" o<--<  ");
                }
                else
                {
                    System.out.print(map[i][j]+" ");
                }
            }
            System.out.println();
        }
        System.out.println();
        System.out.println();
    }

    public String movePlayer(String direction)//hareket ettir. ve konum bilgisi gönder.
    {
        int newX = playerX;
        int newY = playerY;

        if (this.playerY==6 && this.playerX==4)
        {
            this.map[this.playerY][this.playerX]= "Market ";
        }
        else if (this.playerY==1 && this.playerX==1)
        {
            this.map[this.playerY][this.playerX]= "  üs   ";
        }
        else
        {
            this.map[this.playerY][this.playerX] = "[--x--]";
        }

        String temp = "";



        switch (direction)//hareket ettir.
        {
            case "W":
            case "w":
                newY--;
                break;
            case "S":
            case "s":
                newY++;
                break;
            case "A":
            case "a":
                newX--;
                break;
            case "D":
            case "d":
                newX++;
                break;
            default:
                System.out.println("lütfen W(yukarı), A(sol), S(aşağı), D(sağ) değerlerinden birini giriniz");
        }
        if ((newX<0 || newX>8)||(newY<0|| newY>8))//duvara çarpma ihtimali göz önüne alınır.
        {
            newX = playerX;
            newY = playerY;
            System.out.println("Duvara Tosladın!");
        }
        else
        {
            this.playerX=newX;
            this.playerY=newY;
            temp = this.map[playerY][playerX];
            this.map[playerY][playerX]= " o<--<  ";

        }
        return switch (temp)//konum bildirme.
        {
            case "Goblin " -> "fight_goblin";
            case " Kurt  " -> "fight_wolf";
            case "TEPEGÖZ" -> "fight_boss";
            case "Market " -> "market";
            default -> "safe";
        };
    }

}