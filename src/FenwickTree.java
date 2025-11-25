public class FenwickTree {
    private final int n;
    private final int[] tree;

    public FenwickTree(int n) {
        if (n < 0)
            throw new IllegalArgumentException("n must be non-negative");
        this.n = n;
        this.tree = new int[n];
    }

    private int parentIndex0(int i) {
        return (i & (i + 1)) - 1;
    }

    private int nextIndex0(int i) {
        return i | (i + 1);
    }

    public void build(int[] arr) {
        if (arr == null)
            throw new IllegalArgumentException("arr is null");
        if (arr.length != n)
            throw new IllegalArgumentException("arr length must equal tree size");
        System.arraycopy(arr, 0, tree, 0, n);
        for (int i = 0; i < n; i++) {
            int j = nextIndex0(i);
            if (j < n)
                tree[j] += tree[i];
        }
    }

    public void update(int index, int delta) {
        checkIndex(index);
        int i = index;
        while (i < n) {
            tree[i] += delta;
            i = nextIndex0(i);
        }
    }

    public int prefixSum(int index) {
        if (index < 0)
            return 0;
        if (index >= n)
            index = n - 1;
        int sum = 0;
        int i = index;
        while (i >= 0) {
            sum += tree[i];
            i = parentIndex0(i);
        }
        return sum;
    }

    public int rangeSum(int left, int right) {
        if (left < 0 || right < 0)
            throw new IllegalArgumentException();
        if (left > right)
            throw new IllegalArgumentException();
        if (left >= n)
            return 0;
        if (right >= n)
            right = n - 1;
        return prefixSum(right) - prefixSum(left - 1);
    }

    public int get(int index) {
        checkIndex(index);
        return rangeSum(index, index);
    }

    public void set(int index, int val) {
        checkIndex(index);
        int delta = val - get(index);
        if (delta != 0)
            update(index, delta);
    }

    public int size() {
        return n;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= n)
            throw new IndexOutOfBoundsException();
    }

    public int binSearch(int s) {
        int pos = 0;
        int bitMask = 1;
        while (bitMask < n) {
            bitMask <<= 1;
        }
        bitMask >>= 1;

        while (bitMask > 0) {
            int nextPos = pos + bitMask;
            if (nextPos < n && tree[nextPos - 1] < s) {
                pos = nextPos;
                s -= tree[pos - 1];
            }
            bitMask >>= 1;
        }

        if (prefixSum(pos) >= s) {
            return pos;
        }
        return -1;
    }

}
