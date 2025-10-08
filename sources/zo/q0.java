package zo;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.al2;
import wq4.ml2;
import wq4.nl2;

/* loaded from: classes2.dex */
public final class q0 extends d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(al2 al2Var, String finderNickName, String eventName) {
        super(al2Var);
        kotlin.jvm.internal.o.g(finderNickName, "finderNickName");
        kotlin.jvm.internal.o.g(eventName, "eventName");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        ml2 ml2Var = new ml2();
        ml2Var.set(1, i4.f235504a.b(6241, al2Var));
        ml2Var.set(5, finderNickName);
        ml2Var.set(6, eventName);
        lVar.f66574a = ml2Var;
        lVar.f66575b = new nl2();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findersearchevent";
        lVar.f66577d = 6241;
        k(lVar.a());
    }

    @Override // zo.d
    public void p(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        nl2 resp = (nl2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j("FinderSearchEventCGI", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
