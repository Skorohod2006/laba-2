class FenwickTree {
    private final int[] tree;
    private final int size;

    public FenwickTree(int initialSize) {
        this.size = initialSize;
        this.tree = new int[size + 1];  // 1-индексация
    }

    public void build(int[] arr) {
        for (int i = 0; i < tree.length; i++) {
            tree[i] = 0;
        }

        for (int i = 0; i < size; i++) {
            this.update(i, arr[i]);
        }
    }

    public void update(int index, int delta) {
        int i = index + 1;  // переход к 1-индексации

        while (i <= size) {
            tree[i] += delta;
            i += i & (-i);  // переход к следующему узлу
        }
    }

    public int prefixSum(int index) {
        if (index < 0) {
            return 0;
        }

        int i = index + 1;
        int sum = 0;

        while (i > 0) {
            sum += tree[i];
            i -= i & (-i);  // переход к родителю
        }

        return sum;
    }

    public int rangeSum(int left, int right) {
        if (left > right || left < 0 || right >= size) {
            System.out.println("ошибка: некорректный диапазон [" + left + ", " + right + "]");
            return 0;
        }

        return prefixSum(right) - prefixSum(left - 1);
    }

    public void printTree() {
        System.out.print("| индекс: |");
        for (int i = 1; i <= size; i++) {
            System.out.printf(" %5d |", i);
        }
        System.out.println();
        System.out.print("| значение:|");
        for (int i = 1; i <= size; i++) {
            System.out.printf(" %5d |", tree[i]);
        }
        System.out.println();
    }
}
