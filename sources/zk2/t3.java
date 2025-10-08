package zk2;

import android.view.View;
import java.util.ArrayList;
import wq4.jy4;

/* loaded from: classes2.dex */
public final class t3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f445798d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jy4 f445799e;

    public t3(di5.l lVar, jy4 jy4Var) {
        this.f445798d = lVar;
        this.f445799e = jy4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingCouponCardView$onBind$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f445798d.invoke(this.f445799e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingCouponCardView$onBind$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
