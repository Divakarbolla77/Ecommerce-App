class Main {
    public static void main(String[] args) {
        int a = 2, b = 3, i = 1;

        int c = (a++) + (i--) + (++i);    // c = 2 + 1 + 1 = 4 → a = 3, i = 1
        a = (i * 2) + (++b) + (++i);      // a = 2 + 4 + 2 = 8 → b = 4, i = 2
        a = (a++) % (++a);                // a = 8 % 10 = 8 → a = 10 internally but result = 8
        i = (++i) - (--i) + (i--);        // i = 3 - 2 + 2 = 3 → i = 1 finally

        System.out.println(a * i);        // 8 * 1 = 8
        System.out.println(i % a);        // 1 % 8 = 1
        System.out.println(a + i);        // 8 + 1 = 9
    }
}