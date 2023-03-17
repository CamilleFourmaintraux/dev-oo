package tp02;

class DicePlayer{
    private String name;
    private int totalValue=0;
    private int nbrDiceRolls=0;

    public DicePlayer(String name){
        this.name=name;
    }

    public void play(Dice dice){
        dice.roll();
        this.totalValue+=dice.getValue();
        this.nbrDiceRolls+=1;
    }

    public String toString(){
        return this.name+": "+this.totalValue+" points en "+this.nbrDiceRolls+" coups.";
    }

    public String getName(){
        return this.name;
    }

    public int getTotalValue(){
        return this.totalValue;
    }

    public int getNbrDiceRolls(){
        return this.nbrDiceRolls;
    }
}