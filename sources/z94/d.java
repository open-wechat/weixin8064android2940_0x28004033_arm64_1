package z94;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c3;
import androidx.recyclerview.widget.l1;
import androidx.recyclerview.widget.r1;
import androidx.recyclerview.widget.s1;
import androidx.recyclerview.widget.t1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class d extends aa4.e0 {

    /* renamed from: c, reason: collision with root package name */
    public final x94.b f442900c;

    /* renamed from: d, reason: collision with root package name */
    public t1 f442901d;

    /* renamed from: e, reason: collision with root package name */
    public t1 f442902e;

    public d(x94.b bVar) {
        this.f442900c = bVar;
    }

    @Override // aa4.e0
    public int[] c(RecyclerView.LayoutManager layoutManager, View view) {
        int[] iArr = new int[2];
        boolean f92972n = layoutManager.getF92972n();
        x94.b bVar = this.f442900c;
        if (f92972n) {
            t1 t1Var = this.f442902e;
            if (t1Var == null || t1Var.f7911a != layoutManager) {
                this.f442902e = new r1(layoutManager);
            }
            iArr[0] = this.f442902e.e(view) - bVar.n4();
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.getF116385r()) {
            t1 t1Var2 = this.f442901d;
            if (t1Var2 == null || t1Var2.f7911a != layoutManager) {
                this.f442901d = new s1(layoutManager);
            }
            iArr[1] = this.f442901d.e(view) - bVar.n4();
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // aa4.e0
    public l1 d(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof c3) {
            return new c(this, this.f2087a.getContext());
        }
        return null;
    }

    @Override // aa4.e0
    public View e(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.getF116385r()) {
            t1 t1Var = this.f442901d;
            if (t1Var == null || t1Var.f7911a != layoutManager) {
                this.f442901d = new s1(layoutManager);
            }
            return h(layoutManager, this.f442901d);
        }
        if (!layoutManager.getF92972n()) {
            return null;
        }
        t1 t1Var2 = this.f442902e;
        if (t1Var2 == null || t1Var2.f7911a != layoutManager) {
            this.f442902e = new r1(layoutManager);
        }
        return h(layoutManager, this.f442902e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // aa4.e0
    public int f(RecyclerView.LayoutManager layoutManager, int i16, int i17) {
        int itemCount;
        PointF pointFA;
        if (Math.abs(i17) <= 500 || Math.abs(i16) >= Math.abs(i17) || (itemCount = layoutManager.getItemCount()) == 0) {
            return -1;
        }
        x94.b bVar = this.f442900c;
        int iS2 = bVar.S2() + 1;
        if (iS2 == -1) {
            return -1;
        }
        boolean z16 = false;
        boolean z17 = !layoutManager.getF92972n() ? i17 <= 0 : i16 <= 0;
        if ((layoutManager instanceof c3) && (pointFA = ((c3) layoutManager).a(itemCount - 1)) != null && (pointFA.x < 0.0f || pointFA.y < 0.0f)) {
            z16 = true;
        }
        int i18 = (!z16 ? z17 : !z17) ? iS2 - 1 : iS2 + 1;
        m2.j("MicroMsg.TopStory.TopStoryVideoPagerSnapHelper", "findTargetSnapPosition velocityY: %d centerPosition: %d forwardDirection: %b result: %d currentPlayPos: %d", Integer.valueOf(i17), Integer.valueOf(iS2), Boolean.valueOf(z17), Integer.valueOf(i18), Integer.valueOf(bVar.S2() + 1));
        return i18;
    }

    public final View h(RecyclerView.LayoutManager layoutManager, t1 t1Var) {
        int childCount = layoutManager.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int iK = layoutManager.getClipToPadding() ? t1Var.k() + ((t1Var.l() - o94.a.f317426a) / 2) : t1Var.f() / 2;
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
}
