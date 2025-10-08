package y62;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class xr implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cs f432190d;

    public xr(cs csVar) {
        this.f432190d = csVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveSharePromptTipsController$showTips$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        cs csVar = this.f432190d;
        xu xuVar = (xu) csVar.controller(xu.class);
        if (xuVar != null) {
            xuVar.Q3();
        }
        kotlinx.coroutines.q2 q2Var = csVar.f430397n;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        csVar.R3();
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).ef(2, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveSharePromptTipsController$showTips$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
