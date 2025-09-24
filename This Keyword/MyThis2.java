 class MyThis2
 {
    int x=100;
    void get (MyThis2 this,int x)
    {
        System.out.println(this +"get");
        System.out.println(this.x);
        System.out.println(x);
		show();
    }
	void show()
	{
		System.out.println("show");
	}
public static void main(String[] args) 
{
    MyThis2 mt=new MyThis2();
    System.out.println(mt +"main");
    mt.get(300);
}
}

/*MyThis2@1dbd16a6main
MyThis2@1dbd16a6get
100
300
show */