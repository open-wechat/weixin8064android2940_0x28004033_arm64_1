package yn2;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class b extends m2 {

    /* renamed from: d */
    public final Drawable f437913d;

    /* renamed from: e */
    public final int f437914e;

    public b(Drawable divider, int i16) {
        o.g(divider, "divider");
        this.f437913d = divider;
        this.f437914e = 1;
        divider.setBounds(0, 0, 0, i16);
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        o.g(outRect, "outRect");
        o.g(view, "view");
        o.g(parent, "parent");
        o.g(state, "state");
        super.e(outRect, view, parent, state);
        h3 h3VarV0 = parent.v0(view);
        Integer numValueOf = h3VarV0 != null ? Integer.valueOf(h3VarV0.getItemViewType()) : null;
        if (numValueOf != null && numValueOf.intValue() == -2) {
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == -3) {
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == -4) {
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == -5) {
            return;
        }
        int i16 = this.f437914e;
        Drawable drawable = this.f437913d;
        if (i16 == 0) {
            outRect.set(0, 0, drawable.getBounds().width(), 0);
        } else {
            outRect.set(0, 0, 0, drawable.getBounds().height());
        }
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas c16, RecyclerView parent, e3 state) {
        o.g(c16, "c");
        o.g(parent, "parent");
        o.g(state, "state");
        int i16 = this.f437914e;
        Drawable drawable = this.f437913d;
        if (i16 != 0) {
            int childCount = parent.getChildCount();
            for (int i17 = 0; i17 < childCount; i17++) {
                View childAt = parent.getChildAt(i17);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                o.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
                int left = (childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin) + 0;
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin + 0;
                drawable.setBounds(left, bottom, (childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin) - 0, (drawable.getBounds().height() + bottom) - 0);
                drawable.draw(c16);
            }
            return;
        }
        int childCount2 = parent.getChildCount();
        for (int i18 = 0; i18 < childCount2; i18++) {
            View childAt2 = parent.getChildAt(i18);
            h3 h3VarV0 = parent.v0(childAt2);
            Integer numValueOf = h3VarV0 != null ? Integer.valueOf(h3VarV0.getItemViewType()) : null;
            if ((numValueOf == null || numValueOf.intValue() != -2) && ((numValueOf == null || numValueOf.intValue() != -3) && ((numValueOf == null || numValueOf.intValue() != -4) && (numValueOf == null || numValueOf.intValue() != -5)))) {
                ViewGroup.LayoutParams layoutParams3 = childAt2.getLayoutParams();
                o.e(layoutParams3, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                RecyclerView.LayoutParams layoutParams4 = (RecyclerView.LayoutParams) layoutParams3;
                int right = childAt2.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin;
                drawable.setBounds(right, childAt2.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin, drawable.getBounds().width() + right, childAt2.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin);
                drawable.draw(c16);
            }
        }
    }
}
