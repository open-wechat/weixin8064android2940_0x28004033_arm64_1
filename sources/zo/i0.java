package zo;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.al2;
import wq4.jf2;
import wq4.kf2;

/* loaded from: classes2.dex */
public final class i0 extends d {
    public i0(al2 al2Var, long j16, long j17, long j18) {
        super(al2Var);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        jf2 jf2Var = new jf2();
        jf2Var.set(2, Long.valueOf(j16));
        jf2Var.set(3, Long.valueOf(j17));
        jf2Var.set(4, Long.valueOf(j18));
        jf2Var.set(1, i4.f235504a.b(11836, al2Var));
        lVar.f66574a = jf2Var;
        lVar.f66575b = new kf2();
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderopbulletcomment";
        lVar.f66577d = 11836;
        k(lVar.a());
    }

    @Override // zo.d
    public void p(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        kf2 resp = (kf2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j("FinderOpBulletCommentCGI", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
