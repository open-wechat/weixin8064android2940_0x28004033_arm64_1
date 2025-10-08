package zl2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.sj;

/* loaded from: classes2.dex */
public final class u0 extends po2.c {

    /* renamed from: l, reason: collision with root package name */
    public final String f446140l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f446141m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(w0 w0Var, String title) {
        super("");
        kotlin.jvm.internal.o.g(title, "title");
        this.f446140l = title;
    }

    @Override // po2.k, po2.i
    public int a() {
        return R.layout.f45095e63;
    }

    @Override // po2.c, po2.k, po2.i
    public void c(ViewGroup viewGroup) {
        super.c(viewGroup);
        String str = this.f446140l;
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.f329213h = str;
        if (viewGroup != null) {
            View viewFindViewById = viewGroup.findViewById(R.id.qqf);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            TextView textView = (TextView) viewFindViewById;
            this.f446141m = textView;
            textView.setText(str);
            TextView textView2 = this.f446141m;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("titleTipsTv");
                throw null;
            }
            textView2.setVisibility(0);
            TextView textView3 = this.f446141m;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("titleTipsTv");
                throw null;
            }
            textView3.setTextColor(a3.f181960a.getResources().getColor(R.color.FG_1));
            TextView textView4 = this.f446141m;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("titleTipsTv");
                throw null;
            }
            sj.c(textView4);
            TextView textView5 = this.f446141m;
            if (textView5 == null) {
                kotlin.jvm.internal.o.o("titleTipsTv");
                throw null;
            }
            textView5.setTextSize(0, viewGroup.getResources().getDimension(R.dimen.f36492cb));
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
            TextView textView = this.f446141m;
            if (textView == null) {
                kotlin.jvm.internal.o.o("titleTipsTv");
                throw null;
            }
            textView.setTextColor(a3.f181960a.getResources().getColor(R.color.a0c));
            TextView textView2 = this.f446141m;
            if (textView2 != null) {
                sj.a(textView2);
                return;
            } else {
                kotlin.jvm.internal.o.o("titleTipsTv");
                throw null;
            }
        }
        TextView textView3 = this.f446141m;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("titleTipsTv");
            throw null;
        }
        textView3.setTextColor(a3.f181960a.getResources().getColor(R.color.FG_1));
        TextView textView4 = this.f446141m;
        if (textView4 != null) {
            sj.c(textView4);
        } else {
            kotlin.jvm.internal.o.o("titleTipsTv");
            throw null;
        }
    }

    @Override // po2.c
    public View m() {
        return null;
    }

    @Override // po2.c
    public int[] n() {
        return new int[]{0, 0};
    }

    @Override // po2.c
    public View o() {
        return null;
    }
}
