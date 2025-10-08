package y62;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class y9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f432248d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ aa f432249e;

    public y9(View view, aa aaVar) {
        this.f432248d = view;
        this.f432249e = aaVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        aa aaVar = this.f432249e;
        ViewGroup viewGroupN3 = aaVar.N3();
        View view = this.f432248d;
        if (view != null && viewGroupN3 != null) {
            aaVar.getClass();
            Point pointB = com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
            int i16 = pointB.y;
            int i17 = pointB.x;
            md2.k4 k4Var = md2.k4.f304092a;
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            int dimension = i17 - (k4Var.Z1(context) ? ((int) viewGroupN3.getContext().getResources().getDimension(R.dimen.f36518cz)) * 2 : 0);
            View viewFindViewById = viewGroupN3.findViewById(R.id.a4f);
            View viewFindViewById2 = viewGroupN3.findViewById(R.id.f41340fl2);
            viewFindViewById2.setOnClickListener(new u9(aaVar));
            int[] iArrS = ah0.v.s(view);
            int width = iArrS[0] + view.getWidth();
            int i18 = i16 - iArrS[1];
            if (i18 < 0) {
                i18 = 0;
            }
            view.getContext().getResources().getDimension(R.dimen.f36459bj);
            viewGroupN3.setPadding(viewGroupN3.getPaddingLeft(), viewGroupN3.getPaddingTop(), viewGroupN3.getPaddingRight(), i18);
            ViewGroup.LayoutParams layoutParams = viewFindViewById2.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                ViewGroup.LayoutParams layoutParams3 = viewFindViewById2.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                int i19 = marginLayoutParams != null ? marginLayoutParams.leftMargin : 0;
                ViewGroup.LayoutParams layoutParams4 = viewFindViewById2.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
                int i26 = marginLayoutParams2 != null ? marginLayoutParams2.topMargin : 0;
                int i27 = dimension - width;
                if (i27 < 0) {
                    i27 = 0;
                }
                ViewGroup.LayoutParams layoutParams5 = viewFindViewById2.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
                layoutParams2.setMargins(i19, i26, i27, marginLayoutParams3 != null ? marginLayoutParams3.bottomMargin : 0);
            }
            float width2 = (dimension - width) + (((view.getWidth() / 6) / 2) - (viewGroupN3.getContext().getResources().getDimension(R.dimen.f36518cz) / 2));
            ViewGroup.LayoutParams layoutParams6 = viewFindViewById.getLayoutParams();
            LinearLayout.LayoutParams layoutParams7 = layoutParams6 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams6 : null;
            if (layoutParams7 != null) {
                layoutParams7.rightMargin = (int) width2;
                viewFindViewById.setLayoutParams(layoutParams7);
            }
        }
        d72.c0 c0Var = aaVar.f430215m;
        if (c0Var != null) {
            c0Var.c(0);
        }
    }
}
