package tp02;

class NDicePlayerGame{
    private static DicePlayer[] plateau;
    private static Dice dice6 = new Dice(6);
    
    public NDicePlayerGame(int nbrPlayer){
        this.plateau = new DicePlayer[nbrPlayer];
        for(int cpt=0; cpt<nbrPlayer; cpt+=1){
            this.plateau[cpt]=new DicePlayer("Joueur_"+(cpt+1));
        }
    }

    public DicePlayer[] getPlayerList() {
        return this.plateau;
    }

    public static void playGame(DicePlayer player){
        while(player.getTotalValue()<20){
            player.play(dice6);
        }
    }

    public void winners(){
        int min=this.getPlayerList()[0].getNbrDiceRolls();
        for(int cpt=1; cpt<this.getPlayerList().length; cpt+=1){
            if (min>this.getPlayerList()[cpt].getNbrDiceRolls()) min=this.getPlayerList()[cpt].getNbrDiceRolls(); 
        }
        System.out.println("\nLes vainqueurs :");
        for(int cpt=0; cpt<this.getPlayerList().length; cpt+=1){
            if (this.getPlayerList()[cpt].getNbrDiceRolls()==min) System.out.println(this.getPlayerList()[cpt].toString());
        }
        
    }

    public static void main(String[] args){
        if(args.length==0) {
            System.out.println("No parameter");
        } else if (args[0].charAt(0)<'1'||args[0].charAt(0)>'9'){
            System.out.println("Incorrect parameter");
        } else {
            //int nbrPlayer = Keyboard.readInt("Saisir le nombre de joueur:");
            NDicePlayerGame game = new NDicePlayerGame(args[0].charAt(0)-48);
            for(int cpt=0; cpt<game.getPlayerList().length; cpt+=1){
                playGame(game.getPlayerList()[cpt]);
                System.out.println(game.getPlayerList()[cpt].toString());
            }
            game.winners();
        }
    }
}