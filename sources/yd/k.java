package yd;

import com.tencent.mm.plugin.appbrand.page.qd;

/* loaded from: classes8.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f434805d;

    public k(n nVar) {
        this.f434805d = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qd qdVar = qd.NAVIGATE_BACK;
        n nVar = this.f434805d;
        nVar.d(qdVar);
        n.b(nVar, qdVar);
    }
}
