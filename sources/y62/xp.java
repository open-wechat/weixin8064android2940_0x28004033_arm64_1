package y62;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class xp implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final xp f432187d = new xp();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LivePromoteBannerController$initFestivalSnsTips$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LivePromoteBannerController$initFestivalSnsTips$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
