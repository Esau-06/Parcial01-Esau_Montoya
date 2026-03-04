import java.util.Scanner;

public class Metodos {
    Scanner sc = new Scanner(System.in);

    public Producto[][] LlenarMatriz(Producto[][] m){

        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
                int contador = 0;
                Producto o = new Producto();
                System.out.println("Ingrese Nombre del producto: ");
                o.setNombre(sc.next());
                System.out.println("Ingrese el precio del producto: ");
                o.setPrecio(sc.nextDouble());
                System.out.println("Ingrese oferta del Producto:");
                o.setOferta(sc.nextDouble());

                if (o.getOferta() > 0) {
                    o.setToNoferta("Tiene descuento");
                    o.setNPO(contador+=1);
                }   else if (o.getOferta() == 0) {
                    o.setToNoferta("No tiene descuento");
                }

                m[i][j] = o;

            }
        }
        return m;
    }


    public void MostrarMatriz(Producto[][] m){

        System.out.println("\n--- ESTANTERIA ---");

        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
                System.out.println("Producto: " + m[i][j].getNombre());
                System.out.println("Precio: " + m[i][j].getPrecio());
                System.out.println("Su producto " + m[i][j].getToNoferta());
                System.out.println("----------------------------------------\n");
            }
        }
    }

    public void Contador(Producto[][] m){
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
                System.out.println("Productos en oferta de la estanteria: " + m[i][j].getNPO());
            }
        }
    }

        

}
