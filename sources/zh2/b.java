package zh2;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.lk;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class b extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f444816d;

    public b(Context context) {
        o.g(context, "context");
        this.f444816d = context;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        o.g(outRect, "outRect");
        o.g(view, "view");
        o.g(parent, "parent");
        o.g(state, "state");
        if (parent.t0(view) == 0) {
            outRect.top = lk.a(a3.f181960a, 8);
        }
        Context context = this.f444816d;
        outRect.left = is4.a.b(context, 12);
        outRect.right = is4.a.b(context, 12);
        outRect.bottom = is4.a.b(context, 12);
    }
}
