class ThreadDemo1 implements Runnable
{
    private Thread thread;
    private String name;
    ThreadDemo1(String name)
    {
        this.name=name;
    }

    @Override
    public void run() {
        for(int i=0;i<5;i++)
        {
            System.out.println(thread.getName()+" "+i);
            if(!thread.getName().equals("Thread one")) {
                try {
                    thread.sleep(5000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        System.out.println(thread.getName()+" exiting");
    }

    public void start() {
        if(thread==null)
        {
            thread=new Thread(this,name);
            System.out.println(thread.getName()+" Created !");
        }
        thread.start();
    }
}
public class Thread_Runnable {
    public static void main(String [] args)
    {
        ThreadDemo1 t1=new ThreadDemo1("Thread one");
        t1.start();

        ThreadDemo1 t2=new ThreadDemo1("Thread two");
        t2.start();
    }
}
