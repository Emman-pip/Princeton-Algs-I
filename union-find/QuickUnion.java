class QuickUnion {
    int[] unionStruct;
    public QuickUnion(int N) {
        unionStruct = new int[N];
        for (int i = 0; i < N; i++) {
            unionStruct[i] = i;
        }
    }

    public int getRoot(int value) {
        if (unionStruct[value] == value) return value;
        return getRoot(unionStruct[value]);
    }

    public boolean connected(int value1, int value2) {
        return getRoot(value1) == getRoot(value2);
    }

    public void union(int value1, int value2)  {
        int root1 = getRoot(value1);
        int root2 = getRoot(value2);
        unionStruct[root1] = root2;
    }

    public void printStruct() {
        System.out.println("printing... ");
        for (int i = 0; i < unionStruct.length; i++) {
            System.out.print(i);
            System.out.print(" ");
        }
            System.out.println(" ");
        for (int i = 0; i < unionStruct.length; i++) {
            System.out.print(unionStruct[i]);
            System.out.print(" ");
        }
    }

    public static void main(String[] args) {
        QuickUnion qu = new QuickUnion(10);

        qu.union(1, 2);
        qu.union(0, 2);
        qu.union(1,9);
        qu.union(2, 3);


        System.out.println(qu.connected(5, 9));
        qu.printStruct();
        return;
    }
}
