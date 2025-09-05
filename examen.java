import java.util.Scanner;

public class examen {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingrese su edad:  ");
        int edad=sc.nextInt();
        System.out.println("Ingrese su promedio:  ");
        double promedio=sc.nextDouble();

        if (edad>18) {
            if (promedio>=9) {System.out.println("Usted es mayor de 18 y obtiene una beca de $2000");
                }else if (promedio>=7.5 && promedio<9) {System.out.println("Usted es mayor de 18 y obtiene una beca de $1000");   
                    }else if (promedio>=6 &&promedio<7.5) {System.out.println("Usted es mayor de 18 y obtiene una beca de $500");   
                        }else if (promedio<15){System.out.println("Se te invita a estudiar mas para el siguiente año");}
            
        }else if (promedio<=18) {
            if (promedio>=9) {System.out.println("Usted es menor de edad y obtiene una beca de $3000");
                }else if (promedio>=8 && promedio>9) {System.out.println("Usted es menor de edad y obtiene una beca de $2000");   
                    }else if (promedio>=6 && promedio<8) {System.out.println("Usted es menor de edad y obtiene una beca de $100");   
                        }else if (promedio<5) {  
                        }{System.out.println("Se te invita a estudiar mas para el siguiente año");}

        }
    }
}