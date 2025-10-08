package yf5;

/* loaded from: classes14.dex */
public class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f436251d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ double f436252e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a1 f436253f;

    public j0(a1 a1Var, double d16, double d17) {
        this.f436253f = a1Var;
        this.f436251d = d16;
        this.f436252e = d17;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f436253f.u((int) this.f436251d, (int) this.f436252e);
    }
}
