package zo;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.al2;
import wq4.kd;
import wq4.oh5;
import wq4.pp0;
import wq4.qp0;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class b extends d {

    /* renamed from: o, reason: collision with root package name */
    public final long f446415o;

    public b(al2 al2Var, long j16, String str) {
        super(null, 1, 0 == true ? 1 : 0);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        pp0 pp0Var = new pp0();
        lVar.f66574a = pp0Var;
        pp0Var.set(1, i4.f235504a.b(7454, al2Var));
        rq0 rq0Var = (rq0) pp0Var.getCustom(1);
        this.f446415o = rq0Var != null ? rq0Var.getLong(5) : 0L;
        pp0Var.set(2, Long.valueOf(j16));
        pp0Var.set(3, str);
        pp0Var.set(4, Integer.valueOf(o1.a(0)));
        lVar.f66574a = pp0Var;
        qp0 qp0Var = new qp0();
        qp0Var.set(0, new kd());
        kd kdVar = (kd) qp0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = qp0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderasyncgetcommentinfo";
        lVar.f66577d = 7454;
        k(lVar.a());
    }

    @Override // zo.d
    public void p(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        qp0 resp = (qp0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j("Finder.FinderBaseCgi", "errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
    }
}
