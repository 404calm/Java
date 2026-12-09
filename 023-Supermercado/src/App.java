public class App {
    static Teclado input = new Teclado();
    static Inventario nuevoInventario = new Inventario();
    public static void main(String[] args) throws Exception {
        menu();
    }
    public static void menu(){
        int opc = -1;
        do{
            System.out.println("===SUPERMERCADO===");
            System.out.println("1. Gestion Inventario");
            System.out.println("2. Gestion Ventas");
            System.out.println("3. Gestion Contabe");
            System.out.println("0. Salir");
            opc = input.leerInt();
            switch (opc) {
            case 1:
                int opc1 = -1;
                do{
                    System.out.println("===Gestion Inventario===");
                    System.out.println("1. Nueva Categoria");
                    System.out.println("2. Nuevo Producto");
                    System.out.println("0. Volver al menu");
                    opc1 = input.leerInt();
                    switch (opc1) {
                        case 1:
                            System.out.println("1. Nueva Categoria");
                            nuevoInventario.nuevaCategoria();
                            break;
                        case 2:
                            System.out.println("2. Nuevo Producto");
                            nuevoInventario.sumarProductoAlInventario();
                            break;
                        case 0:
                            System.out.print("\033[H\033[2J");
                            break;
                        default:
                            break;
                    }
                }
                while(opc1!=0);
                break;

            case 2:
                int opc2 = -1;
                do{
                    System.out.println("===Gestion Ventas===");
                    System.out.println("1. Registrar Ventas");
                    System.out.println("2. Consultar Stock");
                    System.out.println("0. Volver");
                    opc2 = input.leerInt();
                    switch (opc2) {
                        case 1:
                            System.out.println("Gestion inventario");
                            break;
                    
                        default:
                            break;
                    }

                }
                while(opc2!=0);
                break;

            case 3:
                int opc3 = -1;
                do{
                    System.out.println("===Gestion contable===");
                    System.out.println("1. Consultar Valor total de Inventario");
                    System.out.println("2. Volver");
                    opc3 = input.leerInt();
                    switch (opc3) {
                        case 1:
                            System.out.println("Gestion inventario");
                            break;
                        case 0:
                            System.out.println("Gestion inventario");
                            break;
                        default:
                            break;
                    }
                }
                while(opc3!=0);
                break;
            case 0:
                break;
            default:
                break;
            }
        }
        while (opc != 0);
        

    }
}
