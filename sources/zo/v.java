package zo;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.al2;
import wq4.rl2;
import wq4.sl2;

/* loaded from: classes2.dex */
public final class v extends d {

    /* renamed from: o */
    public boolean f446447o;

    /* JADX WARN: Illegal instructions before constructor call */
    public v(int i16, com.tencent.mm.protobuf.g gVar, al2 al2Var, com.tencent.mm.protobuf.g gVar2, com.tencent.mm.protobuf.g gVar3, int i17, int i18, kotlin.jvm.internal.i iVar) {
        al2Var = (i18 & 4) != 0 ? null : al2Var;
        gVar2 = (i18 & 8) != 0 ? null : gVar2;
        gVar3 = (i18 & 16) != 0 ? null : gVar3;
        i17 = (i18 & 32) != 0 ? 0 : i17;
        super(al2Var);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        rl2 rl2Var = new rl2();
        rl2Var.set(1, i4.f235504a.b(4069, al2Var));
        rl2Var.set(2, Integer.valueOf(i16));
        rl2Var.set(3, gVar);
        rl2Var.set(4, gVar2);
        rl2Var.set(5, gVar3);
        rl2Var.set(6, Integer.valueOf(i17));
        lVar.f66574a = rl2Var;
        lVar.f66575b = new sl2();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findersearchgethotwordlist";
        lVar.f66577d = 4069;
        k(lVar.a());
    }

    @Override // zo.d
    public void p(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        sl2 resp = (sl2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j("Finder.FinderBaseCgi", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
