package yy0;

/* loaded from: classes10.dex */
public final class q1 {

    /* renamed from: b, reason: collision with root package name */
    public static final p1 f440478b = new p1(null);

    /* renamed from: a, reason: collision with root package name */
    public final String f440479a;

    public q1(String expt) {
        kotlin.jvm.internal.o.g(expt, "expt");
        this.f440479a = expt;
    }

    public final void a(Runnable runnable, long j16, boolean z16) {
        kotlin.jvm.internal.o.g(runnable, "runnable");
        if (!z16 || !f440478b.a(this.f440479a)) {
            rg0.j1.e().k(runnable, j16);
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).k(runnable, j16, this.f440479a);
    }
}
