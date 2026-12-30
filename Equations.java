public class Equations {
    public static void main(String[] args) {
        int solutions = 0;
        int x = 0;

        while (solutions < 2) {
          if (x == 6) {
                x++;
                continue;
            }
            double y = (x - 3) * (x - 8) / (x - 6.0);
            if (y == 2) {
                solutions++;
                System.out.println(x);
            }
            x++;
        }
    }
}
