package zk2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class c6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j6 f445451d;

    public c6(j6 j6Var) {
        this.f445451d = j6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/view/FinderLiveVisitorShoppingEntranceWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f445451d.v();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveVisitorShoppingEntranceWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
