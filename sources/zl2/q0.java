package zl2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.sj;

/* loaded from: classes2.dex */
public final class q0 extends po2.c {

    /* renamed from: l, reason: collision with root package name */
    public final String f446131l;

    /* renamed from: m, reason: collision with root package name */
    public View f446132m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f446133n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(String title) {
        super("");
        kotlin.jvm.internal.o.g(title, "title");
        this.f446131l = title;
    }

    @Override // po2.k, po2.i
    public int a() {
        return R.layout.f45095e63;
    }

    @Override // po2.c, po2.k, po2.i
    public void c(ViewGroup viewGroup) {
        super.c(viewGroup);
        this.f446132m = viewGroup;
        if (viewGroup != null) {
            String str = this.f446131l;
            viewGroup.setContentDescription(str);
            View viewFindViewById = viewGroup.findViewById(R.id.qqf);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            TextView textView = (TextView) viewFindViewById;
            this.f446133n = textView;
            textView.setText(str);
            TextView textView2 = this.f446133n;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("titleTipsTv");
                throw null;
            }
            textView2.setVisibility(0);
            TextView textView3 = this.f446133n;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("titleTipsTv");
                throw null;
            }
            textView3.setTextColor(a3.f181960a.getResources().getColor(R.color.FG_1));
            TextView textView4 = this.f446133n;
            if (textView4 != null) {
                sj.c(textView4);
            } else {
                kotlin.jvm.internal.o.o("titleTipsTv");
                throw null;
            }
        }
    }

    @Override // po2.k, po2.i
    public void d(boolean z16, ViewGroup tabView) {
        kotlin.jvm.internal.o.g(tabView, "tabView");
        super.d(z16, tabView);
        if (z16) {
            TextView textView = this.f446133n;
            if (textView == null) {
                kotlin.jvm.internal.o.o("titleTipsTv");
                throw null;
            }
            textView.setTextColor(a3.f181960a.getResources().getColor(R.color.a0c));
            TextView textView2 = this.f446133n;
            if (textView2 != null) {
                sj.a(textView2);
                return;
            } else {
                kotlin.jvm.internal.o.o("titleTipsTv");
                throw null;
            }
        }
        TextView textView3 = this.f446133n;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("titleTipsTv");
            throw null;
        }
        textView3.setTextColor(a3.f181960a.getResources().getColor(R.color.FG_1));
        TextView textView4 = this.f446133n;
        if (textView4 != null) {
            sj.c(textView4);
        } else {
            kotlin.jvm.internal.o.o("titleTipsTv");
            throw null;
        }
    }

    @Override // po2.c
    public View m() {
        View view = this.f446132m;
        return view == null ? this.f329215j : view;
    }

    @Override // po2.c
    public int[] n() {
        return new int[]{0, 0};
    }

    @Override // po2.c
    public View o() {
        View view = this.f446132m;
        return view == null ? this.f329215j : view;
    }
}
