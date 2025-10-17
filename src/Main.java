import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("\n--- GUÍA DE PRÁCTICA: ENCAPSULAMIENTO ---");
            System.out.println("1. Persona");
            System.out.println("2. Producto");
            System.out.println("3. Cuenta Bancaria");
            System.out.println("4. Vehiculo");
            System.out.println("5. Salir");
            System.out.print("Elige una opcion: ");
            int opcion = sc.nextInt();
            sc.nextLine();

            if(opcion == 1){
                Persona p = new Persona();
                System.out.print("Nombre: ");
                p.setNombre(sc.nextLine());
                System.out.print("Edad: ");
                p.setEdad(sc.nextInt());
                sc.nextLine();
                System.out.print("Profesion: ");
                p.setProfesion(sc.nextLine());

                System.out.println("Nombre: " + p.getNombre());
                System.out.println("Edad: " + p.getEdad());
                System.out.println("Profesion: " + p.getProfesion());

            } else if(opcion == 2){
                Producto pr = new Producto();
                System.out.print("Nombre del producto: ");
                pr.setNombre(sc.nextLine());
                System.out.print("Precio: ");
                pr.setPrecio(sc.nextDouble());
                sc.nextLine();

                System.out.println("Producto: " + pr.getNombre());
                System.out.println("Precio: $" + pr.getPrecio());

            } else if(opcion == 3){
                System.out.print("Titular de la cuenta: ");
                String titular = sc.nextLine();
                CuentaBancaria cuenta = new CuentaBancaria(titular);

                while(true){
                    System.out.println("1. Depositar");
                    System.out.println("2. Retirar");
                    System.out.println("3. Salir");
                    System.out.print("Opcion: ");
                    int op = sc.nextInt();
                    sc.nextLine();
                    if(op == 1){
                        System.out.print("Monto a depositar: ");
                        cuenta.depositar(sc.nextDouble());
                        sc.nextLine();
                        System.out.println("Saldo: " + cuenta.getSaldo());
                    } else if(op == 2){
                        System.out.print("Monto a retirar: ");
                        cuenta.retirar(sc.nextDouble());
                        sc.nextLine();
                        System.out.println("Saldo: " + cuenta.getSaldo());
                    } else break;
                }

            } else if(opcion == 4){
                Vehiculo v = new Vehiculo("Toyota", 180);

                System.out.print("Modelo: ");
                v.setModelo(sc.nextLine());
                System.out.print("Codigo de seguridad: ");
                v.setCodigoSeguridad(sc.nextLine());

                while(true){
                    System.out.print("Color (rojo, azul, blanco): ");
                    v.setColor(sc.nextLine());
                    if(!v.getColor().isEmpty()) break;
                }

                System.out.println("Marca: " + v.marca);
                System.out.println("Modelo: " + v.getModelo());
                System.out.println("Velocidad Max: " + v.getVelocidadMax());
                System.out.println("Color: " + v.getColor());
                System.out.println("Codigo: " + v.getCodigoSeguridad());

            } else if(opcion == 5){
                System.out.println("Saliendo...");
                break;
            } else{
                System.out.println("Opcion invalida");
            }
        }
    }
}