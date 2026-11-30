import com.sun.security.jgss.GSSUtil;
public class Ejercicio18 {

        public static double f(int x){
            return ((3.0*((x*x*x)*1.0/(2*2*2)))/(x*x-x+3));
        }
        public static double g(int x){
            return ((x/5.0)-(1.0/(x*x-x+3)));
        }
        public static double h(int x, int y){
            return (g(y*y)+(x*x-x+3)*((4*x)*1.0/(6-y)));
        }

        public static void main(String[] args) {
            System.out.println("f(0) = " + f(0));
            System.out.println("f(1) = " + f(1));
            System.out.println("f(-2) = " + f(-2));
            System.out.println("g(6) = " + g(6));
            System.out.println("h(0,1) = " + h(0,1));
            System.out.println("h(-3,2) = " + h(-3,2));
        }
}