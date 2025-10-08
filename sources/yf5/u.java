package yf5;

/* loaded from: classes14.dex */
public class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f436266d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f436267e;

    public u(a1 a1Var, Runnable runnable) {
        this.f436267e = a1Var;
        this.f436266d = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f436267e.f436198w1) {
            this.f436266d.run();
        }
    }
}
