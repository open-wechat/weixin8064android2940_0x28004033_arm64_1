package yq0;

import android.graphics.Rect;
import android.view.View;

/* loaded from: classes6.dex */
public final class a implements fj3.g {

    /* renamed from: a */
    public final /* synthetic */ gj3.h f438461a;

    public a(gj3.h hVar) {
        this.f438461a = hVar;
    }

    @Override // fj3.g
    public Rect a(fj3.u drawer) {
        kotlin.jvm.internal.o.g(drawer, "drawer");
        Rect rect = new Rect();
        View viewA = this.f438461a.a();
        if (viewA != null) {
            viewA.getGlobalVisibleRect(rect);
        }
        return rect;
    }
}
