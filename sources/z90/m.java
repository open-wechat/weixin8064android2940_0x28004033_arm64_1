package z90;

import java.util.HashMap;

/* loaded from: classes8.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f442869d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f442870e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f442871f;

    public m(n nVar, String str, double d16) {
        this.f442869d = nVar;
        this.f442870e = str;
        this.f442871f = d16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n nVar = this.f442869d;
        HashMap map = nVar.f442874f;
        String str = this.f442870e;
        double d16 = this.f442871f;
        synchronized (map) {
            nVar.f442874f.put(str, Double.valueOf(d16));
        }
    }
}
