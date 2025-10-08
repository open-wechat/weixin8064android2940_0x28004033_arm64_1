package y92;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g f432975d;

    public b(g gVar) {
        this.f432975d = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveAnchorPayMicLisencePanel$initContentView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g gVar = this.f432975d;
        gVar.getClass();
        kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, null, null, new e(gVar, null), 3, null);
        gVar.a();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveAnchorPayMicLisencePanel$initContentView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
