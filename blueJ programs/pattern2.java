class pattern2
{
    public static void main()
    {
        for(int i =0;i<6;i++)
        {
          for(int j =0;j<6;j++)
          {
          if(i==0||j==0) System.out.print("1 ");
          else if(i==1||j==1) System.out.print("2 ");
          else if(i==2||j==2) System.out.print("3 ");
          else if(i==3||j==3) System.out.print("4 ");
          else if(i==4||j==4) System.out.print("5 ");
          else if(i==5||j==5) System.out.print("6 ");
          }
          System.out.println();
        }
    }
}