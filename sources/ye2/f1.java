package ye2;

import android.app.Activity;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import s65.q1;

/* loaded from: classes2.dex */
public final class f1 implements b {

    /* renamed from: d, reason: collision with root package name */
    public final Activity f435130d;

    /* renamed from: e, reason: collision with root package name */
    public final a f435131e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f435132f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f435133g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f435134h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f435135i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f435136m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f435137n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f435138o;

    public f1(Activity context, a megaVideoPresenter) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(megaVideoPresenter, "megaVideoPresenter");
        this.f435130d = context;
        this.f435131e = megaVideoPresenter;
        this.f435134h = oh5.h.a(new c1(this));
        this.f435135i = oh5.h.a(new x0(this));
        this.f435136m = oh5.h.a(new z0(this));
        this.f435137n = oh5.h.a(new b1(this));
        this.f435138o = oh5.h.a(new e1(this));
    }

    public q1 a() {
        return new s0(this, f());
    }

    public final MMProcessBar e() {
        return (MMProcessBar) ((oh5.n) this.f435135i).getValue();
    }

    public final FinderRefreshLayout f() {
        return (FinderRefreshLayout) ((oh5.n) this.f435137n).getValue();
    }

    public void g(boolean z16) {
        m2.j("Finder.MegaVideoViewCallback", "onUserVisible new visible=" + z16 + ",fetching=" + this.f435133g, null);
        this.f435132f = z16;
        if (!z16) {
            e().setVisibility(8);
        } else if (this.f435133g) {
            e().setVisibility(0);
        } else {
            e().setVisibility(8);
        }
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        Activity activity = this.f435130d;
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
        return (MMFragmentActivity) activity;
    }

    public RecyclerView getRecyclerView() {
        WxRecyclerView wxRecyclerView = (WxRecyclerView) ((oh5.n) this.f435138o).getValue();
        kotlin.jvm.internal.o.f(wxRecyclerView, "<get-rv>(...)");
        return wxRecyclerView;
    }

    public final View h() {
        return (View) ((oh5.n) this.f435134h).getValue();
    }
}
