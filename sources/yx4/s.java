package yx4;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class s extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f440317d;

    public s(Context activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f440317d = activity;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int iT0 = parent.t0(view);
        Context context = this.f440317d;
        if (iT0 == 0) {
            outRect.left = is4.a.f(context, R.dimen.f36490c9);
        }
        outRect.right = is4.a.f(context, R.dimen.f36550dv);
    }
}
