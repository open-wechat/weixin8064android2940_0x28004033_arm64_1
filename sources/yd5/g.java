package yd5;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes11.dex */
public class g {

    /* renamed from: i, reason: collision with root package name */
    public static final j f435025i = new b();

    /* renamed from: j, reason: collision with root package name */
    public static final j f435026j = new l();

    /* renamed from: k, reason: collision with root package name */
    public static final f f435027k = new f();

    /* renamed from: a, reason: collision with root package name */
    public Object f435028a;

    /* renamed from: b, reason: collision with root package name */
    public j f435029b;

    /* renamed from: c, reason: collision with root package name */
    public volatile a f435030c;

    /* renamed from: d, reason: collision with root package name */
    public volatile g f435031d;

    /* renamed from: e, reason: collision with root package name */
    public volatile g f435032e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f435033f = new Object();

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f435034g = false;

    /* renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f435035h = new AtomicBoolean(false);

    public g() {
    }

    public static g b() {
        return new g(f435027k);
    }

    public final void a() {
        if (this.f435034g) {
            synchronized (this.f435033f) {
                if (this.f435034g) {
                    this.f435033f.notifyAll();
                }
            }
        }
    }

    public void c(a aVar) {
        if (aVar == null) {
            a();
            return;
        }
        e eVar = new e(this, aVar);
        if (this.f435028a != null) {
            j jVar = this.f435029b;
            if (jVar == null) {
                eVar.run();
            } else {
                jVar.execute(eVar);
            }
        }
    }

    public a d() {
        return null;
    }

    public j e() {
        return this.f435029b;
    }

    public g f(a aVar) {
        Objects.requireNonNull(aVar);
        g gVar = new g();
        gVar.f435029b = e();
        gVar.f435031d = null;
        this.f435032e = gVar;
        this.f435030c = aVar;
        this.f435035h.compareAndSet(false, true);
        c(aVar);
        return gVar;
    }

    public Object g() {
        try {
            if (this.f435028a == null) {
                synchronized (this.f435033f) {
                    if (this.f435028a == null) {
                        this.f435034g = true;
                        this.f435033f.wait();
                        this.f435034g = false;
                    }
                }
            }
        } catch (InterruptedException unused) {
        }
        return this.f435028a;
    }

    public g(Object obj) {
        this.f435028a = obj;
    }
}
