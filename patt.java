public class patt {
    public static void main(String args[]) {
        // System.out.println("* * * *");
        // System.out.println("* * * ");
        // System.out.println("* * ");
        // System.out.println("*");

        // STAR PATTERN
        // for(int line = 1; line<=5; line++){
        // for(int j = 1; j<=line;j++){
        // System.out.print("*");
        // }
        // System.out.println();
        // }

        // INVERTED STAR PATTERN
        // for(int line = 1; line<=5; line++){
        // for(int j = 5; j>=line;j--){
        // System.out.print("*");
        // }
        // System.out.println();
        // }
        // INVERTED STAR METHOD 2
        // int n = 5;
        // for(int line = 1; line<=5; line++){
        // for(int stars = 1; stars<=(n-line+1);stars++ ){
        // System.out.print("*");
        // }
        // System.out.println();
        // }

        // HALF PYRAMID METHOD
        // for (int line = 1; line <= 4; line++) {
        // for (int j = 1; j <= line; j++) {
        // System.out.print(j + "");
        // }
        // System.out.println();
        // }

        // INVERTED HALF PYRAMID
        // int n = 5;
        // for (int line = 1; line <= 5; line++) {
        // for (int j = 1; j < (n - line + 1); j++) {
        // System.out.print(j + "");

        // }
        // System.out.println();
        // }

        // CONTINOUS CHARACTER PATTERN

        // char ch = 'A';
        // for (int line = 1; line <= 5; line++) {
        // for (int chara = 1; chara <= line; chara++) {
        // System.out.print(ch);
        // ch++;
        // }
        // System.out.println();
        // }

        // FFLYOD NUMBER PATTERN
        // int num = 1;

        // for (int i = 1; i <= 4; i++) {
        // for (int j = 1; j <= i; j++) {
        // System.out.print(num + " ");
        // num++;
        // }
        // System.out.println();
        // }

        // hollow_rect(5,8);
        // inverted_rotated_pyramid(5);
        // floyd(5, 1);
        // inverted_half_pyramind_2(5);
        // triangle_01(5);
        butterfly(7);
        System.out.println();
        solidrhombus(7);
        System.out.println();
        hollowrhombus(7);
        System.out.println();
        diamond(7);

    }

    // HOLLOW RECTANGLE PATTERN
    public static void hollow_rect(int ROWS, int COLS) {
        for (int i = 1; i <= ROWS; i++) {
            for (int j = 1; j <= COLS; j++) {
                if (i == 1 || i == ROWS || j == 1 || j == COLS) {
                    System.out.print(" *");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

    // INVERTED ROTATED PYRAMIND
    public static void inverted_rotated_pyramid(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= (n - i); j++) {
                System.out.print("  ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(" *");
            }
            System.out.println();
        }
    }

    // FLYOD'S TRIANGULAR PATTERN
    public static void floyd(int n, int num) {

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(num + " ");
                num++;
            }
            System.out.println();
        }
    }

    // INVERTED HALF PYRAMID WITH NUMBER
    public static void inverted_half_pyramind_2(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= (n - i + 1); j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    // TRIANGLE 0-1 PATTERN
    public static void triangle_01(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                if ((i + j) % 2 == 0) {
                    System.out.print(" 1");
                } else {
                    System.out.print(" 0");
                }
            }
            System.out.println();
        }

    }

    // BUTTERFLY PATTERN // AMAZON
    public static void butterfly(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(" *"); // For Stars
            }
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print("  "); // For Spaces
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(" *"); // For Stars
            }
            System.out.println();
        }
        for (int i = n; i >= 1; i--) { // For Mirror Image
            for (int j = 1; j <= i; j++) {
                System.out.print(" *"); // For Stars
            }
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print("  "); // For Spaces
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(" *"); // For Stars
            }
            System.out.println();

        }
    }

    // SOLID RHOMBUS PATTERN
    public static void solidrhombus(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= (n - i); j++) {
                System.err.print(" ");
            }
            for (int j = 1; j <= n; j++) {
                System.out.print(" * ");
            }
            System.out.println();
        }
    }

    // HOLLOW RHOMBUS PATTERN
    public static void hollowrhombus(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= (n - i); j++) {
                System.out.print("  ");

            }
            for (int j = 1; j <= n; j++) {
                if (i == 1 || i == n || j == 1 || j == n) {
                    System.out.print(" *");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }


    // DIAMOND PATTERN
    public static void diamond(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= (n - i); j++) {
                System.out.print("  ");

            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print(" *");

            }
            System.out.println();
        }
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= (n - i); j++) {
                System.out.print("  ");

            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print(" *");

            }
            System.out.println();

        }
    }
}
