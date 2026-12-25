class pattern1
{
    public static void main()
    {
        for(int i =0;i<4;i++)
        {
          for(int j =0;j<5+i;j++)
          {
            if(j<4-i) System.out.print(" ");
            else System.out.print("*");
          }   
          System.out.println();
        }
        for(int i =0;i<3;i++)
        {
          for(int j =0;j<7-i;j++)
          {
            if(j<2+i) System.out.print(" ");
            else System.out.print("*");
          }   
          System.out.println();
        }
    }
}