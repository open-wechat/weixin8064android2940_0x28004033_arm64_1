package zo;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.al2;
import wq4.kd;
import wq4.oh5;
import wq4.on0;
import wq4.pn0;

/* loaded from: classes2.dex */
public final class q extends d {

    /* renamed from: o, reason: collision with root package name */
    public final int f446443o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(al2 al2Var, String finderAuthorUsername, com.tencent.mm.protobuf.g gVar, int i16, int i17) {
        super(al2Var);
        kotlin.jvm.internal.o.g(finderAuthorUsername, "finderAuthorUsername");
        this.f446443o = i17;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        on0 on0Var = new on0();
        on0Var.f406683e = finderAuthorUsername;
        on0Var.f406684f = gVar;
        on0Var.f406682d = i4.f235504a.b(10628, al2Var);
        on0Var.f406685g = i16;
        lVar.f66574a = on0Var;
        pn0 pn0Var = new pn0();
        pn0Var.setBaseResponse(new kd());
        kd baseResponse = pn0Var.getBaseResponse();
        if (baseResponse != null) {
            baseResponse.f403045e = new oh5();
        }
        lVar.f66575b = pn0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/fetchfindermemberzonehomeline";
        lVar.f66577d = 10628;
        k(lVar.a());
    }

    @Override // zo.d
    public void p(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        pn0 resp = (pn0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j("FinderFetchMemberZoneHomeLineCgi", "errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
    }
}
