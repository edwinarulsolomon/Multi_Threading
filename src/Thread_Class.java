class ThreadDemo extends Thread
{
    private Thread thread;
    ThreadDemo(String name)
    {
        thread = new Thread(name);
        System.out.println(thread.getName() +" Created");
    }
    public void run()
    {
        for(int i=0;i<5;i++)
        {
            System.out.println(thread.getName()+" "+i);
            try {
                if (!thread.getName().equals("Thread one")) thread.sleep(5000);
            } catch (InterruptedException e) {
                System.out.println(thread.getName()+" interrupted");
            }
        }
        System.out.println(thread.getName()+" exiting");
    }
}
class Main
{
    public static void main(String [] args)
    {
        ThreadDemo t= new ThreadDemo("Thread one");
        t.start();

        ThreadDemo t1=new ThreadDemo("Thread two");
        t1.start();
    }
}