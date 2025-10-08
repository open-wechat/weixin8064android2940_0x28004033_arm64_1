package zo;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.d2;
import dz0.pa;
import g32.i4;
import java.util.LinkedList;
import wq4.al2;
import wq4.cm2;
import wq4.dm2;
import wq4.hs6;
import wq4.nh5;
import wq4.rq0;
import wq4.vl2;

/* loaded from: classes2.dex */
public final class p0 extends d {

    /* renamed from: o */
    public final String f446433o;

    /* renamed from: p */
    public final int f446434p;

    /* renamed from: q */
    public final String f446435q;

    /* renamed from: r */
    public final com.tencent.mm.protobuf.g f446436r;

    /* renamed from: s */
    public final int f446437s;

    /* renamed from: t */
    public final boolean f446438t;

    /* renamed from: u */
    public final int f446439u;

    /* renamed from: v */
    public int f446440v;

    /* renamed from: w */
    public vl2 f446441w;

    /* renamed from: x */
    public boolean f446442x;

    /* JADX WARN: Illegal instructions before constructor call */
    public p0(String query, int i16, String requestId, com.tencent.mm.protobuf.g gVar, int i17, al2 al2Var, com.tencent.mm.protobuf.g gVar2, com.tencent.mm.protobuf.g gVar3, com.tencent.mm.protobuf.g gVar4, com.tencent.mm.protobuf.g gVar5, boolean z16, int i18, int i19, kotlin.jvm.internal.i iVar) {
        int i26 = (i19 & 16) != 0 ? 0 : i17;
        al2 al2Var2 = (i19 & 32) != 0 ? null : al2Var;
        com.tencent.mm.protobuf.g gVar6 = (i19 & 64) != 0 ? null : gVar2;
        com.tencent.mm.protobuf.g gVar7 = (i19 & 128) != 0 ? null : gVar3;
        com.tencent.mm.protobuf.g gVar8 = (i19 & 256) != 0 ? null : gVar4;
        com.tencent.mm.protobuf.g gVar9 = (i19 & 512) != 0 ? null : gVar5;
        boolean z17 = (i19 & 1024) == 0 ? z16 : false;
        int i27 = (i19 & 2048) != 0 ? -1 : i18;
        kotlin.jvm.internal.o.g(query, "query");
        kotlin.jvm.internal.o.g(requestId, "requestId");
        super(al2Var2);
        this.f446433o = query;
        this.f446434p = i16;
        this.f446435q = requestId;
        this.f446436r = gVar;
        this.f446437s = i26;
        this.f446438t = z17;
        this.f446439u = i27;
        this.f446440v = 1;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        cm2 cm2Var = new cm2();
        cm2Var.set(1, query);
        cm2Var.set(2, Integer.valueOf(i16));
        cm2Var.set(3, gVar);
        cm2Var.set(4, Integer.valueOf(i26));
        cm2Var.set(5, requestId);
        cm2Var.set(6, i4.f235504a.b(3820, al2Var2));
        cm2Var.set(7, gVar6);
        cm2Var.set(10, gVar7);
        cm2Var.set(8, gVar8);
        cm2Var.set(9, gVar9);
        hs6 hs6Var = new hs6();
        nh5 nh5Var = new nh5();
        nh5Var.d(xc3.r.INSTANCE.l());
        hs6Var.f401007f = nh5Var;
        rq0 rq0Var = (rq0) cm2Var.getCustom(6);
        if (rq0Var != null) {
            rq0Var.set(2, new com.tencent.mm.protobuf.g(hs6Var.toByteArray()));
        }
        lVar.f66574a = cm2Var;
        yo3.l.INSTANCE.b(540999700);
        lVar.f66575b = new dm2();
        m2.j("FinderSearchCGI", "init query " + query + " offset " + i16 + " scene " + i26 + " ugc: " + gVar7 + " lastBuffer: " + gVar, null);
        lVar.f66576c = "/cgi-bin/micromsg-bin/findersearch";
        lVar.f66577d = 3820;
        k(lVar.a());
    }

    @Override // zo.d
    public void p(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        LinkedList<FinderObject> list;
        dm2 resp = (dm2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j("FinderSearchCGI", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        al2 al2Var = this.f446419m;
        if (al2Var == null || (list = resp.getList(4)) == null) {
            return;
        }
        for (FinderObject finderObject : list) {
            if (finderObject.getSessionBuffer() != null) {
                ((d2) ((pa) bv4.n0.c(pa.class))).ic(finderObject, al2Var.getInteger(5));
            }
        }
    }

    public final String q() {
        return this.f446433o + '_' + this.f446434p + '_' + this.f446435q + '_' + this.f446436r + '_' + this.f446437s;
    }
}
