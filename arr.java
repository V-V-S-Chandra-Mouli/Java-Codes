public class arr {
    public static void main(String[] args) {
        int cm[] = new int[]{1,2,3,4,5,6,7,8,9,10};
        
        int n = cm.length;

        for(int i=1;i<=n;i++){
            System.out.println(i);
        }
        System.out.println(cm[3]);
        cm[6] = 30;
        System.out.println(cm[6]);
    }
}
