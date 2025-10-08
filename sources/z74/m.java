package z74;

import gf5.pb0;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class m extends b94.a1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f442496d;

    public m(s sVar) {
        this.f442496d = sVar;
    }

    @Override // b94.z0
    public void H0(String listenId, pb0 pb0Var) {
        kotlin.jvm.internal.o.g(listenId, "listenId");
        Iterator it = this.f442496d.f442542f.iterator();
        while (it.hasNext()) {
            ((b94.z0) it.next()).H0(listenId, pb0Var);
        }
    }
}
