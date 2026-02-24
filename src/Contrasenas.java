import java.util.Scanner;
public class Contrasenas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String contrasena = "Contrasena";
        String intento;
        int intentos = 0;
        boolean acertado = false;

        System.out.println(contrasena);

        do {
            System.out.println("Introduce la contraseña:");
            intento = sc.nextLine();

            if (intento.equals(contrasena)) {
                intentos = 3;
                acertado = true;
            }else{
                intentos++;
                System.out.println("Contraseña incorrecta");
            }
        }while(intentos<3);
        if (acertado){
            System.out.println("Contraseña correcta");
        }else{
            System.out.println("Se acabo el numero de intentos");
        }
    }
}