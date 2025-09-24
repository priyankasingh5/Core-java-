 class This1 
{
    int x=10;
    void get(int x,This1 z)
    {
        System.out.println(x);
        System.out.println(z.x);
    }
    public static void main(String[] args) 
	{
        This1 mt=new This1();
        System.out.println(mt.x);
        mt.get(20,mt);
    }
}
/*10
20
10 */
