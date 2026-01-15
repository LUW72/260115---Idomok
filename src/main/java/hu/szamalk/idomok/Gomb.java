package hu.szamalk.idomok;

public class Gomb extends FaIdom
{
    private double sugar;

    public Gomb(double sugar)
    {
        this.sugar = sugar;
    }

    @Override
    public double terfogat()
    {
        return Math.PI * Math.pow(sugar, 2);
    }

    @Override
    public String toString()
    {
        return "Gomb{" + "sugar=" + sugar + '}';
    }

    public double getSugar()
    {
        return sugar;
    }
}
