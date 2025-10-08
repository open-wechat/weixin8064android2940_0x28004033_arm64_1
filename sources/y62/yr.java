package y62;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class yr implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cs f432277d;

    public yr(cs csVar) {
        this.f432277d = csVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveSharePromptTipsController$showTips$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        cs csVar = this.f432277d;
        kotlinx.coroutines.q2 q2Var = csVar.f430397n;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        csVar.R3();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveSharePromptTipsController$showTips$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
