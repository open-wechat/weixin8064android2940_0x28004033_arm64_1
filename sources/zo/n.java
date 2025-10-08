package zo;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.al2;
import wq4.cn0;
import wq4.dn0;

/* loaded from: classes2.dex */
public final class n extends d {

    /* renamed from: o, reason: collision with root package name */
    public final int f446430o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(al2 al2Var, String finderUsername, String finderMemberTicket, long j16, com.tencent.mm.protobuf.g gVar, int i16) {
        super(al2Var);
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(finderMemberTicket, "finderMemberTicket");
        this.f446430o = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        cn0 cn0Var = new cn0();
        cn0Var.f396582d = i4.f235504a.b(8905, al2Var);
        cn0Var.f396583e = finderUsername;
        cn0Var.f396586h = finderMemberTicket;
        cn0Var.f396585g = gVar;
        cn0Var.f396584f = j16;
        lVar.f66574a = cn0Var;
        dn0 dn0Var = new dn0();
        lVar.f66574a = cn0Var;
        lVar.f66575b = dn0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/fetchfindermembercollectionshortinfo";
        lVar.f66577d = 10269;
        k(lVar.a());
    }

    @Override // zo.d
    public void p(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        dn0 resp = (dn0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j("FinderFetchMemberCollectionShortInfoCgi", "errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
    }
}
