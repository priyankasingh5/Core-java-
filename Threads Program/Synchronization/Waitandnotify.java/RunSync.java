class RunSync {
    public static <Thread1> void main(String[] args) {
        Shared st = new Shared();

        Thread1 t1 = new Thread1(st, "one");

        Thread2 t2 = new Thread2(st, "Two");
    }
}
