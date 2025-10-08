package yf5;

import android.widget.FrameLayout;

/* loaded from: classes14.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f436208d;

    public b0(a1 a1Var) {
        this.f436208d = a1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        FrameLayout frameLayout = this.f436208d.f436197w;
        if (frameLayout != null) {
            frameLayout.setVisibility(4);
        }
    }
}
