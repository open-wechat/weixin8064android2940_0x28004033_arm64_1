package yf3;

/* loaded from: classes7.dex */
public class q4 implements nt0.n9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b5 f435842d;

    public q4(b5 b5Var) {
        this.f435842d = b5Var;
    }

    @Override // nt0.n9
    public boolean a() {
        return this.f435842d.I;
    }

    @Override // nt0.n9
    public void c() {
        b5 b5Var = this.f435842d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = b5Var.H;
        if (r3Var != null) {
            r3Var.dismiss();
            b5Var.H = null;
        }
    }
}
