package zo;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.al2;
import wq4.fm2;
import wq4.gm2;

/* loaded from: classes2.dex */
public final class s0 extends d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(String query, com.tencent.mm.protobuf.g gVar, int i16, al2 al2Var) {
        super(al2Var);
        kotlin.jvm.internal.o.g(query, "query");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        fm2 fm2Var = new fm2();
        fm2Var.set(3, gVar);
        fm2Var.set(2, query);
        fm2Var.set(4, Integer.valueOf(i16));
        fm2Var.set(1, i4.f235504a.b(6200, al2Var));
        lVar.f66574a = fm2Var;
        lVar.f66575b = new gm2();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findersearchsuggest";
        lVar.f66577d = 6200;
        k(lVar.a());
    }

    @Override // zo.d
    public void p(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        gm2 resp = (gm2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j("FinderSuggestionCGI", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
