package zo;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.al2;
import wq4.g82;
import wq4.h82;

/* loaded from: classes2.dex */
public final class g0 extends d {

    /* renamed from: o, reason: collision with root package name */
    public final int f446422o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(al2 al2Var, String finderAuthorUsername, String myUsername, String str, int i16, long j16, int i17) {
        super(al2Var);
        kotlin.jvm.internal.o.g(finderAuthorUsername, "finderAuthorUsername");
        kotlin.jvm.internal.o.g(myUsername, "myUsername");
        this.f446422o = i17;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        g82 g82Var = new g82();
        g82Var.f399690d = i4.f235504a.b(11327, al2Var);
        g82Var.f399692f = finderAuthorUsername;
        g82Var.f399693g = str;
        g82Var.f399691e = myUsername;
        g82Var.f399694h = i16;
        g82Var.f399695i = j16;
        lVar.f66574a = g82Var;
        lVar.f66575b = new h82();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findermemberqapagedgetqalist";
        lVar.f66577d = 11327;
        k(lVar.a());
    }

    @Override // zo.d
    public void p(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        h82 resp = (h82) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j("FinderMemberQAPagedGetQAListCgi", "errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
    }
}
