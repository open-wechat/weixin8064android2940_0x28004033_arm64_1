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

/* loaded from: classes3.dex */
public final class a extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f444812d;

    /* renamed from: e, reason: collision with root package name */
    public final int f444813e;

    /* renamed from: f, reason: collision with root package name */
    public final int f444814f;

    /* renamed from: g, reason: collision with root package name */
    public int f444815g;

    public a(Context context) {
        o.g(context, "context");
        this.f444812d = context;
        this.f444813e = lk.a(a3.f181960a, 6);
        this.f444814f = lk.a(a3.f181960a, 12);
        this.f444815g = lk.a(a3.f181960a, 8);
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        o.g(outRect, "outRect");
        o.g(view, "view");
        o.g(parent, "parent");
        o.g(state, "state");
        int iT0 = parent.t0(view);
        boolean z16 = iT0 % 2 == 0;
        if (iT0 == 0 || iT0 == 1) {
            outRect.top = this.f444815g;
        }
        int i16 = this.f444813e;
        int i17 = this.f444814f;
        outRect.left = z16 ? i17 : i16;
        if (!z16) {
            i16 = i17;
        }
        outRect.right = i16;
        outRect.bottom = i17;
    }
}
