package zl2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class n extends po2.c {

    /* renamed from: l, reason: collision with root package name */
    public final String f446108l;

    /* renamed from: m, reason: collision with root package name */
    public final int f446109m;

    /* renamed from: n, reason: collision with root package name */
    public final int f446110n;

    /* renamed from: o, reason: collision with root package name */
    public final String f446111o;

    /* renamed from: p, reason: collision with root package name */
    public View f446112p;

    /* renamed from: q, reason: collision with root package name */
    public WeImageView f446113q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f446114r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ p f446115s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar, String title, int i16, int i17, String contentDescription) {
        super("");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(contentDescription, "contentDescription");
        this.f446115s = pVar;
        this.f446108l = title;
        this.f446109m = i16;
        this.f446110n = i17;
        this.f446111o = contentDescription;
    }

    @Override // po2.k, po2.i
    public int a() {
        return R.layout.f45095e63;
    }

    @Override // po2.c, po2.k, po2.i
    public void c(ViewGroup viewGroup) {
        super.c(viewGroup);
        this.f446112p = viewGroup;
        String str = this.f446111o;
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.f329213h = str;
        if (viewGroup != null) {
            View viewFindViewById = viewGroup.findViewById(R.id.nvj);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            this.f446113q = (WeImageView) viewFindViewById;
            View viewFindViewById2 = viewGroup.findViewById(R.id.qqf);
            kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
            this.f446114r = (TextView) viewFindViewById2;
            WeImageView weImageView = this.f446113q;
            if (weImageView == null) {
                kotlin.jvm.internal.o.o("titleIcon");
                throw null;
            }
            weImageView.s(this.f446109m, R.color.FG_1);
            String str2 = this.f446108l;
            if (str2.length() == 0) {
                TextView textView = this.f446114r;
                if (textView == null) {
                    kotlin.jvm.internal.o.o("titleTipsTv");
                    throw null;
                }
                textView.setVisibility(8);
                WeImageView weImageView2 = this.f446113q;
                if (weImageView2 == null) {
                    kotlin.jvm.internal.o.o("titleIcon");
                    throw null;
                }
                weImageView2.setVisibility(0);
            } else {
                TextView textView2 = this.f446114r;
                if (textView2 == null) {
                    kotlin.jvm.internal.o.o("titleTipsTv");
                    throw null;
                }
                textView2.setText(str2);
                TextView textView3 = this.f446114r;
                if (textView3 == null) {
                    kotlin.jvm.internal.o.o("titleTipsTv");
                    throw null;
                }
                textView3.setVisibility(0);
                TextView textView4 = this.f446114r;
                if (textView4 == null) {
                    kotlin.jvm.internal.o.o("titleTipsTv");
                    throw null;
                }
                textView4.setTextColor(a3.f181960a.getResources().getColor(R.color.FG_1));
                TextView textView5 = this.f446114r;
                if (textView5 == null) {
                    kotlin.jvm.internal.o.o("titleTipsTv");
                    throw null;
                }
                sj.c(textView5);
                WeImageView weImageView3 = this.f446113q;
                if (weImageView3 == null) {
                    kotlin.jvm.internal.o.o("titleIcon");
                    throw null;
                }
                weImageView3.setVisibility(8);
            }
            if (!this.f446115s.isBelongFragment()) {
                return;
            }
            TextView textView6 = this.f446114r;
            if (textView6 == null) {
                kotlin.jvm.internal.o.o("titleTipsTv");
                throw null;
            }
            textView6.setTextSize(0, viewGroup.getResources().getDimension(R.dimen.f36492cb));
            viewGroup.setPadding(viewGroup.getResources().getDimensionPixelSize(R.dimen.f36490c9), 0, viewGroup.getResources().getDimensionPixelSize(R.dimen.f36490c9), 0);
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            layoutParams.height = viewGroup.getResources().getDimensionPixelSize(R.dimen.amd);
            viewGroup.setLayoutParams(layoutParams);
            viewGroup.setBackgroundResource(R.drawable.cyz);
        }
    }

    @Override // po2.k, po2.i
    public void d(boolean z16, ViewGroup tabView) {
        kotlin.jvm.internal.o.g(tabView, "tabView");
        super.d(z16, tabView);
        if (z16) {
            WeImageView weImageView = this.f446113q;
            if (weImageView == null) {
                kotlin.jvm.internal.o.o("titleIcon");
                throw null;
            }
            weImageView.s(this.f446110n, R.color.a0c);
            TextView textView = this.f446114r;
            if (textView == null) {
                kotlin.jvm.internal.o.o("titleTipsTv");
                throw null;
            }
            textView.setTextColor(a3.f181960a.getResources().getColor(R.color.a0c));
            TextView textView2 = this.f446114r;
            if (textView2 != null) {
                sj.a(textView2);
                return;
            } else {
                kotlin.jvm.internal.o.o("titleTipsTv");
                throw null;
            }
        }
        WeImageView weImageView2 = this.f446113q;
        if (weImageView2 == null) {
            kotlin.jvm.internal.o.o("titleIcon");
            throw null;
        }
        weImageView2.s(this.f446109m, R.color.FG_1);
        TextView textView3 = this.f446114r;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("titleTipsTv");
            throw null;
        }
        textView3.setTextColor(a3.f181960a.getResources().getColor(R.color.FG_1));
        TextView textView4 = this.f446114r;
        if (textView4 != null) {
            sj.c(textView4);
        } else {
            kotlin.jvm.internal.o.o("titleTipsTv");
            throw null;
        }
    }

    @Override // po2.c
    public View m() {
        if (!(!this.f446115s.isBelongFragment())) {
            return null;
        }
        View view = this.f446112p;
        return view == null ? this.f329215j : view;
    }

    @Override // po2.c
    public int[] n() {
        return new int[]{0, 0};
    }

    @Override // po2.c
    public View o() {
        if (!(!this.f446115s.isBelongFragment())) {
            return null;
        }
        View view = this.f446112p;
        return view == null ? this.f329215j : view;
    }
}
