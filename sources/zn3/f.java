package zn3;

import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f446378d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f446379e;

    public f(h hVar, String str) {
        this.f446378d = hVar;
        this.f446379e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String cacheFile = this.f446379e;
        o.f(cacheFile, "$cacheFile");
        h hVar = this.f446378d;
        hVar.getClass();
        hVar.getClass();
        h.aa(hVar, cacheFile, 97, 1, 1);
    }
}
