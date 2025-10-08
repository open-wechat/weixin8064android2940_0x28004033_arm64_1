package z74;

import gf5.pb0;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class c1 extends b94.a1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f442432d;

    public c1(i1 i1Var) {
        this.f442432d = i1Var;
    }

    @Override // b94.z0
    public void H0(String listenId, pb0 pb0Var) {
        kotlin.jvm.internal.o.g(listenId, "listenId");
        Iterator it = this.f442432d.f442474g.iterator();
        while (it.hasNext()) {
            ((b94.z0) it.next()).H0(listenId, pb0Var);
        }
    }
}
