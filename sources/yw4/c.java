package yw4;

import android.view.ViewTreeObserver;

/* loaded from: classes12.dex */
public class c implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f440139d;

    public c(d dVar) {
        this.f440139d = dVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        d dVar = this.f440139d;
        dVar.f440146g.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        dVar.l(dVar.f440146g.getMeasuredWidth(), dVar.f440146g.getMeasuredHeight());
    }
}
