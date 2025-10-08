package zo;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.al2;
import wq4.cg2;
import wq4.dg2;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes2.dex */
public final class j0 extends d {

    /* renamed from: o, reason: collision with root package name */
    public final int f446427o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(String finderUsername, com.tencent.mm.protobuf.g gVar, al2 al2Var, int i16) {
        super(al2Var);
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        this.f446427o = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        cg2 cg2Var = new cg2();
        lVar.f66574a = cg2Var;
        cg2Var.set(2, finderUsername);
        cg2Var.set(3, gVar);
        cg2Var.set(1, i4.f235504a.b(14792, al2Var));
        lVar.f66574a = cg2Var;
        dg2 dg2Var = new dg2();
        dg2Var.set(0, new kd());
        kd kdVar = (kd) dg2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = dg2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderpaidcollectionuserpage";
        lVar.f66577d = 14792;
        k(lVar.a());
    }

    @Override // zo.d
    public void p(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        dg2 resp = (dg2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j("FinderPaidCollectionUserPageCGI", "errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
    }
}
