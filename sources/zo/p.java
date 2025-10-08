package zo;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.al2;
import wq4.kd;
import wq4.kn0;
import wq4.ln0;
import wq4.oh5;

/* loaded from: classes2.dex */
public final class p extends d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(String finderUsername, al2 al2Var) {
        super(al2Var);
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        kn0 kn0Var = new kn0();
        kn0Var.f403269e = finderUsername;
        kn0Var.f403268d = i4.f235504a.b(10526, al2Var);
        lVar.f66574a = kn0Var;
        ln0 ln0Var = new ln0();
        ln0Var.setBaseResponse(new kd());
        kd baseResponse = ln0Var.getBaseResponse();
        if (baseResponse != null) {
            baseResponse.f403045e = new oh5();
        }
        lVar.f66575b = ln0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/fetchfindermembershiphomeinfo";
        lVar.f66577d = 10526;
        k(lVar.a());
    }

    @Override // zo.d
    public void p(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        ln0 resp = (ln0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j("FinderFetchMemberShipHomeInfoCgi", "errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
    }
}
