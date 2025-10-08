package yw4;

import android.view.ViewTreeObserver;

/* loaded from: classes12.dex */
public class a implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f440137d;

    public a(d dVar) {
        this.f440137d = dVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        d dVar = this.f440137d;
        if (!dVar.f440151l) {
            dVar.f440151l = true;
            dVar.f440146g.invalidate();
        }
        return true;
    }
}
