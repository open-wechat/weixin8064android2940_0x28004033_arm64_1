package yi1;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;

/* loaded from: classes2.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f437030d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f437031e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f437032f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f437033g;

    public a(View view, int i16, int i17, View view2) {
        this.f437030d = view;
        this.f437031e = i16;
        this.f437032f = i17;
        this.f437033g = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        View view = this.f437030d;
        view.getHitRect(rect);
        int iB = is4.a.b(view.getContext(), this.f437031e);
        int iB2 = is4.a.b(view.getContext(), this.f437032f);
        rect.left += iB;
        rect.top += iB2;
        rect.right += iB;
        rect.bottom += iB2;
        this.f437033g.setTouchDelegate(new TouchDelegate(rect, view));
    }
}
