package zo;

import g32.i4;
import wq4.jl2;
import wq4.kd;
import wq4.kl2;
import wq4.oh5;

/* loaded from: classes2.dex */
public final class o0 extends d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(String qrCodeUrl) {
        super(null, 1, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(qrCodeUrl, "qrCodeUrl");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        jl2 jl2Var = new jl2();
        jl2Var.set(1, i4.f235504a.a(19558));
        jl2Var.set(2, qrCodeUrl);
        lVar.f66574a = jl2Var;
        kl2 kl2Var = new kl2();
        kl2Var.set(0, new kd());
        kd kdVar = (kd) kl2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = kl2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderscanqrcode";
        lVar.f66577d = 19558;
        k(lVar.a());
    }
}
