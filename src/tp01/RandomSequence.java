package tp01;

import  java.util.Random;
class RandomSequence {
    public static void main(String[] args) {
        if(args.length<2) {
            System.out.println("No parameter");
            System.out.println("Correct usage : <nbElt> <maxVal> [INTEGER|REAL]");
        }else{
            final Random RAND = new Random();
            int nbr = Integer.parseInt(args[0]);
            String type;
            if (args.length==3){
                type = args[2];
            } else {
                type="INTEGER";
            }
            if (type.equals("INTEGER")){
                int max=Integer.parseInt(args[1]);
                for(int i=0; i<nbr; i+=1){
                    System.out.println(RAND.nextInt(max));
                }
            }else if (type.equals("REAL")){
                double max=Double.parseDouble(args[1]);
                for(int i=0; i<nbr; i+=1){
                    System.out.println(RAND.nextDouble(max));
                }
            }else{
                System.out.println("Parameter incorrect");
                System.out.println("Correct usage : <nbElt> <maxVal> [INTEGER|REAL]");
            }
        }
    }
}