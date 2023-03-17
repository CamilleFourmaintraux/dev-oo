package tp02;

class OneDicePlayerGame{
    private static DicePlayer player = new DicePlayer("Camille");
    private static Dice dice6 = new Dice(6);
    public static void main(String[] args){
        //System.out.print("Entre un nom:");
        //DicePlayer player = new DicePlayer(readString());
        System.out.println("\nC'est parti !");
        while(player.getTotalValue()<20){
            player.play(dice6);
            System.out.println(player.toString());
        }
        player.play(dice6);
        System.out.println("Bravo !");
    }
}