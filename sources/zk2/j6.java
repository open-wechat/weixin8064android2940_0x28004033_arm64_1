package zk2;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.view.MMPAGView;
import org.json.JSONException;
import qb2.dd;

/* loaded from: classes3.dex */
public final class j6 extends l implements s6, t6, e72.o, e72.l, e72.m {

    /* renamed from: t, reason: collision with root package name */
    public static final d6 f445591t = new d6(null, null, null, 7, null);

    /* renamed from: n, reason: collision with root package name */
    public final ViewGroup f445592n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f445593o;

    /* renamed from: p, reason: collision with root package name */
    public MMPAGView f445594p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f445595q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f445596r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f445597s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6(ViewGroup root, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        super(root, statusMonitor, basePlugin);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f445592n = root;
        root.setOnClickListener(new c6(this));
        this.f445595q = oh5.h.a(new e6(this));
        this.f445596r = oh5.h.a(new f6(this));
        this.f445597s = oh5.h.a(new g6(this));
    }

    @Override // e72.l
    public void F(int i16) throws JSONException {
        w();
    }

    @Override // zk2.s6
    public void a(boolean z16) {
    }

    @Override // zk2.s6
    public View b() {
        ImageView imageViewS = s();
        kotlin.jvm.internal.o.f(imageViewS, "<get-entranceView>(...)");
        return imageViewS;
    }

    @Override // e72.o
    public void c() throws JSONException {
        if (this.f445592n.getVisibility() != 0) {
            w();
        }
        x(0);
    }

    @Override // e72.l
    public oh5.l d() {
        return new oh5.l(Integer.valueOf(R.raw.icons_outlined_shop), Integer.valueOf(R.string.dug));
    }

    @Override // e72.o
    public void e() {
        x(8);
    }

    @Override // e72.m
    public void f(int i16) {
        v();
    }

    @Override // e72.o
    public boolean g() {
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f445631f;
        return ((zd2.c6) iVar.P0(zd2.c6.class)).f443648i && !md2.k4.f304092a.Y1(((zd2.x0) iVar.P0(zd2.x0.class)).f444318r);
    }

    @Override // zk2.s6
    public ViewGroup h() {
        return this.f445592n;
    }

    @Override // zk2.r6
    public View i() {
        return (View) ((oh5.n) this.f445596r).getValue();
    }

    @Override // zk2.s6
    public boolean isVisible() {
        return this.f445592n.getVisibility() == 0;
    }

    @Override // zk2.r6
    public ImageView j() {
        ImageView imageViewS = s();
        kotlin.jvm.internal.o.f(imageViewS, "<get-entranceView>(...)");
        return imageViewS;
    }

    @Override // zk2.l
    public String k() {
        return "finder_live_shopping_entrance_fire.pag";
    }

    @Override // zk2.l
    public String l() {
        return "FinderLiveVisitorShoppingEntrance";
    }

    @Override // zk2.l
    public MMPAGView m() {
        View viewFindViewById = this.f445592n.findViewById(R.id.f41348fm3);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return (MMPAGView) viewFindViewById;
    }

    public final float[] r() {
        int i16;
        oh5.g gVar = this.f445596r;
        int measuredWidth = ((View) ((oh5.n) gVar).getValue()).getMeasuredWidth();
        int measuredHeight = ((View) ((oh5.n) gVar).getValue()).getMeasuredHeight();
        int[] iArr = new int[2];
        ((View) ((oh5.n) gVar).getValue()).getLocationInWindow(iArr);
        if (measuredWidth <= 0 || measuredHeight <= 0 || (i16 = iArr[1]) <= 0) {
            return new float[]{0.0f, 0.0f};
        }
        float f16 = 2;
        float f17 = iArr[0] + (measuredWidth / f16);
        float f18 = i16 + (measuredHeight / f16);
        int iA = s65.x.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 52.0f);
        float f19 = iA / 2;
        float f26 = f17 - f19;
        float f27 = f18 - f19;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorShoppingEntranceWidget", "calculateBagAnimPos entranceContainerW:" + measuredWidth + ",entranceContainerH:" + measuredHeight + ",loc:" + iArr[0] + '-' + iArr[1] + ",entranceContainerCenterX:" + f17 + ",entranceContainerCenterY:" + f18 + ",size:" + iA + ",animLocX:" + f26 + ",animLocY:" + f27, null);
        return new float[]{f26, f27};
    }

    public final ImageView s() {
        return (ImageView) ((oh5.n) this.f445597s).getValue();
    }

    public final void t(MMPAGView animView) {
        kotlin.jvm.internal.o.g(animView, "animView");
        try {
            if (this.f445593o) {
                oh5.g gVar = this.f445595q;
                if (((ViewGroup) ((oh5.n) gVar).getValue()) != null) {
                    ViewGroup viewGroup = (ViewGroup) ((oh5.n) gVar).getValue();
                    if (viewGroup != null && viewGroup.indexOfChild(animView) == -1) {
                        return;
                    }
                    this.f445593o = false;
                    ViewGroup viewGroup2 = (ViewGroup) ((oh5.n) gVar).getValue();
                    if (viewGroup2 != null) {
                        viewGroup2.removeView(animView);
                    }
                    this.f445594p = null;
                }
            }
        } catch (Exception e16) {
            j42.c.a(e16, "Finder.FinderLiveVisitorShoppingEntranceWidget-hideBagAnim");
            ah0.z.a(np2.b.f313277b, "ecBagAnimRemoveViewError", false, null, null, false, false, null, 124, null);
        }
    }

    @Override // e72.o
    public int type() {
        return 16;
    }

    public final void v() {
        ul2.t tVar;
        ul2.u uVar;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f445631f;
        sf2.j5 j5Var = ((zd2.c6) iVar.P0(zd2.c6.class)).f443668w;
        Bundle bundle = new Bundle();
        if (j5Var instanceof qd2.m0) {
            bundle.putLong("PARAM_FINDER_LIVE_BUBBLE_PRODUCTID", ((qd2.m0) j5Var).f335607w);
        } else if (j5Var instanceof qd2.h0) {
            bundle.putLong("PARAM_FINDER_LIVE_BUBBLE_ADID", ((qd2.h0) j5Var).f335587w);
        }
        this.f445630e.statusChange(aj0.b.Z1, bundle);
        if (!((zd2.v0) iVar.P0(zd2.v0.class)).C4() || (tVar = (ul2.t) iVar.W0(ul2.t.class)) == null || (uVar = tVar.f374017r) == null) {
            return;
        }
        uVar.a();
        uVar.c(2016);
    }

    public final void w() throws JSONException {
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Zb((yc2.p0) mVarC, yc2.u3.E, null, null, null, null, null, 0, 0L, null, null, null, null, false, null, 16376, null);
    }

    public void x(int i16) {
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        ViewGroup viewGroup = this.f445592n;
        if (zIsTeenMode) {
            viewGroup.setVisibility(8);
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderLiveVisitorShoppingEntranceWidget", "setVisible return for isTeenMode", null);
            return;
        }
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f445631f;
        if (((zd2.v0) iVar.P0(zd2.v0.class)).W4() || i16 != 0) {
            viewGroup.setVisibility(i16);
            return;
        }
        dd ddVarV0 = iVar.V0();
        if (ddVarV0 != null) {
            ((qb2.e4) ddVarV0).m(viewGroup, i16);
        }
    }
}
