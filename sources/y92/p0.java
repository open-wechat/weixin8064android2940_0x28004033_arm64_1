package y92;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.be0;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import md2.k4;
import x52.nl;
import yc2.a4;

/* loaded from: classes3.dex */
public final class p0 extends com.tencent.mm.plugin.finder.live.widget.f implements View.OnClickListener {

    /* renamed from: h, reason: collision with root package name */
    public final aj0.c f433139h;

    /* renamed from: i, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.plugin.i f433140i;

    /* renamed from: m, reason: collision with root package name */
    public v72.x0 f433141m;

    /* renamed from: n, reason: collision with root package name */
    public int f433142n;

    /* renamed from: o, reason: collision with root package name */
    public int f433143o;

    /* renamed from: p, reason: collision with root package name */
    public s92.a f433144p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(Context context, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        super(context, false, null, false, 14, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f433139h = statusMonitor;
        this.f433140i = basePlugin;
        this.f433143o = 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public View c() {
        nl nlVar = nl.f420402a;
        if (!(((Number) ((o32.g) ((oh5.n) nl.K).getValue()).p()).intValue() == 1)) {
            return null;
        }
        WeImageView weImageView = new WeImageView(this.f111732d);
        weImageView.setIconColor(weImageView.getContext().getResources().getColor(R.color.FG_0));
        weImageView.setLayoutParams(new ViewGroup.LayoutParams(is4.a.b(weImageView.getContext(), 24), is4.a.b(weImageView.getContext(), 24)));
        weImageView.setImageResource(R.raw.icons_outlined_screen_effect_medium);
        return weImageView;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.ava;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public String l() throws Resources.NotFoundException {
        v72.x0 x0Var = this.f433141m;
        if (x0Var == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        String string = x0Var.f379990a.getResources().getString(R.string.f47757ei2);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        int i16 = R.id.a6v;
        WeImageView weImageView = (WeImageView) q5.b.a(rootView, R.id.a6v);
        if (weImageView != null) {
            i16 = R.id.f40017a71;
            LinearLayout linearLayout = (LinearLayout) q5.b.a(rootView, R.id.f40017a71);
            if (linearLayout != null) {
                i16 = R.id.f43697oz4;
                WeImageView weImageView2 = (WeImageView) q5.b.a(rootView, R.id.f43697oz4);
                if (weImageView2 != null) {
                    i16 = R.id.oz_;
                    LinearLayout linearLayout2 = (LinearLayout) q5.b.a(rootView, R.id.oz_);
                    if (linearLayout2 != null) {
                        this.f433141m = new v72.x0((LinearLayout) rootView, weImageView, linearLayout, weImageView2, linearLayout2);
                        linearLayout2.setOnClickListener(this);
                        v72.x0 x0Var = this.f433141m;
                        if (x0Var != null) {
                            x0Var.f379991b.setOnClickListener(this);
                            return;
                        } else {
                            kotlin.jvm.internal.o.o("viewBinding");
                            throw null;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i16)));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicRequestPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        v72.x0 x0Var = this.f433141m;
        if (x0Var == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        int id6 = x0Var.f379992c.getId();
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f433140i;
        Context context = this.f111732d;
        if (numValueOf != null && numValueOf.intValue() == id6) {
            k4 k4Var = k4.f304092a;
            Context context2 = this.f111732d;
            tb2.e eVarS0 = iVar.S0();
            String string = context.getString(R.string.ec6);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = context.getString(R.string.f47711ec4);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            if (k4Var.D(context2, eVarS0, string, string2, new l0(this))) {
                a();
                ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicRequestPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            x();
        } else {
            v72.x0 x0Var2 = this.f433141m;
            if (x0Var2 == null) {
                kotlin.jvm.internal.o.o("viewBinding");
                throw null;
            }
            int id7 = x0Var2.f379991b.getId();
            if (numValueOf != null && numValueOf.intValue() == id7) {
                k4 k4Var2 = k4.f304092a;
                Context context3 = this.f111732d;
                tb2.e eVarS02 = iVar.S0();
                String string3 = context.getString(R.string.ec6);
                kotlin.jvm.internal.o.f(string3, "getString(...)");
                String string4 = context.getString(R.string.f47711ec4);
                kotlin.jvm.internal.o.f(string4, "getString(...)");
                if (k4Var2.D(context3, eVarS02, string3, string4, new m0(this))) {
                    a();
                    ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicRequestPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
                w();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicRequestPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void t() {
        a();
        a4 a4Var = a4.C;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicReportUtil", "reportLink21084 action: 26", null);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Xd((yc2.p0) mVarC, a4Var, null, 0, 6, null);
        this.f433139h.statusChange(aj0.b.f3738a3, null);
        be0 be0Var = (be0) this.f433140i.W0(be0.class);
        if (be0Var != null) {
            be0Var.I = new n0(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w() {
        /*
            Method dump skipped, instructions count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y92.p0.w():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void x() {
        /*
            Method dump skipped, instructions count: 386
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y92.p0.x():void");
    }
}
