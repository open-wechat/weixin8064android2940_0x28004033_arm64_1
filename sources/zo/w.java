package zo;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.a31;
import wq4.al2;
import wq4.z21;

/* loaded from: classes2.dex */
public final class w extends d {

    /* renamed from: o, reason: collision with root package name */
    public final int f446448o;

    public w(String str, com.tencent.mm.protobuf.g gVar, int i16, al2 al2Var) {
        super(al2Var);
        this.f446448o = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        z21 z21Var = new z21();
        i4 i4Var = i4.f235504a;
        z21Var.f415706d = i4Var.b(7198, al2Var);
        z21Var.f415707e = str;
        z21Var.f415708f = 0;
        z21Var.f415709g = gVar;
        z21Var.f415706d = i4Var.b(7198, al2Var);
        lVar.f66574a = z21Var;
        a31 a31Var = new a31();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetmemberdraft";
        lVar.f66577d = 7198;
        lVar.f66575b = a31Var;
        k(lVar.a());
        m2.j("FinderGetMemberDraftCgi", "FinderGetMemberDraftCgi init finderUserName " + str + " lastBuffer:" + gVar, null);
    }

    @Override // zo.d
    public void p(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        a31 resp = (a31) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j("FinderGetMemberDraftCgi", "errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
    }
}
