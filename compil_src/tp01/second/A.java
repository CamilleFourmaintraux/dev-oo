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
}