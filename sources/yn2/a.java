package yn2;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class a extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final Drawable f437912d;

    public a(Drawable divider, int i16, int[] padding, int i17) {
        o.g(divider, "divider");
        o.g(padding, "padding");
        this.f437912d = divider;
        divider.setBounds(0, 0, 0, i16);
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        o.g(outRect, "outRect");
        o.g(view, "view");
        o.g(parent, "parent");
        o.g(state, "state");
        super.e(outRect, view, parent, state);
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas c16, RecyclerView parent, e3 state) {
        o.g(c16, "c");
        o.g(parent, "parent");
        o.g(state, "state");
    }
}
