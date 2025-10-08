package zv4;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f447726d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f447727e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f447728f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f447729g;

    public l(n nVar, k kVar, long j16, String str) {
        this.f447726d = nVar;
        this.f447727e = kVar;
        this.f447728f = j16;
        this.f447729g = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        n nVar = n.f447731f;
        n nVar2 = this.f447726d;
        k kVar = this.f447727e;
        long j16 = this.f447728f;
        nVar2.a(kVar, j16, this.f447729g);
        ((ConcurrentHashMap) nVar2.f447734e).remove(Long.valueOf(j16));
    }
}
