public class EagerApproach {
    private int[] unionStructure;
    public EagerApproach(int[] arr) {
        this.unionStructure = arr;
    }

    public boolean queryFind(int[] arr, int idx1, int idx2){
        if (arr[idx1] == arr[idx2]) {
            return true;
        }
        return false;
    }

    public void union(int group1, int group2){
        for (int i = 0; i < this.unionStructure.length; i++) {
            if (this.unionStructure[i] == group1) {
                this.unionStructure[i] = group2;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {0,1,1,8,8,0,0,1,8,8};
        int idx1 = 0;
        int idx2 = 1;
        System.out.println(arr[idx1]);
        System.out.println(arr[idx2]);
        EagerApproach eager =  new EagerApproach(arr);

        eager.union(0, 8);

        System.out.println(eager.queryFind(arr, idx1, idx2));
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            System.out.print(' ');
        }
    }
 }
