package tp01;

class UseIrregular{
    public static void main(String[] args) {
        Irregular test = new Irregular(new int[]{3,3,2});
        test.randomFilling();
        System.out.print(test.display());
        System.out.println(test.existCommon());
    }
}