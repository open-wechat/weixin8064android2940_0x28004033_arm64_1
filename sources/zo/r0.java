package zo;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import java.util.LinkedList;
import wq4.al2;
import wq4.xl2;
import wq4.yl2;

/* loaded from: classes2.dex */
public final class r0 extends d {

    /* renamed from: o, reason: collision with root package name */
    public int f446445o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(String query, int i16, String requestId, LinkedList tags, com.tencent.mm.protobuf.g gVar, al2 al2Var) {
        super(al2Var);
        kotlin.jvm.internal.o.g(query, "query");
        kotlin.jvm.internal.o.g(requestId, "requestId");
        kotlin.jvm.internal.o.g(tags, "tags");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        xl2 xl2Var = new xl2();
        xl2Var.set(1, i4.f235504a.b(10834, al2Var));
        xl2Var.set(2, query);
        xl2Var.set(3, gVar);
        xl2Var.set(4, Integer.valueOf(i16));
        xl2Var.set(5, requestId);
        xl2Var.set(6, tags);
        lVar.f66574a = xl2Var;
        lVar.f66575b = new yl2();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findersearchinteraction";
        lVar.f66577d = 10834;
        k(lVar.a());
    }

    @Override // zo.d
    public void p(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        yl2 resp = (yl2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j("FinderSearchInteractionFeedCGI", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
