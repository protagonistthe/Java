class tax
{
    void calcTax()
    {
        final double taxrate=2.2;
        double income=310000,tax=0;
        tax=income*taxrate/100;
        System.out.println("Tax payable is Rs."+tax);

    }
}