package zx0;

import android.view.View;

/* loaded from: classes7.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f447883d;

    public l(View view) {
        this.f447883d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f447883d;
        if (view != null) {
            view.requestLayout();
        }
    }
}
