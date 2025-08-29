public class Aritmethics {
     private double a;
     private double b;

public Aritmethics (double a, double b) {
     this.a = a;
     this.b = b;
}
public Aritmethics (double a) {
     this.a = a;
}
public double sum() {
     return a + b;
}
public double sub() {
     return a - b;
}
public double mult() {
     return a * b;
}
public double dist() {
     if (b != 0) return a / b;
     else System.out.println("Pembagian tidak boleh 0!");
     return 0;
}
public double pow() {
     return Math.pow(a, b); 
}
public double root(){
if (a >= 0) return Math.sqrt(a);
else System.out.println("Akar dari bilangan negatif!");
return 0;
}

}