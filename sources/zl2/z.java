package zl2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;
import com.tencent.mm.ui.qg;

/* loaded from: classes2.dex */
public final class z extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final int f446155d;

    /* renamed from: e, reason: collision with root package name */
    public final int f446156e;

    /* renamed from: f, reason: collision with root package name */
    public final int f446157f;

    /* renamed from: g, reason: collision with root package name */
    public final int f446158g;

    public z(Context context) throws Resources.NotFoundException {
        int i16 = qg.a(context).f196354a;
        this.f446155d = i16;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.ajy);
        this.f446156e = dimensionPixelSize;
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.f36539dj);
        this.f446157f = dimensionPixelSize2;
        this.f446158g = ((i16 - dimensionPixelSize) - (dimensionPixelSize2 * 2)) / 2;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        super.e(outRect, view, parent, state);
        int iT0 = parent.t0(view);
        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
        int itemCount = layoutManager != null ? layoutManager.getItemCount() : 0;
        int i16 = this.f446157f;
        int i17 = this.f446156e;
        int i18 = this.f446155d;
        int i19 = this.f446158g;
        outRect.set(iT0 == 0 ? ((i18 - i17) - i19) - i16 : i19 / 2, 0, iT0 == itemCount + (-1) ? ((i18 - i17) - i19) - i16 : i19 / 2, 0);
    }
}
