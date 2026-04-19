public class A {
    private int a1;
    private double a2;

    public int getA1() {
        return a1;
    }

    public void setA1(int a1) {
        this.a1 = a1;
    }

    public double getA2() {
        return a2;
    }

    public void setA2(double a2) {
        this.a2 = a2;
    }

    public void ma1(){
        System.out.println("ma1");
    }

    public void ma2(){
        System.out.println("ma2");
    }

    public void ma3(){
        System.out.println("Alteração a classe A partir do clone");
    }

    public int getSoma(int a, int b){
        return a+b;
    }

}
