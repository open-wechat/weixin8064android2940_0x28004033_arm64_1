package z62;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c f442056d;

    public a(c cVar) {
        this.f442056d = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/anchormilestoneshare/FinderLiveAnchorMilestoneShareController$onViewMount$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f442056d.N3();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/anchormilestoneshare/FinderLiveAnchorMilestoneShareController$onViewMount$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
