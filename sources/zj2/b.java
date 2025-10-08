package zj2;

import android.os.Bundle;
import android.view.View;
import bk2.y0;
import bv4.n0;
import d72.c0;
import java.util.ArrayList;
import pp2.qa;
import yc2.f3;
import yc2.h0;
import yc2.x0;
import zd2.v0;

/* loaded from: classes3.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f445222d;

    public b(d dVar) {
        this.f445222d = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        c0 c0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/replay/controller/ReplayBottomAreaController$onViewMount$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d dVar = this.f445222d;
        ((v0) dVar.business(v0.class)).D1 = true;
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR", true);
        dVar.L3(aj0.b.S2, bundle);
        y0 y0Var = (y0) dVar.controller(y0.class);
        if (y0Var != null && (c0Var = y0Var.f16812n) != null) {
            c0Var.c(0);
        }
        qa qaVar = (qa) n0.c(qa.class);
        f3[] f3VarArr = f3.f433863d;
        String string = x0.b(x0.f434680a, null, 1, null).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        ((h0) qaVar).sd("watch_live_speed_click", string);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/replay/controller/ReplayBottomAreaController$onViewMount$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
