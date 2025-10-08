package yq0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* loaded from: classes3.dex */
public final class m1 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d */
    public final List f438564d;

    /* renamed from: e */
    public final int f438565e;

    /* renamed from: f */
    public final int f438566f;

    /* renamed from: g */
    public final int f438567g;

    /* renamed from: h */
    public final int f438568h;

    /* renamed from: i */
    public final int f438569i;

    /* renamed from: m */
    public final oh5.g f438570m;

    /* renamed from: n */
    public final Paint f438571n;

    public m1(List dividerPositionList) {
        kotlin.jvm.internal.o.g(dividerPositionList, "dividerPositionList");
        this.f438564d = dividerPositionList;
        this.f438565e = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 21);
        this.f438566f = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 16);
        this.f438567g = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 12);
        this.f438568h = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 22);
        this.f438569i = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 2);
        this.f438570m = oh5.h.a(l1.f438558d);
        this.f438571n = new Paint();
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        super.e(outRect, view, parent, state);
        int iT0 = parent.t0(view);
        int i16 = this.f438569i;
        if (iT0 == 0) {
            outRect.left = this.f438567g;
            outRect.right = i16;
        } else if (this.f438564d.contains(Integer.valueOf(iT0))) {
            outRect.left = this.f438568h;
            outRect.right = i16;
        } else {
            outRect.left = i16;
            outRect.right = i16;
        }
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas c16, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int childCount = parent.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            if (this.f438564d.contains(Integer.valueOf(parent.t0(parent.getChildAt(i16))))) {
                c16.drawBitmap((Bitmap) ((oh5.n) this.f438570m).getValue(), r1.getLeft() - this.f438566f, r1.getTop() + this.f438565e, this.f438571n);
            }
        }
    }

    public /* synthetic */ m1(List list, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? ph5.p0.f327427d : list);
    }
}
