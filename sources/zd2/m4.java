package zd2;

import java.util.LinkedList;
import kotlin.coroutines.Continuation;
import wq4.pd3;

/* loaded from: classes.dex */
public final class m4 {
    public m4(kotlin.jvm.internal.i iVar) {
    }

    public final Object a(String str, String anchorUsername, byte[] bArr, long j16, long j17, pd3 pd3Var, Class cls, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        zb5.k0 k0Var = (zb5.k0) bv4.n0.c(zb5.k0.class);
        LinkedList linkedList = new LinkedList();
        linkedList.add(pd3Var);
        ((i62.r0) k0Var).getClass();
        kotlin.jvm.internal.o.g(anchorUsername, "anchorUsername");
        new rb2.p0(anchorUsername, bArr, j16, j17, linkedList).j().K(new l4(nVar, cls, str));
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }
}
