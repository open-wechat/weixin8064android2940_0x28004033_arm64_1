package zy2;

/* loaded from: classes7.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f448198a = false;

    public abstract void a();

    public final void b() {
        if (this.f448198a) {
            a();
            this.f448198a = false;
        }
    }

    public void c() {
    }

    public void d() {
        c();
        this.f448198a = true;
    }
}
