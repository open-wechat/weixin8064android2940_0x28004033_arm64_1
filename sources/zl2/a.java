package zl2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b f446045d;

    public a(b bVar) {
        this.f446045d = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/uic/FinderAllPostFeedHalfActionBarUIC$customActionBar$1$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b bVar = this.f446045d;
        bVar.getClass();
        rj2.e eVar = new rj2.e(1, 64, 27);
        bv4.m mVarC = bv4.n0.c(w00.e.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        w00.e.Hc((w00.e) mVarC, bVar.getContext(), eVar, null, 4, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/uic/FinderAllPostFeedHalfActionBarUIC$customActionBar$1$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
