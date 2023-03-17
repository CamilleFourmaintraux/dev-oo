package tp02;

class TwoDicePlayerGame{
    private static DicePlayer playerOne = new DicePlayer("Camille");
    private static DicePlayer playerTwo = new DicePlayer("Alice");
    private static Dice dice6 = new Dice(6);
    public static void main(String[] args){
        //System.out.print("Entre un nom:");
        //DicePlayer player = new DicePlayer(readString());
        System.out.println("\n"+playerOne.getName()+" vous jouez en premier !");
        while(playerOne.getTotalValue()<20){
            playerOne.play(dice6);
            System.out.println(playerOne.toString());
        }
        System.out.println("Bravo !");
        System.out.println("\n"+playerTwo.getName()+" c'est à votre tour !");
        while(playerTwo.getTotalValue()<20){
            playerTwo.play(dice6);
            System.out.println(playerTwo.toString());
        }
        System.out.println("Bien joué !");
        System.out.println("Le gagnant est "+winner().getName()+": "+winner().getTotalValue()+" points en "+winner().getNbrDiceRolls()+" coups.");
    }

    public static DicePlayer winner(){
        if (playerOne.getNbrDiceRolls()<playerTwo.getNbrDiceRolls()) return playerOne;
        else if ((playerOne.getNbrDiceRolls()>playerTwo.getNbrDiceRolls())) return playerTwo;
        else if (playerOne.getTotalValue()>playerTwo.getTotalValue())return playerOne;
        else return playerTwo;
    }

}

/*class TwoDicePlayerGame{
    private static DicePlayer playerOne;
    private static DicePlayer playerTwo;
    private static Dice dice6 = new Dice(6);
    public TwoDicePlayerGame(DicePlayer playerOne,DicePlayer playerTwo){
        this.playerOne=playerOne;
        this.playerTwo=playerTwo;
}

    public static void main(String[] args){
        //System.out.print("Entre un nom:");
        //DicePlayer player = new DicePlayer(readString());
        private static TwoDicePlayerGame TwoPlayer = new TwoDicePlayerGame(new DicePlayer("Camille"),new DicePlayer("Alice"));
        System.out.println("\n"+TwoPlayer.playerOne.getName()+" vous jouez en premier !");
        while(TwoPlayer.playerOne.getTotalValue()<20){
            TwoPlayer.playerOne.play(dice6);
            System.out.println(TwoPlayer.playerOne.toString());
        }
        System.out.println("Bravo !");
        System.out.println("\n"+TwoPlayer.playerTwo.getName()+" c'est à votre tour !");
        while(TwoPlayer.playerTwo.getTotalValue()<20){
            TwoPlayer.playerTwo.play(dice6);
            System.out.println(TwoPlayer.playerTwo.toString());
        }
        System.out.println("Bien joué !");
        System.out.println("Le gagnant est "+TwoPlayer.winner().getName()+": "+TwoPlayer.winner().getTotalValue()+" points en "+TwoPlayer.winner().getNbrDiceRolls()+" coups.");
    }

    public static DicePlayer winner(){
        if (this.playerOne.getNbrDiceRolls()<this.playerTwo.getNbrDiceRolls()) return this.playerOne;
        else if ((this.playerOne.getNbrDiceRolls()>this.playerTwo.getNbrDiceRolls())) return this.playerTwo;
        else if (this.playerOne.getTotalValue()>this.playerTwo.getTotalValue())return this.playerOne;
        else return this.playerTwo;
    }

}*/