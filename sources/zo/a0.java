package zo;

import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.al2;
import wq4.kd;
import wq4.l31;
import wq4.m31;
import wq4.oh5;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class a0 extends d {
    public a0(al2 al2Var, long j16, long j17, int i16, long j18, String str) {
        super(al2Var);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        l31 l31Var = new l31();
        i4 i4Var = i4.f235504a;
        l31Var.set(1, i4Var.b(14158, al2Var));
        if (str != null) {
            i4Var.i((rq0) l31Var.getCustom(1), j18, str);
        }
        l31Var.set(2, Long.valueOf(j16));
        l31Var.set(3, Long.valueOf(j17));
        l31Var.set(4, Integer.valueOf(i16));
        lVar.f66574a = l31Var;
        m31 m31Var = new m31();
        m31Var.set(0, new kd());
        kd kdVar = (kd) m31Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = m31Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetnativedramainfo";
        lVar.f66577d = 14158;
        StringBuilder sb6 = new StringBuilder("nativeDramaCgi_findergetnativedramainfo commentScene ");
        rq0 rq0Var = (rq0) l31Var.getCustom(1);
        sb6.append(rq0Var != null ? Integer.valueOf(rq0Var.getInteger(1)) : null);
        sb6.append(" enterObjectId ");
        sb6.append(ah0.v.t(j18));
        sb6.append(" buffer ");
        sb6.append(str != null ? ah0.v.d0(str, str.length() - 8, str.length()) : null);
        String string = sb6.toString();
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((q32.a) ((oh5.n) a20.Ja).getValue()).p()).booleanValue() && j18 != 0) {
            ah0.v.V(new z(string));
        }
        m2.j("Finder.FinderBaseCgi", string, null);
        k(lVar.a());
        m2.j("Finder.FinderBaseCgi", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
    }
}
