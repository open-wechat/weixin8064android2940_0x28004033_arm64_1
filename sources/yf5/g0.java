package yf5;

import android.widget.FrameLayout;
import android.widget.ImageView;

/* loaded from: classes14.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f436240d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ double[] f436241e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a1 f436242f;

    public g0(a1 a1Var, double d16, double[] dArr) {
        this.f436242f = a1Var;
        this.f436240d = d16;
        this.f436241e = dArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        d dVar = this.f436242f.I;
        if (dVar == null) {
            return;
        }
        dVar.getClass();
        double d16 = 0.0d;
        int i16 = 0;
        while (true) {
            double[] dArr = this.f436241e;
            if (i16 >= dArr.length) {
                ImageView imageView = dVar.f436226d;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
                layoutParams.width = (int) ((d16 / 100.0d) * dVar.f436225c.getWidth());
                imageView.setLayoutParams(layoutParams);
                imageView.requestLayout();
                return;
            }
            int i17 = i16 + 1;
            if (dArr.length > i17) {
                double d17 = dArr[i16];
                double d18 = this.f436240d;
                double d19 = (d17 / d18) * 100.0d;
                double d26 = dVar.f436231i;
                if (d19 <= d26) {
                    double d27 = (dArr[i17] / d18) * 100.0d;
                    if (d27 > d26) {
                        d16 = d27;
                    }
                }
            }
            i16 += 2;
        }
    }
}
