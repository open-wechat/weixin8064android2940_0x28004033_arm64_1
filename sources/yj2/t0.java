package yj2;

import android.widget.PopupWindow;

/* loaded from: classes3.dex */
public final class t0 implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PopupWindow.OnDismissListener f437367d;

    public t0(PopupWindow.OnDismissListener onDismissListener) {
        this.f437367d = onDismissListener;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f437367d.onDismiss();
        u0.f437372a = null;
    }
}
