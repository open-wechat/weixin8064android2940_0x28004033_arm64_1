package yl2;

import android.view.View;
import java.util.ArrayList;
import wq4.um2;

/* loaded from: classes7.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c f437639d;

    /* renamed from: e */
    public final /* synthetic */ l44.a f437640e;

    /* renamed from: f */
    public final /* synthetic */ um2 f437641f;

    public a(c cVar, l44.a aVar, um2 um2Var) {
        this.f437639d = cVar;
        this.f437640e = aVar;
        this.f437641f = um2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/teenmode/FinderAuthorizationFiller$fillCellByGuard$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c.l(this.f437639d, this.f437640e, this.f437641f);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/teenmode/FinderAuthorizationFiller$fillCellByGuard$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
