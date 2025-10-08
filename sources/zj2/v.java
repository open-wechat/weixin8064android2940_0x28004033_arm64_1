package zj2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class v implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ x f445271d;

    public v(x xVar) {
        this.f445271d = xVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/replay/controller/WonderfulFragmentController$onViewMount$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f445271d.N3();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/replay/controller/WonderfulFragmentController$onViewMount$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
