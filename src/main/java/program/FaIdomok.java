package program;

import idomok.FaIdom;
import idomok.Gomb;
import idomok.Hasab;

import java.util.ArrayList;
import java.util.List;

public class FaIdomok
{
    private List<FaIdom> idomok = new ArrayList<FaIdom>();

    public FaIdomok()
    {
        idomok.add(new Gomb(2));
        idomok.add(new Hasab(4, 2, 5));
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

}
