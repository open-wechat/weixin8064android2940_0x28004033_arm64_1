package zl4;

import android.view.ViewTreeObserver;
import rg0.j1;

/* loaded from: classes13.dex */
public class c0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f446198d;

    public c0(f0 f0Var) {
        this.f446198d = f0Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        j1.e().j(new b0(this));
    }
}
