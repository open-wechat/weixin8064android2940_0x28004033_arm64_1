package yl2;

import android.view.View;
import java.util.ArrayList;
import wq4.um2;

/* loaded from: classes7.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c f437642d;

    /* renamed from: e */
    public final /* synthetic */ l44.a f437643e;

    /* renamed from: f */
    public final /* synthetic */ um2 f437644f;

    public b(c cVar, l44.a aVar, um2 um2Var) {
        this.f437642d = cVar;
        this.f437643e = aVar;
        this.f437644f = um2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/teenmode/FinderAuthorizationFiller$fillCellByWard$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c.l(this.f437642d, this.f437643e, this.f437644f);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/teenmode/FinderAuthorizationFiller$fillCellByWard$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
