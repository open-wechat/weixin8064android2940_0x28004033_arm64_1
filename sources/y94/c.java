package y94;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c3;
import androidx.recyclerview.widget.l1;
import androidx.recyclerview.widget.r1;
import androidx.recyclerview.widget.s1;
import androidx.recyclerview.widget.t1;

/* loaded from: classes13.dex */
public class c extends aa4.e0 {

    /* renamed from: c, reason: collision with root package name */
    public t1 f433268c;

    /* renamed from: d, reason: collision with root package name */
    public t1 f433269d;

    @Override // aa4.e0
    public int[] c(RecyclerView.LayoutManager layoutManager, View view) {
        int[] iArr = new int[2];
        if (layoutManager.getF92972n()) {
            iArr[0] = h(layoutManager, view, k(layoutManager));
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.getF116385r()) {
            iArr[1] = h(layoutManager, view, l(layoutManager));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // aa4.e0
    public l1 d(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof c3) {
            return new b(this, this.f2087a.getContext());
        }
        return null;
    }

    @Override // aa4.e0
    public View e(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.getF116385r()) {
            return i(layoutManager, l(layoutManager));
        }
        if (layoutManager.getF92972n()) {
            return i(layoutManager, k(layoutManager));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // aa4.e0
    public int f(RecyclerView.LayoutManager layoutManager, int i16, int i17) {
        int itemCount;
        int position;
        PointF pointFA;
        if (Math.abs(i17) <= 500 || Math.abs(i16) >= Math.abs(i17) || (itemCount = layoutManager.getItemCount()) == 0) {
            return -1;
        }
        View viewJ = layoutManager.getF116385r() ? j(layoutManager, l(layoutManager)) : layoutManager.getF92972n() ? j(layoutManager, k(layoutManager)) : null;
        if (viewJ == null || (position = layoutManager.getPosition(viewJ)) == -1) {
            return -1;
        }
        boolean z16 = false;
        boolean z17 = !layoutManager.getF92972n() ? i17 <= 0 : i16 <= 0;
        if ((layoutManager instanceof c3) && (pointFA = ((c3) layoutManager).a(itemCount - 1)) != null && (pointFA.x < 0.0f || pointFA.y < 0.0f)) {
            z16 = true;
        }
        return z16 ? z17 ? position - 1 : position : z17 ? position + 1 : position;
    }

    public final int h(RecyclerView.LayoutManager layoutManager, View view, t1 t1Var) {
        return (t1Var.e(view) + (t1Var.c(view) / 2)) - (layoutManager.getClipToPadding() ? t1Var.k() + (t1Var.l() / 2) : t1Var.f() / 2);
    }

    public final View i(RecyclerView.LayoutManager layoutManager, t1 t1Var) {
        int childCount = layoutManager.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int iK = layoutManager.getClipToPadding() ? t1Var.k() + (t1Var.l() / 2) : t1Var.f() / 2;
        int i16 = Integer.MAX_VALUE;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = layoutManager.getChildAt(i17);
            int iAbs = Math.abs((t1Var.e(childAt) + (t1Var.c(childAt) / 2)) - iK);
            if (iAbs < i16) {
                view = childAt;
                i16 = iAbs;
            }
        }
        return view;
    }

    public final View j(RecyclerView.LayoutManager layoutManager, t1 t1Var) {
        int childCount = layoutManager.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int i16 = Integer.MAX_VALUE;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = layoutManager.getChildAt(i17);
            int iE = t1Var.e(childAt);
            if (iE < i16) {
                view = childAt;
                i16 = iE;
            }
        }
        return view;
    }

    public final t1 k(RecyclerView.LayoutManager layoutManager) {
        t1 t1Var = this.f433269d;
        if (t1Var == null || t1Var.f7911a != layoutManager) {
            this.f433269d = new r1(layoutManager);
        }
        return this.f433269d;
    }

    public final t1 l(RecyclerView.LayoutManager layoutManager) {
        t1 t1Var = this.f433268c;
        if (t1Var == null || t1Var.f7911a != layoutManager) {
            this.f433268c = new s1(layoutManager);
        }
        return this.f433268c;
    }
}
