package zk2;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveReplayUI;
import com.tencent.mm.plugin.finder.live.plugin.y70;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopCountDownAnimView;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopPromoteContainer;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShoppingPriceView;
import com.tencent.mm.plugin.finder.view.FinderLiveShoppingCouponView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import dz0.sa;
import java.util.ArrayList;
import java.util.LinkedList;
import qb2.dd;
import qb2.nc;
import wq4.al2;
import wq4.at5;
import wq4.b60;
import wq4.qx1;

/* loaded from: classes3.dex */
public final class m3 extends FrameLayout {
    public final FinderLiveShopCountDownAnimView A;
    public FinderLiveShoppingCouponView B;
    public final ImageView C;
    public h2 D;
    public int E;
    public kotlinx.coroutines.q2 F;
    public final TextView G;
    public View H;
    public TextView I;

    /* renamed from: J */
    public ImageView f445655J;
    public final ArrayList K;
    public sf2.q2 L;
    public final qb2.f M;
    public di5.a N;
    public kotlinx.coroutines.q2 P;
    public final long Q;
    public tb2.e R;

    /* renamed from: d */
    public final ViewGroup f445656d;

    /* renamed from: e */
    public final aj0.c f445657e;

    /* renamed from: f */
    public final al2 f445658f;

    /* renamed from: g */
    public final y70 f445659g;

    /* renamed from: h */
    public final String f445660h;

    /* renamed from: i */
    public final View f445661i;

    /* renamed from: m */
    public final View f445662m;

    /* renamed from: n */
    public ViewGroup f445663n;

    /* renamed from: o */
    public final ViewGroup f445664o;

    /* renamed from: p */
    public final ImageView f445665p;

    /* renamed from: q */
    public final ImageView f445666q;

    /* renamed from: r */
    public final FinderLiveShopPromoteContainer f445667r;

    /* renamed from: s */
    public final View f445668s;

    /* renamed from: t */
    public final TextView f445669t;

    /* renamed from: u */
    public final TextView f445670u;

    /* renamed from: v */
    public final TextView f445671v;

    /* renamed from: w */
    public final FinderLiveShoppingPriceView f445672w;

    /* renamed from: x */
    public final WeImageView f445673x;

    /* renamed from: y */
    public final WeImageView f445674y;

    /* renamed from: z */
    public final LinearLayout f445675z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(Context context, ViewGroup entranceRoot, ViewGroup parent, aj0.c statusMonitor, al2 al2Var, y70 plugin) throws Resources.NotFoundException {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(entranceRoot, "entranceRoot");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f445656d = parent;
        this.f445657e = statusMonitor;
        this.f445658f = al2Var;
        this.f445659g = plugin;
        this.f445660h = "Finder.LiveShoppingBubbleWidget";
        context.getResources().getDimensionPixelOffset(R.dimen.yx);
        context.getResources().getDimensionPixelOffset(R.dimen.cn);
        com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.bl);
        s65.x.a(context, 2.0f);
        s65.x.a(context, 20.0f);
        s65.x.a(context, 12.0f);
        this.K = new ArrayList();
        this.L = new sf2.q2();
        this.M = new qb2.f(al2Var);
        this.Q = 5000L;
        x2 x2Var = new x2(this);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dau, (ViewGroup) this, true);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f445661i = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.fm5);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f445662m = viewFindViewById;
        this.f445664o = (ViewGroup) viewInflate.findViewById(R.id.hhj);
        View viewFindViewById2 = viewInflate.findViewById(R.id.l74);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f445665p = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.t_a);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f445666q = (ImageView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.lce);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f445667r = (FinderLiveShopPromoteContainer) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.cug);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f445668s = viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.cux);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById6;
        this.f445669t = textView;
        textView.setTextSize(2, 12.0f);
        View viewFindViewById7 = viewInflate.findViewById(R.id.l6m);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById7;
        this.f445670u = textView2;
        textView2.setTextSize(2, 14.0f);
        View viewFindViewById8 = viewInflate.findViewById(R.id.l7n);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f445671v = (TextView) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R.id.l58);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f445672w = (FinderLiveShoppingPriceView) viewFindViewById9;
        this.B = (FinderLiveShoppingCouponView) viewInflate.findViewById(R.id.ckg);
        View viewFindViewById10 = viewInflate.findViewById(R.id.lc_);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f445675z = (LinearLayout) viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(R.id.bys);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        WeImageView weImageView = (WeImageView) viewFindViewById11;
        this.f445673x = weImageView;
        View viewFindViewById12 = viewInflate.findViewById(R.id.bzl);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        WeImageView weImageView2 = (WeImageView) viewFindViewById12;
        this.f445674y = weImageView2;
        View viewFindViewById13 = viewInflate.findViewById(R.id.r_d);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.A = (FinderLiveShopCountDownAnimView) viewFindViewById13;
        md2.k4.b3(md2.k4.f304092a, weImageView, 0, 0, 6, null);
        weImageView.setOnClickListener(x2Var);
        weImageView2.setOnClickListener(x2Var);
        View viewFindViewById14 = viewInflate.findViewById(R.id.l6c);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById14;
        this.G = textView3;
        View viewFindViewById15 = viewInflate.findViewById(R.id.tpb);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        this.H = viewFindViewById15;
        View viewFindViewById16 = viewInflate.findViewById(R.id.tpd);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        this.I = (TextView) viewFindViewById16;
        View viewFindViewById17 = viewInflate.findViewById(R.id.tpc);
        kotlin.jvm.internal.o.f(viewFindViewById17, "findViewById(...)");
        this.f445655J = (ImageView) viewFindViewById17;
        this.H.setOnClickListener(new s2(this));
        this.I.setTextSize(2, 14.0f);
        textView3.setOnClickListener(new t2(this));
        textView3.setTextSize(2, 14.0f);
        View viewFindViewById18 = viewInflate.findViewById(R.id.qbe);
        kotlin.jvm.internal.o.f(viewFindViewById18, "findViewById(...)");
        this.C = (ImageView) viewFindViewById18;
        FinderLiveShoppingCouponView finderLiveShoppingCouponView = this.B;
        if (finderLiveShoppingCouponView != null) {
            finderLiveShoppingCouponView.setCallback(new u2(this, context));
        }
        setClipChildren(false);
    }

    public static final void a(m3 m3Var) {
        oh5.f0 f0Var;
        o0 o0Var;
        ViewGroup viewGroup = m3Var.f445663n;
        if (viewGroup != null) {
            viewGroup.setTag(null);
        }
        h2 h2Var = m3Var.D;
        if (h2Var != null && (o0Var = h2Var.f445542d) != null) {
            o0Var.b(3);
        }
        m3Var.g();
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if (k0Var != null) {
            aj0.b bVar = aj0.b.H2;
            Bundle bundle = new Bundle();
            tb2.e eVar = m3Var.R;
            sf2.j5 j5Var = eVar != null ? ((zd2.c6) eVar.a(zd2.c6.class)).f443668w : null;
            if (j5Var != null) {
                qx1 qx1Var = new qx1();
                sa saVar = (sa) j5Var;
                qx1Var.set(4, Long.valueOf(saVar.c()));
                if (j5Var instanceof qd2.m0) {
                    qx1Var.set(0, 5);
                } else if (j5Var instanceof qd2.k0) {
                    qx1Var.set(0, 6);
                }
                qx1Var.set(2, new com.tencent.mm.protobuf.g(saVar.b().toByteArray()));
                bundle.putByteArray("PARAM_FINDER_LIVE_PROMOTE_DATA", qx1Var.toByteArray());
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.j(m3Var.f445660h, "[hideShoppingBubble] but not promotting product", null);
            }
            k0Var.statusChange(bVar, bundle);
        }
        m3Var.f445659g.v1(false);
        m3Var.f445667r.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveShopPromoteContainer", "recycled", null);
    }

    public static final void b(m3 m3Var, qd2.m0 m0Var, int i16) throws Resources.NotFoundException {
        m3Var.getClass();
        String str = m3Var.f445660h;
        com.tencent.mm.sdk.platformtools.m2.j(str, "parse showBox index " + i16, null);
        LinkedList list = m0Var.f335606v.getList(55);
        at5 at5Var = list != null ? (at5) ph5.n0.Y(list, i16) : null;
        LinkedList list2 = at5Var != null ? at5Var.getList(0) : null;
        boolean z16 = list2 == null || list2.isEmpty();
        LinearLayout linearLayout = m3Var.f445675z;
        if (z16) {
            h2 h2Var = m3Var.D;
            if (h2Var != null) {
                h2Var.b(str, linearLayout);
                return;
            }
            return;
        }
        int measuredWidth = linearLayout.getMeasuredWidth();
        com.tencent.mm.sdk.platformtools.m2.j(str, "parse showbox, promoteGroupWidth = " + measuredWidth, null);
        if (m3Var.f445659g.v0()) {
            m3Var.getContext().getResources().getDimensionPixelOffset(R.dimen.yr);
        } else {
            m3Var.getContext().getResources().getDimensionPixelOffset(R.dimen.yy);
            nk.b(m3Var.getContext());
            s65.x.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 124.0f);
        }
        h2 h2Var2 = m3Var.D;
        if (h2Var2 == null) {
            Context context = m3Var.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            h2Var2 = new h2(context, null, 2, null);
        }
        m3Var.D = h2Var2;
        ld2.u.n(m3Var.f445659g, null, null, new d3(m3Var, list2, measuredWidth, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:191:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0419  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void f(zk2.m3 r35, wq4.cu2 r36, boolean r37, boolean r38, int r39, java.lang.Object r40) {
        /*
            Method dump skipped, instructions count: 1082
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zk2.m3.f(zk2.m3, wq4.cu2, boolean, boolean, int, java.lang.Object):void");
    }

    private final void setupCouponView(boolean z16) throws Resources.NotFoundException {
        ViewGroup viewGroup = this.f445664o;
        if (viewGroup != null) {
            viewGroup.setVisibility(z16 ? 8 : 0);
        }
        this.f445673x.setVisibility((z16 || (getContext() instanceof FinderLiveReplayUI) || kotlin.jvm.internal.o.b(((h62.h) this.f445659g.P0(h62.h.class)).f259271f.getValue(), Boolean.TRUE)) ? 8 : 0);
        FinderLiveShoppingCouponView finderLiveShoppingCouponView = this.B;
        if (finderLiveShoppingCouponView != null) {
            finderLiveShoppingCouponView.setVisibility(z16 ? 0 : 8);
        }
        WeImageView weImageView = this.f445674y;
        if (!z16 || d()) {
            weImageView.setVisibility(8);
        } else {
            weImageView.setVisibility(0);
        }
        if (z16) {
            is4.a.f(getContext(), R.dimen.cn);
        } else if (d() || getContext().getResources().getConfiguration().orientation != 2) {
            is4.a.f(getContext(), R.dimen.ys);
        } else {
            is4.a.f(getContext(), R.dimen.bu);
        }
    }

    public final void c(Context context, qd2.k0 item) {
        dd ddVarV0;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(item, "item");
        md2.k4.f304092a.g3(context, true);
        boolean zD = d();
        y70 y70Var = this.f445659g;
        w62.c cVar = w62.c.f389175a;
        String str = item.f335599w;
        if (!zD) {
            tb2.e eVar = this.R;
            kotlin.jvm.internal.o.d(eVar);
            w62.c.c(cVar, eVar, 5, 6, String.valueOf(str), 0, null, 0, 0, null, 0, 1008, null);
            tb2.e eVar2 = this.R;
            if (eVar2 == null || (ddVarV0 = y70Var.V0()) == null) {
                return;
            }
            ((qb2.e4) ddVarV0).N((MMActivity) context, ((zd2.x0) eVar2.a(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) eVar2.a(zd2.x0.class)).f444313m, ((zd2.v0) eVar2.a(zd2.v0.class)).f444185n, ((zd2.x0) eVar2.a(zd2.x0.class)).f444314n, item.f335600x, 3, ((zd2.v0) eVar2.a(zd2.v0.class)).f444126b5, new b3(context, this, eVar2, item));
            return;
        }
        tb2.e eVar3 = this.R;
        kotlin.jvm.internal.o.d(eVar3);
        w62.c.c(cVar, eVar3, 5, 6, String.valueOf(str), 0, null, 0, 0, null, 0, 1008, null);
        tb2.e eVar4 = this.R;
        if (eVar4 != null) {
            uk2.r2.f373824a.a(eVar4, false);
        }
        dd ddVarV02 = y70Var.V0();
        if (ddVarV02 != null) {
            MMActivity mMActivity = (MMActivity) context;
            String str2 = item.f335600x;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = str2;
            int i16 = item.f335598v.getInteger(26) == 1 ? 1 : 0;
            b60 b60Var = (b60) item.f335598v.getCustom(24);
            ((qb2.e4) ddVarV02).V(mMActivity, str3, 2, i16, b60Var != null ? b60Var.getLong(0) : 0L, new z2(context, this, item));
        }
    }

    public final boolean d() {
        if (!md2.k4.f304092a.A1()) {
            tb2.e eVar = this.R;
            if (!(eVar != null ? ((zd2.v0) eVar.a(zd2.v0.class)).Q : false)) {
                return false;
            }
        }
        return true;
    }

    public final void e(qd2.k0 data, boolean z16) {
        tb2.e eVar;
        n82.b bVar;
        kotlin.jvm.internal.o.g(data, "data");
        kotlinx.coroutines.q2 q2Var = this.P;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        boolean zD = d();
        if (z16) {
            FinderLiveShoppingCouponView finderLiveShoppingCouponView = this.B;
            if (finderLiveShoppingCouponView != null) {
                finderLiveShoppingCouponView.c(data, zD, false);
            }
        } else {
            FinderLiveShoppingCouponView finderLiveShoppingCouponView2 = this.B;
            if (finderLiveShoppingCouponView2 != null) {
                finderLiveShoppingCouponView2.c(data, zD, false);
                finderLiveShoppingCouponView2.getLayoutParams().height = is4.a.f(getContext(), zD ? R.dimen.yz : R.dimen.z0);
            }
            setupCouponView(true);
            long itemId = data.getItemId();
            y70 y70Var = this.f445659g;
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            ld2.u.n(y70Var, kotlinx.coroutines.internal.b0.f293133a, null, new w2(itemId, this, null), 2, null);
        }
        if (md2.k4.f304092a.A1() || data.f335598v.getInteger(21) != 0 || (eVar = this.R) == null || (bVar = eVar.f363005i) == null) {
            return;
        }
        kotlinx.coroutines.o0 o0Var2 = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(bVar, kotlinx.coroutines.internal.b0.f293133a, null, new h3(this, data, null), 2, null);
    }

    public final void g() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f445660h, "stop play shoBox, job = " + this.F, null);
        kotlinx.coroutines.q2 q2Var = this.F;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.F = null;
    }

    public final TextView getActionBtn() {
        return this.G;
    }

    public final View getActionBtnNew() {
        return this.H;
    }

    public final ImageView getActionBtnNewIcon() {
        return this.f445655J;
    }

    public final TextView getActionBtnNewTv() {
        return this.I;
    }

    public final View getBubbleRoot() {
        return this.f445661i;
    }

    public final FinderLiveShoppingCouponView getCouponView() {
        return this.B;
    }

    public final kotlinx.coroutines.q2 getJob() {
        return this.P;
    }

    public final tb2.e getLiveData() {
        return this.R;
    }

    public final y70 getPlugin() {
        return this.f445659g;
    }

    public final al2 getReportObj() {
        return this.f445658f;
    }

    public final sf2.q2 getShoppingUIConfig() {
        return this.L;
    }

    public final h2 getShowBox() {
        return this.D;
    }

    public final di5.a getUserActionClick() {
        return this.N;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        o0 o0Var;
        super.onDetachedFromWindow();
        qb2.f fVar = this.M;
        kotlinx.coroutines.x0 x0Var = fVar.f334321b;
        if (x0Var != null) {
            kotlinx.coroutines.y0.c(x0Var, null);
        }
        fVar.b();
        h2 h2Var = this.D;
        if (h2Var != null && (o0Var = h2Var.f445542d) != null) {
            o0Var.b(3);
        }
        g();
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setActionBtn(qd2.m0 r19) {
        /*
            Method dump skipped, instructions count: 635
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zk2.m3.setActionBtn(qd2.m0):void");
    }

    public final void setActionBtnNew(View view) {
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.H = view;
    }

    public final void setActionBtnNewIcon(ImageView imageView) {
        kotlin.jvm.internal.o.g(imageView, "<set-?>");
        this.f445655J = imageView;
    }

    public final void setActionBtnNewTv(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.I = textView;
    }

    public final void setCouponView(FinderLiveShoppingCouponView finderLiveShoppingCouponView) {
        this.B = finderLiveShoppingCouponView;
    }

    public final void setJob(kotlinx.coroutines.q2 q2Var) {
        this.P = q2Var;
    }

    public final void setLiveData(tb2.e eVar) {
        this.R = eVar;
    }

    public final void setShoppingUIConfig(sf2.q2 q2Var) {
        kotlin.jvm.internal.o.g(q2Var, "<set-?>");
        this.L = q2Var;
    }

    public final void setUserActionClick(di5.a aVar) {
        this.N = aVar;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        ViewGroup viewGroup = this.f445663n;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(i16);
    }
}
