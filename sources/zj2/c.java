package zj2;

import android.view.View;
import bv4.n0;
import java.util.ArrayList;
import org.json.JSONException;
import pp2.qa;
import yc2.f3;
import yc2.h0;
import yc2.x0;

/* loaded from: classes3.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f445223d;

    public c(d dVar) {
        this.f445223d = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/replay/controller/ReplayBottomAreaController$onViewMount$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qa qaVar = (qa) n0.c(qa.class);
        f3[] f3VarArr = f3.f433863d;
        String string = x0.b(x0.f434680a, null, 1, null).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        ((h0) qaVar).sd("watch_live_wonderful_button_click", string);
        x xVar = (x) this.f445223d.controller(x.class);
        if (xVar != null) {
            xVar.O3();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/replay/controller/ReplayBottomAreaController$onViewMount$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
