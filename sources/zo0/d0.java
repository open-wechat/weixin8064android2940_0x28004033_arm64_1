package zo0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i0 f446463d;

    public d0(i0 i0Var) {
        this.f446463d = i0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/base/textedit/TextEditTabPanelUIC$onFirstAttached$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i0 i0Var = this.f446463d;
        i0Var.getClass();
        com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k.O3(i0Var, false, 1, null);
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/base/textedit/TextEditTabPanelUIC$onFirstAttached$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
