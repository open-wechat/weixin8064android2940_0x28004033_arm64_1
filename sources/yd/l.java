package yd;

import com.tencent.mm.plugin.appbrand.page.qd;

/* loaded from: classes8.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f434806d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qd f434807e;

    public l(n nVar, qd qdVar) {
        this.f434806d = nVar;
        this.f434807e = qdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n.b(this.f434806d, this.f434807e);
    }
}
