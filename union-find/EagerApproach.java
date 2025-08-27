// this is a Quick-find java implementation
//
// The time complexities are
// find if connected: O(1)
// initialization: o(n)
// union: o(n)
//
// Union is quite problematic, multiple sequences of union may result in
// quadratic time
public class EagerApproach {
    private int[] unionStructure;

    public EagerApproach(int N) {
        this.unionStructure = new int[N];
        for (int i = 0; i < N; i++){
            this.unionStructure[i] = i;
        }
    }

    public boolean connected(int value1, int value2){
        return unionStructure[value1] == unionStructure[value2];
    }

    public void union(int value1, int value2){
        int initialGroup = this.unionStructure[value1];
        int toUnionWith = this.unionStructure[value2];
        for (int i = 0; i < this.unionStructure.length; i++) {
            if (this.unionStructure[i] == initialGroup) {
                this.unionStructure[i] = toUnionWith;
            }
        }
    }

    public static void main(String[] args) {
        EagerApproach eager =  new EagerApproach(10);

        eager.union(5,0);
        eager.union(0,1);

        int value1 = 9;
        int value2 = 1;
        System.out.println(eager.connected(value1, value2));
    }
 }
