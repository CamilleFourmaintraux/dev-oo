package tp01;

import  java.util.Random;
class Irregular{
    private static final Random RAND = new Random();

    int[][] tab;

    Irregular(int[] lineSize){
        this.tab = new int[lineSize.length][];
        for (int i=0; i<lineSize.length; i+=1){
            tab[i]=new int[lineSize[i]];
        }
    }

    void randomFilling(){
        for (int l=0; l<this.tab.length; l+=1){
            for (int c=0; c<this.tab[l].length; c+=1){
                this.tab[l][c]=RAND.nextInt(10);
            }
        }
    }

    String display(){
        String affich="";
        for (int l=0; l<this.tab.length; l+=1){
            for (int c=0; c<this.tab[l].length; c+=1){
                affich+="["+tab[l][c]+"]";
            }
            affich+='\n';
        }
        return affich;
    }

    /*boolean isHere(int l, int element){
        for (int c=0; c<this.tab[l].length; c+=1){
                if (this.tab[l][c]==element){
                    return true;
                }
        }
        return false;
    }

    boolean isCommon(int element){
        for (int cpt=0; cpt<this.tab.length; cpt+=1){
            if (tab.isHere(cpt,element)==false){
                return false;
            }
        }
        return true;
    }*/

    boolean isCommon(int element){
        boolean here = false;
        for (int l=0; l<this.tab.length; l+=1){
            for (int c=0; c<this.tab[l].length; c+=1){
                if (this.tab[l][c]==element){
                    here = true;
                }
            }
            if (here==false){
                return false;
            }
        }
        return true;
    }

    boolean existCommon(){
        for(int cpt=0; cpt<10; ++cpt){
            if (isCommon(cpt)){
                return true;
            }
        }
        return false;
    }

}