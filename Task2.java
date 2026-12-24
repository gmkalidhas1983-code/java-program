class MatrixInverse {
    public static void main(String[] args) {
        int[][] a = {{1, 2}, {3, 4}};

        double d = a[0][0] * a[1][1] -
                   a[0][1] * a[1][0];

        if (d == 0) {
            System.out.println("Inverse not possible");
        } else {
            System.out.println("Inverse Matrix:");

            System.out.println(a[1][1] / d + " " + (-a[0][1] / d));
            System.out.println((-a[1][0] / d) + " " + a[0][0] / d);
        }
    }
}
