package yf3;

/* loaded from: classes7.dex */
public class o4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b5 f435789d;

    public o4(b5 b5Var) {
        this.f435789d = b5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        b5 b5Var = this.f435789d;
        if (b5Var.f435395d.isFinishing()) {
            return;
        }
        qi1.c.c(b5Var.f435395d, b5Var.f435397f.h1(), true);
        qi1.c.l(b5Var.f435395d);
    }
}
