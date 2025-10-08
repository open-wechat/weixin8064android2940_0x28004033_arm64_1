package zo;

import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.kd;
import wq4.rq0;
import wq4.sv0;
import wq4.tv0;

/* loaded from: classes2.dex */
public final class l extends d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(String username, long j16, String objectNonceId, boolean z16, String clientId, int i16) {
        super(null, 1, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        kotlin.jvm.internal.o.g(clientId, "clientId");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        sv0 sv0Var = new sv0();
        sv0Var.set(1, Long.valueOf(j16));
        sv0Var.set(3, objectNonceId);
        sv0Var.set(2, username);
        sv0Var.set(5, clientId);
        sv0Var.set(6, Integer.valueOf(i16));
        rq0 rq0VarA = i4.f235504a.a(3627);
        rq0VarA.set(1, Integer.valueOf(z16 ? 1 : 0));
        sv0Var.set(4, rq0VarA);
        lVar.f66574a = sv0Var;
        tv0 tv0Var = new tv0();
        tv0Var.set(0, new kd());
        lVar.f66575b = tv0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderdelfeed";
        lVar.f66577d = 3627;
        k(lVar.a());
        m2.j("FinderDeleteFeedCGI", "username:" + username + " objectId:" + j16 + " objectNonceId:" + objectNonceId + " isMegaVideo:" + z16, null);
    }
}
