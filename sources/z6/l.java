package z6;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import k6.p;
import kotlin.jvm.internal.o;
import oh5.f0;
import t6.s;

/* loaded from: classes12.dex */
public final class l implements ComponentCallbacks2, u6.c {

    /* renamed from: d */
    public final Context f442026d;

    /* renamed from: e */
    public final WeakReference f442027e;

    /* renamed from: f */
    public final u6.d f442028f;

    /* renamed from: g */
    public volatile boolean f442029g;

    /* renamed from: h */
    public final AtomicBoolean f442030h;

    public l(p imageLoader, Context context, boolean z16) {
        o.g(imageLoader, "imageLoader");
        o.g(context, "context");
        this.f442026d = context;
        this.f442027e = new WeakReference(imageLoader);
        int i16 = u6.d.f370182a;
        u6.d fVar = u6.a.f370181b;
        if (z16) {
            Object obj = u3.j.f369215a;
            ConnectivityManager connectivityManager = (ConnectivityManager) u3.f.b(context, ConnectivityManager.class);
            if (connectivityManager != null) {
                if (u3.j.a(context, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                    try {
                        fVar = new u6.f(connectivityManager, this);
                    } catch (Exception unused) {
                    }
                }
            }
        }
        this.f442028f = fVar;
        this.f442029g = fVar.a();
        this.f442030h = new AtomicBoolean(false);
        this.f442026d.registerComponentCallbacks(this);
    }

    public final void a() {
        if (this.f442030h.getAndSet(true)) {
            return;
        }
        this.f442026d.unregisterComponentCallbacks(this);
        this.f442028f.shutdown();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        o.g(newConfig, "newConfig");
        if (((p) this.f442027e.get()) == null) {
            a();
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i16) {
        f0 f0Var;
        p pVar = (p) this.f442027e.get();
        if (pVar == null) {
            f0Var = null;
        } else {
            s sVar = pVar.f286576e;
            sVar.f361726a.a(i16);
            sVar.f361727b.a(i16);
            pVar.f286575d.a(i16);
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            a();
        }
    }
}
