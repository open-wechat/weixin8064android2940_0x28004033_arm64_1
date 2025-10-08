package y62;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z f432203d;

    public y(z zVar) {
        this.f432203d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/AnchorSkinSegRejectDialogController$onViewMount$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z zVar = this.f432203d;
        zVar.N3();
        k0 k0Var = (k0) zVar.getStore().controller(k0.class);
        if (k0Var != null) {
            k0Var.P3(zVar.f432295m);
        }
        k0 k0Var2 = (k0) zVar.getStore().controller(k0.class);
        if (k0Var2 != null) {
            k0Var2.O3(7, zVar.f432295m);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/AnchorSkinSegRejectDialogController$onViewMount$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
