package y92;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import qb2.h4;
import tw4.u7;
import zd2.d4;

/* loaded from: classes3.dex */
public final class p2 extends com.tencent.mm.plugin.finder.live.widget.f implements View.OnClickListener {

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.plugin.i f433146h;

    /* renamed from: i, reason: collision with root package name */
    public v72.d1 f433147i;

    /* renamed from: m, reason: collision with root package name */
    public int f433148m;

    /* renamed from: n, reason: collision with root package name */
    public int f433149n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f433150o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(Context context, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        super(context, false, null, false, 14, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f433146h = basePlugin;
        this.f433150o = oh5.h.a(new o2(context, this));
        this.f111735g.c(context.getResources().getDrawable(R.drawable.aja));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public View c() {
        return e();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.f45016dl1;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public String l() throws Resources.NotFoundException {
        String string = this.f111732d.getResources().getString(R.string.m0x);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        int i16 = R.id.r7p;
        WeImageView weImageView = (WeImageView) q5.b.a(rootView, R.id.r7p);
        if (weImageView != null) {
            i16 = R.id.r7q;
            RelativeLayout relativeLayout = (RelativeLayout) q5.b.a(rootView, R.id.r7q);
            if (relativeLayout != null) {
                i16 = R.id.r7r;
                TextView textView = (TextView) q5.b.a(rootView, R.id.r7r);
                if (textView != null) {
                    i16 = R.id.r8t;
                    TextView textView2 = (TextView) q5.b.a(rootView, R.id.r8t);
                    if (textView2 != null) {
                        i16 = R.id.jux;
                        WeImageView weImageView2 = (WeImageView) q5.b.a(rootView, R.id.jux);
                        if (weImageView2 != null) {
                            i16 = R.id.f42371qv0;
                            RelativeLayout relativeLayout2 = (RelativeLayout) q5.b.a(rootView, R.id.f42371qv0);
                            if (relativeLayout2 != null) {
                                i16 = R.id.f42372qv1;
                                TextView textView3 = (TextView) q5.b.a(rootView, R.id.f42372qv1);
                                if (textView3 != null) {
                                    i16 = R.id.f42373qv2;
                                    TextView textView4 = (TextView) q5.b.a(rootView, R.id.f42373qv2);
                                    if (textView4 != null) {
                                        this.f433147i = new v72.d1((LinearLayout) rootView, weImageView, relativeLayout, textView, textView2, weImageView2, relativeLayout2, textView3, textView4);
                                        relativeLayout2.setOnClickListener(this);
                                        v72.d1 d1Var = this.f433147i;
                                        if (d1Var != null) {
                                            d1Var.f379675c.setOnClickListener(this);
                                            return;
                                        } else {
                                            kotlin.jvm.internal.o.o("viewBinding");
                                            throw null;
                                        }
                                    }
                                }
                            }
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
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveVoiceRoomModePanel", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        v72.d1 d1Var = this.f433147i;
        if (d1Var == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        int id6 = d1Var.f379677e.getId();
        int i16 = 2;
        if (numValueOf == null || numValueOf.intValue() != id6) {
            v72.d1 d1Var2 = this.f433147i;
            if (d1Var2 == null) {
                kotlin.jvm.internal.o.o("viewBinding");
                throw null;
            }
            int id7 = d1Var2.f379675c.getId();
            if (numValueOf != null && numValueOf.intValue() == id7) {
                i16 = 8;
            }
        }
        this.f433149n = i16;
        y(i16);
        x(this.f433149n != this.f433148m);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveVoiceRoomModePanel", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void t() throws Resources.NotFoundException {
        a();
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f433146h;
        h4 h4Var = ((d4) iVar.P0(d4.class)).Y;
        Context context = this.f111732d;
        if (h4Var != null && ((zd2.x0) iVar.P0(zd2.x0.class)).O3()) {
            u7.makeText(context, context.getResources().getString(R.string.m3y), 0).show();
            return;
        }
        int i16 = this.f433149n;
        String string = "";
        if (((zd2.x0) iVar.P0(zd2.x0.class)).N3()) {
            if (!((ae2.g) iVar.P0(ae2.g.class)).f2617r.isEmpty()) {
                string = context.getResources().getString(R.string.e0d);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            }
        } else if (((d4) iVar.P0(d4.class)).f443714w.size() > 0) {
            if (i16 == 2) {
                string = context.getResources().getString(R.string.m0w, context.getResources().getString(R.string.m0f));
                kotlin.jvm.internal.o.f(string, "getString(...)");
            } else if (i16 != 8) {
                string = context.getResources().getString(R.string.m0w, context.getResources().getString(R.string.m0n));
                kotlin.jvm.internal.o.f(string, "getString(...)");
            } else {
                string = context.getResources().getString(R.string.m0w, context.getResources().getString(R.string.epw));
                kotlin.jvm.internal.o.f(string, "getString(...)");
            }
        }
        if (!(string.length() > 0)) {
            w();
            return;
        }
        l2 l2Var = (l2) ((oh5.n) this.f433150o).getValue();
        int i17 = this.f433149n;
        l2Var.getClass();
        l2Var.u();
        TextView textView = l2Var.f433102m;
        if (textView == null) {
            kotlin.jvm.internal.o.o("headerTextView");
            throw null;
        }
        textView.setText(string);
        TextView textView2 = l2Var.f433105p;
        if (textView2 != null) {
            textView2.setVisibility(i17 != 8 ? 8 : 0);
        } else {
            kotlin.jvm.internal.o.o("secondText");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void u() {
        super.u();
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f433146h;
        this.f433148m = ((zd2.x0) iVar.P0(zd2.x0.class)).I3();
        y(((zd2.x0) iVar.P0(zd2.x0.class)).I3());
        x(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 569
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y92.p2.w():void");
    }

    public final void x(boolean z16) {
        TextView textView;
        View view = this.f111734f;
        if (z16) {
            textView = view instanceof TextView ? (TextView) view : null;
            if (textView != null) {
                textView.setTextColor(textView.getContext().getResources().getColor(R.color.aaz));
                textView.setEnabled(true);
                return;
            }
            return;
        }
        textView = view instanceof TextView ? (TextView) view : null;
        if (textView != null) {
            textView.setTextColor(textView.getContext().getResources().getColor(R.color.BW_0_Alpha_0_2));
            textView.setEnabled(false);
        }
    }

    public final void y(int i16) {
        if (i16 == 8) {
            v72.d1 d1Var = this.f433147i;
            if (d1Var == null) {
                kotlin.jvm.internal.o.o("viewBinding");
                throw null;
            }
            d1Var.f379674b.setVisibility(0);
            v72.d1 d1Var2 = this.f433147i;
            if (d1Var2 != null) {
                d1Var2.f379676d.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.o.o("viewBinding");
                throw null;
            }
        }
        v72.d1 d1Var3 = this.f433147i;
        if (d1Var3 == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        d1Var3.f379674b.setVisibility(8);
        v72.d1 d1Var4 = this.f433147i;
        if (d1Var4 != null) {
            d1Var4.f379676d.setVisibility(0);
        } else {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
    }
}
