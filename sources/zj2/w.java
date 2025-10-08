package zj2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f445272d;

    public w(x xVar) {
        this.f445272d = xVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/replay/controller/WonderfulFragmentController$onViewMount$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f445272d.N3();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/replay/controller/WonderfulFragmentController$onViewMount$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
