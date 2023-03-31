class A {
    private int label = 42;

    public A(){
    }

    public A(int num){
        this.label=num;
    }


    @Override
    public String toString(){
        return "Label: "+this.label;
    }

    public static void main(String[] args){
        A a1 = new A();
        A a2 = new A(96);
        System.out.println(a1.toString());
        System.out.println(a2.toString());
    }

    
}