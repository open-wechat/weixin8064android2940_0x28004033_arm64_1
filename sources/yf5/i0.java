package yf5;

import android.view.ViewGroup;

/* loaded from: classes14.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f436249d;

    public i0(a1 a1Var) {
        this.f436249d = a1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ViewGroup viewGroup = this.f436249d.f436180n;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }
}
