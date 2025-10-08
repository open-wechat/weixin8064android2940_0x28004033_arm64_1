package zo;

import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.al2;
import wq4.kd;
import wq4.oh5;
import wq4.y41;
import wq4.z41;

/* loaded from: classes.dex */
public final class d0 extends d {
    public d0(int i16, al2 al2Var) {
        super(al2Var);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        y41 y41Var = new y41();
        y41Var.set(2, Integer.valueOf(i16));
        y41Var.set(1, i4.f235504a.b(3528, al2Var));
        lVar.f66574a = y41Var;
        z41 z41Var = new z41();
        z41Var.set(0, new kd());
        kd kdVar = (kd) z41Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = z41Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergettagcontact";
        lVar.f66577d = 3528;
        k(lVar.a());
        m2.j("FinderGetTagContactCGI", "FinderGetTagContactCGI init", null);
    }
}
