package zo0;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class z implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i0 f446500d;

    public z(i0 i0Var) {
        this.f446500d = i0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        t tVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/base/textedit/TextEditTabPanelUIC$onFirstAttached$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i0 i0Var = this.f446500d;
        t tVar2 = (t) i0Var.f65158w;
        e selectedTabPage = tVar2 != null ? tVar2.getSelectedTabPage() : null;
        e eVar = e.f446465e;
        if (selectedTabPage != eVar && (tVar = (t) i0Var.f65158w) != null) {
            tVar.R(eVar);
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/base/textedit/TextEditTabPanelUIC$onFirstAttached$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
