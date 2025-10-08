package zo;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.al2;
import wq4.qu0;
import wq4.ru0;

/* loaded from: classes2.dex */
public final class j extends d {

    /* renamed from: o, reason: collision with root package name */
    public final int f446426o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(String finderUsername, com.tencent.mm.protobuf.g gVar, al2 al2Var, int i16) {
        super(al2Var);
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        this.f446426o = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        qu0 qu0Var = new qu0();
        qu0Var.set(2, finderUsername);
        qu0Var.set(3, gVar);
        qu0Var.set(1, i4.f235504a.b(7032, al2Var));
        lVar.f66574a = qu0Var;
        lVar.f66575b = new ru0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findercourseuserpage";
        lVar.f66577d = 7032;
        k(lVar.a());
        m2.j("FinderCourseUserPageCGI", "init userName = " + finderUsername + ", lastBuffer:" + gVar, null);
    }

    @Override // zo.d
    public void p(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        ru0 resp = (ru0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j("FinderCourseUserPageCGI", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
