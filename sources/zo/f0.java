package zo;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.al2;
import wq4.kd;
import wq4.oh5;
import wq4.rz0;
import wq4.sz0;

/* loaded from: classes2.dex */
public final class f0 extends d {

    /* renamed from: o, reason: collision with root package name */
    public final int f446421o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(String finderUsername, com.tencent.mm.protobuf.g gVar, al2 al2Var, int i16, int i17, int i18) {
        super(al2Var);
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        this.f446421o = i18;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        rz0 rz0Var = new rz0();
        rz0Var.set(2, finderUsername);
        rz0Var.set(3, gVar);
        rz0Var.set(1, i4.f235504a.b(10149, al2Var));
        rz0Var.set(4, Integer.valueOf(i16));
        rz0Var.set(5, Integer.valueOf(i17));
        lVar.f66574a = rz0Var;
        sz0 sz0Var = new sz0();
        sz0Var.set(0, new kd());
        kd kdVar = (kd) sz0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = sz0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetcollectionlist";
        lVar.f66577d = 10149;
        k(lVar.a());
    }

    @Override // zo.d
    public void p(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        sz0 resp = (sz0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j("Finder.FinderFetchMemberFeedListCgi", "errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
    }
}
