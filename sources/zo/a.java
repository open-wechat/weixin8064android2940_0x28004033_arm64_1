package zo;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.b31;
import wq4.c31;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes2.dex */
public final class a extends qp2.j {

    /* renamed from: t */
    public final b31 f446414t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i16, int i17, String username, boolean z16) {
        super(null, null, 3, null);
        kotlin.jvm.internal.o.g(username, "username");
        b31 b31Var = new b31();
        this.f446414t = b31Var;
        b31Var.set(6, Integer.valueOf(i17));
        if (z16) {
            b31Var.set(9, 1);
        } else {
            x xVar = y.f446449t;
            if (xVar.b()) {
                b31Var.set(10, com.tencent.mm.protobuf.g.b(x.e(xVar, i16, i17, username, false, 8, null)));
                b31Var.set(9, 1);
            } else {
                b31Var.set(2, com.tencent.mm.protobuf.g.b(x.e(xVar, i16, i17, username, false, 8, null)));
                b31Var.set(9, 0);
            }
        }
        StringBuilder sb6 = new StringBuilder("doScene, isNewType: ");
        sb6.append(y.f446449t.b());
        sb6.append(", pageBuffer: ");
        sb6.append(b31Var.getByteString(10) != null);
        sb6.append(", lastBuffer: ");
        sb6.append(b31Var.getByteString(2) != null);
        m2.j("Cgi.FinderGetMentionList", sb6.toString(), null);
        b31Var.set(4, Integer.valueOf(i16 != 1 ? i16 != 2 ? 0 : 1 : 2));
        b31Var.set(3, username);
        b31Var.set(5, i4.f235504a.a(978));
        A();
    }

    public final void A() {
        c31 c31Var = new c31();
        c31Var.set(0, new kd());
        kd kdVar = (kd) c31Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 978;
        lVar.f66574a = this.f446414t;
        lVar.f66575b = new c31();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetmentionlist";
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        c31 resp = (c31) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j("Cgi.FinderGetMentionList", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i16, int i17, String username, String wxUserName, com.tencent.mm.protobuf.g gVar) {
        super(null, null, 3, null);
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(wxUserName, "wxUserName");
        b31 b31Var = new b31();
        this.f446414t = b31Var;
        b31Var.set(6, Integer.valueOf(i17));
        b31Var.set(10, gVar);
        b31Var.set(9, 1);
        StringBuilder sb6 = new StringBuilder("doScene, isNewType: ");
        sb6.append(y.f446449t.b());
        sb6.append(", pageBuffer: ");
        sb6.append(b31Var.getByteString(10) != null);
        sb6.append(", lastBuffer: ");
        sb6.append(b31Var.getByteString(2) != null);
        m2.j("Cgi.FinderGetMentionList", sb6.toString(), null);
        b31Var.set(4, Integer.valueOf(i16 != 1 ? i16 != 2 ? 0 : 1 : 2));
        b31Var.set(3, username);
        b31Var.set(5, i4.f235504a.a(978));
        b31Var.set(8, wxUserName);
        StringBuilder sb7 = new StringBuilder("doScene, wx_username: ");
        sb7.append(wxUserName);
        sb7.append(", pageBuffer: ");
        sb7.append(b31Var.getByteString(10) != null);
        m2.j("Cgi.FinderGetMentionList", sb7.toString(), null);
        A();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i16, int i17, String username, long j16, com.tencent.mm.protobuf.g gVar) {
        super(null, null, 3, null);
        kotlin.jvm.internal.o.g(username, "username");
        b31 b31Var = new b31();
        this.f446414t = b31Var;
        int i18 = 2;
        if (i16 == 1) {
            x xVar = y.f446449t;
        } else if (i16 != 2) {
            i18 = 0;
        } else {
            x xVar2 = y.f446449t;
            i18 = 1;
        }
        b31Var.set(4, Integer.valueOf(i18));
        b31Var.set(6, Integer.valueOf(i17));
        b31Var.set(3, username);
        b31Var.set(7, Long.valueOf(j16));
        b31Var.set(10, gVar);
        b31Var.set(5, i4.f235504a.a(978));
        StringBuilder sb6 = new StringBuilder("doScene, aggregatedRootMentionId: ");
        sb6.append(j16);
        sb6.append(", pageBuffer: ");
        sb6.append(b31Var.getByteString(10) != null);
        m2.j("Cgi.FinderGetMentionList", sb6.toString(), null);
        A();
    }
}
