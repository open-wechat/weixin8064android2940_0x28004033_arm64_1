package yf5;

import android.widget.ProgressBar;

/* loaded from: classes14.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f436281d;

    public y(a1 a1Var) {
        this.f436281d = a1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ProgressBar progressBar = this.f436281d.f436185q;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
    }
}
