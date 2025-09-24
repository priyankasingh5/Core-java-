
class Finally {

    static int show() {
        // Isme finally ko priority di jayegi 
        try {
            //System.exit(0);//ye chalega to ye terminate ho jayega 
            int x = 10 / 0;
            return 20;
        } catch (NullPointerException e) {
            System.out.println(e);
        } finally {
            return 4000;
        }
    }

    public static void main(String[] args) {
        int z = show();
        System.out.println(z);
        //Finally f1=null;
        //f1.show();
    }
}
/*4000 */