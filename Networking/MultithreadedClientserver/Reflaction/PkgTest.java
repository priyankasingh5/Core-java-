
public class PkgTest {

    public static void main(String[] args) {
        Package pkgs[];
        pkgs = Package.getPackages();
        //for(int i=0;i<pkgs.length;i++)
        System.out.println(
                pkgs[6].getName() + " "
                + pkgs[6].getImplementationTitle() + " "
                + pkgs[6].getImplementationVendor() + " "
                + pkgs[6].getImplementationVersion()
        );
    }
}
