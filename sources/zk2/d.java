package zk2;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;
import org.json.JSONException;
import pp2.qa;

/* loaded from: classes3.dex */
public final class d extends l implements s6, e72.j, e72.o, e72.l, e72.m {

    /* renamed from: n, reason: collision with root package name */
    public final ViewGroup f445452n;

    /* renamed from: o, reason: collision with root package name */
    public final String f445453o;

    /* renamed from: p, reason: collision with root package name */
    public int f445454p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f445455q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f445456r;

    /* renamed from: s, reason: collision with root package name */
    public final View f445457s;

    /* renamed from: t, reason: collision with root package name */
    public final String f445458t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ViewGroup root, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        super(root, statusMonitor, basePlugin);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f445452n = root;
        this.f445453o = "FinderLiveAnchorShoppingEntranceWidget";
        this.f445455q = true;
        this.f445456r = oh5.h.a(new c(this));
        View viewFindViewById = root.findViewById(R.id.f43146mv0);
        this.f445457s = viewFindViewById;
        TextView textView = (TextView) root.findViewById(R.id.mum);
        this.f445458t = "anchorlive.bottom.shopping";
        root.setOnClickListener(new a(this));
        root.getViewTreeObserver().addOnGlobalLayoutListener(new b(basePlugin, this));
        xc2.e eVar = xc2.e.f422337a;
        Object context = root.getContext();
        xc2.e.l(eVar, context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null, "anchorlive.bottom.shopping", viewFindViewById, null, textView, 8, null);
    }

    @Override // e72.l
    public void F(int i16) throws JSONException {
        s();
    }

    @Override // zk2.s6
    public void a(boolean z16) {
    }

    @Override // zk2.s6
    public View b() {
        WeImageView weImageView = (WeImageView) ((oh5.n) this.f445456r).getValue();
        kotlin.jvm.internal.o.f(weImageView, "<get-entranceView>(...)");
        return weImageView;
    }

    @Override // e72.h, e72.o
    public void c() throws JSONException {
        ViewGroup viewGroup = this.f445452n;
        if (viewGroup.getVisibility() != 0 || this.f445455q) {
            this.f445455q = false;
            s();
        }
        viewGroup.setVisibility(0);
    }

    @Override // e72.j, e72.l
    public oh5.l d() {
        return new oh5.l(Integer.valueOf(R.raw.icons_outlined_shop), Integer.valueOf(R.string.dug));
    }

    @Override // e72.h, e72.o
    public void e() {
        this.f445452n.setVisibility(8);
    }

    @Override // e72.j, e72.m
    public void f(int i16) {
        this.f445452n.performClick();
    }

    @Override // e72.h, e72.o
    public boolean g() {
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f445631f;
        return !((zd2.x0) iVar.P0(zd2.x0.class)).N3() && ((zd2.c6) iVar.P0(zd2.c6.class)).A3();
    }

    @Override // zk2.s6
    public ViewGroup h() {
        return this.f445452n;
    }

    @Override // zk2.r6
    public View i() {
        return this.f445452n.findViewById(R.id.mut);
    }

    @Override // zk2.s6
    public boolean isVisible() {
        return this.f445452n.getVisibility() == 0;
    }

    @Override // zk2.r6
    public ImageView j() {
        WeImageView weImageView = (WeImageView) ((oh5.n) this.f445456r).getValue();
        kotlin.jvm.internal.o.f(weImageView, "<get-entranceView>(...)");
        return weImageView;
    }

    @Override // zk2.l
    public String k() {
        return "finder_live_shopping_entrance_fire.pag";
    }

    @Override // zk2.l
    public String l() {
        return "FinderLiveAnchorShoppingEntrance";
    }

    @Override // zk2.l
    public MMPAGView m() {
        View viewFindViewById = this.f445452n.findViewById(R.id.f41348fm3);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return (MMPAGView) viewFindViewById;
    }

    public final void r() {
        sf2.j5 j5Var = ((zd2.c6) this.f445631f.P0(zd2.c6.class)).f443668w;
        Bundle bundle = new Bundle();
        if (j5Var instanceof qd2.m0) {
            bundle.putLong("PARAM_FINDER_LIVE_BUBBLE_PRODUCTID", ((qd2.m0) j5Var).f335607w);
        } else if (j5Var instanceof qd2.h0) {
            bundle.putLong("PARAM_FINDER_LIVE_BUBBLE_ADID", ((qd2.h0) j5Var).f335587w);
        }
        bundle.putBoolean("PARAM_FINDER_LIVE_SHOPPING_SOURCE_CLICK", true);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.j5((qa) mVarC, yc2.q1.N, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
        this.f445630e.statusChange(aj0.b.Z1, bundle);
    }

    public final void s() throws JSONException {
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.w4((qa) mVarC, yc2.r1.P, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
        xc2.e.f422337a.j(this.f445458t, false);
    }

    @Override // e72.h, e72.o
    public int type() {
        return 16;
    }
}
