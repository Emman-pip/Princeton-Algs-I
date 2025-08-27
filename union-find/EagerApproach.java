public class EagerApproach {
    private int[] unionStructure;
    public EagerApproach(int[] arr) {
        this.unionStructure = arr;
    }

    public boolean queryFind(int[] arr, int value1, int value2){
        if (arr[value1] == arr[value2]) {
            return true;
        }
        return false;
    }

    public void union(int value1, int value2){
        int initialGroup = this.unionStructure[value1];
        for (int i = 0; i < this.unionStructure.length; i++) {
            if (this.unionStructure[i] == initialGroup) {
                this.unionStructure[i] = this.unionStructure[value2];
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {0,1,2,3,4,5,6,7,8,9};
        EagerApproach eager =  new EagerApproach(arr);

        eager.union(5, 6);
        eager.union(9, 4);
        eager.union(3, 8);
        eager.union(3, 4);
        eager.union(1,2);
        eager.union(5,0);

        int value1 = 5;
        int value2 = 0;
        System.out.println(arr[value1]);
        System.out.println(arr[value2]);
        System.out.println(eager.queryFind(arr, value1, value2));
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            System.out.print(' ');
        }
    }
 }
