package yj1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f437171d;

    /* renamed from: e */
    public final /* synthetic */ View f437172e;

    /* renamed from: f */
    public final /* synthetic */ int f437173f;

    public b(d dVar, View view, int i16) {
        this.f437171d = dVar;
        this.f437172e = view;
        this.f437173f = i16;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/brandservice/conversation/ui/BizFansBlackListAdapter$getView$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        di5.p pVar = this.f437171d.f437185f;
        if (pVar != null) {
            View clickArea = this.f437172e;
            kotlin.jvm.internal.o.f(clickArea, "$clickArea");
            pVar.invoke(clickArea, Integer.valueOf(this.f437173f));
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/brandservice/conversation/ui/BizFansBlackListAdapter$getView$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
