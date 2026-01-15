package hu.szamalk.idomok;

public class Hasab extends FaIdom
{
    double a, b, magassag;

    public Hasab(double a, double b, double magassag)
    {
        this.a = a;
        this.b = b;
        this.magassag = magassag;
    }


    @Override
    public double terfogat() { return a*b * magassag; }

    @Override
    public String toString()
    {
        return "Gomb{" +
                "a=" + a +
                ", b=" + b +
                ", magassag=" + magassag +
                '}';
    }

    public double getA() { return a; }

    public double getB() { return b; }

    public double getM() { return magassag; }
}
