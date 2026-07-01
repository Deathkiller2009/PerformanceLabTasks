public class Task1 {

    public static void main(String[] args) {

        int n1 = Integer.parseInt(args[0]);
        int m1 = Integer.parseInt(args[1]);

        int n2 = Integer.parseInt(args[2]);
        int m2 = Integer.parseInt(args[3]);

        System.out.println(getPath(n1, m1) + getPath(n2, m2));

    }

    public static String getPath(int n, int m) {
        StringBuilder sb = new StringBuilder();

        int current = 1;

        while (true) {
            sb.append(current);

            for (int i = 1; i < m; i++) {
                current++;

                if (current > n) {
                    current = 1;
                }
            }

            if (current == 1) {
                break;
            }
        }

        return sb.toString();
    }

}
