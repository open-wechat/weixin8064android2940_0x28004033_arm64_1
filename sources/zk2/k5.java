package zk2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class k5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s5 f445617d;

    /* renamed from: e */
    public final /* synthetic */ qd2.m0 f445618e;

    public k5(s5 s5Var, qd2.m0 m0Var) {
        this.f445617d = s5Var;
        this.f445618e = m0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingQuestionChooseProductPanel$ChooseProductAdapter$ChooseProductItemViewHolder$onBind$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s5 s5Var = this.f445617d;
        di5.l lVar = s5Var.f445789q;
        if (lVar != null) {
            lVar.invoke(this.f445618e);
        }
        s5Var.a();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingQuestionChooseProductPanel$ChooseProductAdapter$ChooseProductItemViewHolder$onBind$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
