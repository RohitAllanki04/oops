class enumdemo{
    public static void main(String args[])
    {
Status s=Status.Running;
System.out.println(s);
System.out.println(s.ordinal());
Status[] s1=Status.values();
for(Status k:s1) System.out.println(k);
response i=response.Running;
if(i==response.Running) System.out.println("😁");
else if(i==response.Failed) System.out.println("😒");
else if(i==response.Pending) System.out.println("🤦‍♂️");
else
System.out.println("done😊");

switch(i)
{
    case Running: System.out.println("All good");
    break;
    case Failed : System.out.println("Do it again"); 
    break;
    case Pending: System.out.println("......");
    break;
    default: System.out.println("close it");
}
    }
}
enum response{
    Running,Failed,Pending,Waiting;
}
enum Status{
    Running,waiting,Walking,Jogging,Sleeping;
}