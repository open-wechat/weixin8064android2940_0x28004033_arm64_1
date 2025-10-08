package yf5;

import android.view.ViewGroup;

/* loaded from: classes14.dex */
public class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a1 f436271d;

    public w(a1 a1Var) {
        this.f436271d = a1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        a1 a1Var = this.f436271d;
        ViewGroup viewGroup = a1Var.f436180n;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
            a1Var.f436195v.setVisibility(0);
            a1Var.f436193u.setVisibility(0);
            a1Var.y();
        }
    }
}
