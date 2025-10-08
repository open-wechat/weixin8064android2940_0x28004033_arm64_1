package yf3;

/* loaded from: classes7.dex */
public class g5 implements nt0.n9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h5 f435562d;

    public g5(h5 h5Var) {
        this.f435562d = h5Var;
    }

    @Override // nt0.n9
    public boolean a() {
        return this.f435562d.f435612n;
    }

    @Override // nt0.n9
    public void c() {
        h5 h5Var = this.f435562d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = h5Var.f435611m;
        if (r3Var != null) {
            r3Var.dismiss();
            h5Var.f435611m = null;
        }
    }
}
