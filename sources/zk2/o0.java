package zk2;

import android.content.Context;
import android.content.res.Resources;
import android.text.Layout;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f445694a;

    /* renamed from: b, reason: collision with root package name */
    public final String f445695b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f445696c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f445697d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f445698e;

    /* renamed from: f, reason: collision with root package name */
    public int f445699f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f445700g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f445701h;

    /* renamed from: i, reason: collision with root package name */
    public di5.a f445702i;

    /* renamed from: j, reason: collision with root package name */
    public int f445703j;

    /* renamed from: k, reason: collision with root package name */
    public int f445704k;

    /* renamed from: l, reason: collision with root package name */
    public final oh5.g f445705l;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f445706m;

    public o0(Context context, ViewGroup parent) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(parent, "parent");
        this.f445694a = parent;
        this.f445695b = "FinderLiveShopDiscountView";
        this.f445696c = oh5.h.a(new k0(context, this));
        this.f445697d = oh5.h.a(new j0(this));
        this.f445698e = oh5.h.a(new i0(this));
        this.f445700g = oh5.h.a(new l0(this));
        this.f445701h = oh5.h.a(new m0(this));
        this.f445705l = oh5.h.a(new h0(this));
        this.f445706m = oh5.h.a(new n0(this));
    }

    public final void a(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        com.tencent.mm.sdk.platformtools.m2.j(this.f445695b, "attachToParent " + i16 + '}', null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, 0, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36550dv), 0);
        if (parent.indexOfChild(d()) == -1) {
            if (i16 <= parent.getChildCount()) {
                parent.addView(d(), i16, layoutParams);
            } else {
                parent.addView(d(), 0, layoutParams);
            }
        }
    }

    public final void b(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f445695b, "detach " + this.f445703j + " source:" + i16, null);
        ((com.tencent.mm.sdk.platformtools.e4) ((oh5.n) this.f445706m).getValue()).d();
        this.f445702i = null;
        this.f445699f = 0;
        this.f445703j = 0;
        this.f445704k = 0;
        md2.k4 k4Var = md2.k4.f304092a;
        View viewD = d();
        kotlin.jvm.internal.o.f(viewD, "<get-discountView>(...)");
        k4Var.Q2(viewD);
    }

    public final TextView c() {
        return (TextView) ((oh5.n) this.f445698e).getValue();
    }

    public final View d() {
        return (View) ((oh5.n) this.f445696c).getValue();
    }

    public final TextView e() {
        return (TextView) ((oh5.n) this.f445701h).getValue();
    }

    public final int f() {
        float f16;
        int i16;
        int measuredWidth = d().getMeasuredWidth();
        if (measuredWidth > 0) {
            return measuredWidth;
        }
        oh5.g gVar = this.f445697d;
        float desiredWidth = Layout.getDesiredWidth(((TextView) ((oh5.n) gVar).getValue()).getText().toString(), ((TextView) ((oh5.n) gVar).getValue()).getPaint());
        ViewGroup.LayoutParams layoutParams = ((TextView) ((oh5.n) gVar).getValue()).getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        float desiredWidth2 = Layout.getDesiredWidth(c().getText().toString(), c().getPaint());
        ViewGroup.LayoutParams layoutParams2 = c().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        float desiredWidth3 = Layout.getDesiredWidth(e().getText().toString(), e().getPaint());
        ViewGroup.LayoutParams layoutParams3 = e().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
        ViewGroup.LayoutParams layoutParams4 = ((View) ((oh5.n) this.f445700g).getValue()).getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
        if (this.f445703j > 0) {
            f16 = desiredWidth + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + desiredWidth2 + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin + desiredWidth3 + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin + marginLayoutParams4.leftMargin;
            i16 = marginLayoutParams4.rightMargin;
        } else {
            f16 = desiredWidth + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + desiredWidth3 + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin + marginLayoutParams4.leftMargin;
            i16 = marginLayoutParams4.rightMargin;
        }
        return (int) (f16 + i16);
    }

    public final void g(String str, int i16) throws Resources.NotFoundException {
        TextView textViewC = c();
        if (i16 > 0) {
            str = c().getContext().getResources().getString(R.string.edr, Integer.valueOf(i16), str);
        }
        textViewC.setText(str);
        if (this.f445699f <= 0) {
            float desiredWidth = Layout.getDesiredWidth(c().getText().toString(), c().getPaint());
            if (desiredWidth > 0.0f) {
                c().getLayoutParams().width = (int) (com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.f36550dv) + desiredWidth);
            }
            com.tencent.mm.sdk.platformtools.m2.j(this.f445695b, hashCode() + " countDownTvWidth:" + this.f445699f + " to " + desiredWidth + '(' + c().getLayoutParams().width + ')', null);
            this.f445699f = (int) desiredWidth;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(java.lang.String r11, wq4.mw3 r12, boolean r13, di5.a r14) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 440
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zk2.o0.h(java.lang.String, wq4.mw3, boolean, di5.a):void");
    }
}
