class comversation 
{
    void compute()
    {
        final double yard=3.0;
        final double mile=1760;
        double dist_feet=1056,dist_mile=0,dist_yard=0;
        dist_yard = dist_feet/yard;
        dist_mile=dist_feet/mile;
        System.out.println("1056 feet are equal to "+dist_yard+"yard");
        System.out.println("1056 feet are equal to "+dist_mile+"mile");
    }
}