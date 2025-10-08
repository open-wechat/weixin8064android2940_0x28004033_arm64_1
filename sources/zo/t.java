package zo;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.al2;
import wq4.pz0;
import wq4.qz0;

/* loaded from: classes2.dex */
public final class t extends d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(al2 contextObj, long j16, long j17, String nonceId) {
        super(contextObj);
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        pz0 pz0Var = new pz0();
        pz0Var.set(2, Long.valueOf(j16));
        pz0Var.set(3, Long.valueOf(j17));
        pz0Var.set(4, nonceId);
        pz0Var.set(1, i4.f235504a.b(11137, contextObj));
        lVar.f66574a = pz0Var;
        lVar.f66575b = new qz0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetbulletcommentuserinfo";
        lVar.f66577d = 11137;
        k(lVar.a());
    }

    @Override // zo.d
    public void p(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        qz0 resp = (qz0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j("Finder.FinderBaseCgi", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
