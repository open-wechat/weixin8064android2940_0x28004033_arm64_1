package y62;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* loaded from: classes9.dex */
public final class zp implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ er f432366d;

    public zp(er erVar) {
        this.f432366d = erVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LivePromoteBannerController$initFestivalSnsTips$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.q1 q1Var = yc2.q1.B1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        pp2.qa.j5(qaVar, q1Var, linkedHashMap, strC, null, null, null, false, 120, null);
        er erVar = this.f432366d;
        ConstraintLayout constraintLayout = erVar.E;
        boolean z16 = false;
        if (constraintLayout != null && constraintLayout.getVisibility() == 0) {
            z16 = true;
        }
        if (z16) {
            erVar.b4(new yp(erVar));
        } else {
            er.Q3(erVar, 1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LivePromoteBannerController$initFestivalSnsTips$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
