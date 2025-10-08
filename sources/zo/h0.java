package zo;

import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.al2;
import wq4.kd;
import wq4.oh5;
import wq4.wb2;
import wq4.xb2;

/* loaded from: classes2.dex */
public final class h0 extends d {

    /* renamed from: o, reason: collision with root package name */
    public final int f446423o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(al2 al2Var, String finderUsername, int i16, com.tencent.mm.protobuf.g gVar) {
        super(al2Var);
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        wb2 wb2Var = new wb2();
        this.f446423o = i16;
        wb2Var.set(1, i4.f235504a.b(23915, al2Var));
        wb2Var.set(2, finderUsername);
        wb2Var.set(3, gVar);
        lVar.f66574a = wb2Var;
        xb2 xb2Var = new xb2();
        xb2Var.set(0, new kd());
        kd kdVar = (kd) xb2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = xb2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findernativedramauserpage";
        lVar.f66577d = 23915;
        k(lVar.a());
        m2.j("Finder.FinderBaseCgi", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
    }
}
