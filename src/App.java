public class App {
    public static void main(String[] args) throws Exception {
        for (int i = 1; i <= 14; i++) {
            System.out.printf("%2d. |", i);
            for (int j = 1; j <= 3; j++) {
                int valor = (int) (Math.random() * 3 + 1);
                switch (valor) {
                    case 1 -> System.out.printf("1  |");
                    case 2 -> System.out.printf(" X |");
                    case 3 -> System.out.printf("  2|");

                }
            }
            System.out.println();
        }
        System.out.println();
        System.out.printf("Pleno AL 15 - ");
            int valor1 = (int) (Math.random() * 3 + 1);
            int valor2 = (int) (Math.random() * 3 + 1);

            switch (valor1) {
                case 1 -> System.out.printf("Local...0 ");
                case 2 -> System.out.printf("Local...2 ");
                case 3 -> System.out.printf("Local...M ");

            }
            switch (valor2) {
                case 1 -> System.out.printf(" Visitante...0");
                case 2 -> System.out.printf(" Visitante...2");
                case 3 -> System.out.printf(" Visitante...M");

            }

    }
}
