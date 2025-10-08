package zj2;

import android.view.View;
import bk2.u1;
import bv4.n0;
import java.util.ArrayList;
import pp2.qa;
import wq4.dz3;
import yc2.f3;
import yc2.h0;
import yc2.x0;

/* loaded from: classes3.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f445258d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dz3 f445259e;

    public p(x xVar, dz3 dz3Var) {
        this.f445258d = xVar;
        this.f445259e = dz3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/replay/controller/WonderfulFragmentController$WonderfulFragmentListAdapter$WonderfulFragmentHolder$onBind$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x xVar = this.f445258d;
        xVar.N3();
        u1 u1Var = (u1) xVar.E3(u1.class);
        if (u1Var != null) {
            u1Var.v1(this.f445259e.getInteger(0), false);
        }
        qa qaVar = (qa) n0.c(qa.class);
        f3[] f3VarArr = f3.f433863d;
        String string = x0.b(x0.f434680a, null, 1, null).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        ((h0) qaVar).sd("watch_live_wonderful_list_click", string);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/replay/controller/WonderfulFragmentController$WonderfulFragmentListAdapter$WonderfulFragmentHolder$onBind$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
