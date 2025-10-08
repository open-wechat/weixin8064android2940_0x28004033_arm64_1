package yj3;

import android.view.View;
import bk3.g;
import c75.s0;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c f437388d;

    /* renamed from: e */
    public final /* synthetic */ s0 f437389e;

    /* renamed from: f */
    public final /* synthetic */ g f437390f;

    public b(c cVar, s0 s0Var, g gVar) {
        this.f437388d = cVar;
        this.f437389e = s0Var;
        this.f437390f = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/music/finder/item/MusicPickerFeedItemConvert$setEditLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        pj3.b bVar = this.f437388d.f16829f;
        if (bVar != null) {
            s0 s0Var = this.f437389e;
            View itemView = s0Var.itemView;
            o.f(itemView, "itemView");
            bVar.s(itemView, this.f437390f, s0Var.getAdapterPosition());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/music/finder/item/MusicPickerFeedItemConvert$setEditLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
