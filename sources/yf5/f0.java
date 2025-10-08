package yf5;

import android.widget.TextView;

/* loaded from: classes14.dex */
public class f0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f436237d;

    /* renamed from: e */
    public final /* synthetic */ double f436238e;

    /* renamed from: f */
    public final /* synthetic */ a1 f436239f;

    public f0(a1 a1Var, boolean z16, double d16) {
        this.f436239f = a1Var;
        this.f436237d = z16;
        this.f436238e = d16;
    }

    @Override // java.lang.Runnable
    public void run() {
        a1 a1Var = this.f436239f;
        d dVar = a1Var.I;
        double d16 = this.f436238e;
        if (dVar != null && this.f436237d) {
            double d17 = a1Var.N;
            if (d17 != 0.0d) {
                dVar.a((float) ((100.0d * d16) / d17), false);
            }
        }
        TextView textView = a1Var.f436187r;
        if (textView != null) {
            textView.setText(a1Var.q(d16, a1Var.N));
        }
        TextView textView2 = a1Var.f436189s;
        if (textView2 != null) {
            double d18 = a1Var.N;
            textView2.setText(a1Var.q(d18, d18));
        }
    }
}
