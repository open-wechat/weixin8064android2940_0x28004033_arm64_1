package zo;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.al2;
import wq4.en0;
import wq4.fn0;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes2.dex */
public final class o extends d {

    /* renamed from: o */
    public final String f446431o;

    /* renamed from: p */
    public final int f446432p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(al2 al2Var, String finderUsername, String finderMemberTicket, com.tencent.mm.protobuf.g gVar, int i16, int i17) {
        super(al2Var);
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(finderMemberTicket, "finderMemberTicket");
        this.f446431o = finderUsername;
        this.f446432p = i17;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        en0 en0Var = new en0();
        en0Var.f398323d = i4.f235504a.b(10269, al2Var);
        en0Var.f398324e = finderUsername;
        en0Var.f398325f = finderMemberTicket;
        en0Var.f398326g = gVar;
        en0Var.f398327h = i16;
        lVar.f66574a = en0Var;
        fn0 fn0Var = new fn0();
        fn0Var.setBaseResponse(new kd());
        kd baseResponse = fn0Var.getBaseResponse();
        if (baseResponse != null) {
            baseResponse.f403045e = new oh5();
        }
        lVar.f66575b = fn0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/fetchfindermemberfeedlist";
        lVar.f66577d = 10269;
        k(lVar.a());
    }

    @Override // zo.d
    public void p(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        fn0 resp = (fn0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j("Finder.FinderFetchMemberFeedListCgi", "errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
    }
}
