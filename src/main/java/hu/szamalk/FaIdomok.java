package hu.szamalk;

import hu.szamalk.idomok.FaIdom;
import hu.szamalk.idomok.Gomb;

import java.util.ArrayList;


public class FaIdomok
{
    private ArrayList<FaIdom> idomok; //= new ArrayList<FaIdom>();

    public FaIdomok()
    {
        this.idomok = new ArrayList<>();
    }

    public void run()
    {
        //System.out.println(osszSuly());
    }

    public double osszSuly()
    {
        double ossz = 0;

        for (FaIdom faIdom : idomok)
        {
            ossz += faIdom.suly();
        }
        return ossz;
    }

    public double osszGombSuly()
    {
        double ossz = 0;

        for (FaIdom faIdom : idomok)
            if(faIdom instanceof Gomb)
                ossz += faIdom.suly();

        return ossz;
    }

    public FaIdom minV()
    {
        FaIdom minn = idomok.get(0);

        for (FaIdom faIdom : idomok)
            if (faIdom.terfogat() < minn.terfogat())
                minn = faIdom;

        return minn;
    }

    public FaIdom maxV()
    {
        FaIdom maxx = idomok.get(0);

        for (FaIdom faIdom : idomok)
            if (faIdom.terfogat() > maxx.terfogat())
                maxx = faIdom;

        return maxx;
    }

    public ArrayList<FaIdom> getIdomok() { return new ArrayList<>(idomok) ; }

    public void ujIdom(FaIdom ujIdom)
    {
        this.idomok.add(ujIdom);
    }

}
