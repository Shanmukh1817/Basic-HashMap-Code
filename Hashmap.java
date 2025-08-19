import java.util.HashMap;

class Main {
    public static void main(String[] args) {
        HashMap<Integer, Integer> macha = new HashMap<>();
        int[] arr = { 1, 2, 3, 4, 5, 6 };
        for (int i = 0; i < arr.length; i++) {
            int n = arr[i];
            if (macha.containsKey(n)) {
                int prev = macha.get(n);
                macha.put(n, prev + 1);

            } else {
                macha.put(n, 1);
            }
        }
        for (int Boom : macha.keySet()) {
            System.out.println(Boom + " >- " + macha.get(Boom));
        }

    }
}
