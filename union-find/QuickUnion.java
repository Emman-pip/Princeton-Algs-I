class QuickUnion {
    int[] unionStruct;
    // add an array to track the numberOfObjects of the trees
    int[] numberOfObjects;
    public QuickUnion(int N) {
        unionStruct = new int[N];
        numberOfObjects = new int[N];
        for (int i = 0; i < N; i++) {
            unionStruct[i] = i;
            numberOfObjects[i] = 1;
        }
    }
    // path compression
    // additional improvement: set the grandparent node directly
    public int getRoot(int value) {
        while (unionStruct[value]  != value){
            unionStruct[value] = unionStruct[unionStruct[value]];
            value = unionStruct[value];
        };
        return value;
    }

    public boolean connected(int value1, int value2) {
        return getRoot(value1) == getRoot(value2);
    }
    // weigh the tree, manage the numberOfObjects of the tree
    // Only add to the root of the higher tree directly (not the leaf nodes)
    public void union(int value1, int value2)  {
        int root1 = getRoot(value1);
        int root2 = getRoot(value2);
        if (root1 == root2) return;
        if (numberOfObjects[root1] > numberOfObjects[root2]) {
            unionStruct[root1] = root2;
            numberOfObjects[root1] += numberOfObjects[root2];
        }
        else {
            unionStruct[root2] = root1;
            numberOfObjects[root1] += numberOfObjects[root2];
        }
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
            System.out.println(" ");
        for (int i = 0; i < unionStruct.length; i++) {
            System.out.print(numberOfObjects[i]);
            System.out.print(" ");
        }
    }

    public static void main(String[] args) {
        QuickUnion qu = new QuickUnion(10);

        qu.union(0, 5);
        qu.union(0, 6);

        qu.union(2,3);
        qu.union(2,4);
        qu.union(2,8);

        System.out.println(qu.connected(5, 6));
        qu.printStruct();
        return;
    }
}
