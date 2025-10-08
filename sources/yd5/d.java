package yd5;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class d {

    /* renamed from: b, reason: collision with root package name */
    public static final d f435020b = new d();

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f435021c = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final Looper f435022a;

    public d() {
        int i16 = wd5.h.f391267b;
        HandlerThread handlerThreadA = wd5.f.a("TP#Internal", 5);
        handlerThreadA.setPriority(8);
        handlerThreadA.start();
        this.f435022a = handlerThreadA.getLooper();
    }

    public static Handler a(String str, Handler.Callback callback) {
        d dVar = f435020b;
        c cVar = new c(str, dVar.f435022a, callback);
        f435021c.put(dVar.f435022a, new WeakReference(cVar));
        return cVar;
    }
}
