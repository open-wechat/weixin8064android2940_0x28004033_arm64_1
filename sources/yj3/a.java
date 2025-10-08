package yj3;

import android.view.View;
import bk3.g;
import c75.s0;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c f437385d;

    /* renamed from: e */
    public final /* synthetic */ s0 f437386e;

    /* renamed from: f */
    public final /* synthetic */ g f437387f;

    public a(c cVar, s0 s0Var, g gVar) {
        this.f437385d = cVar;
        this.f437386e = s0Var;
        this.f437387f = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/music/finder/item/MusicPickerFeedItemConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        pj3.b bVar = this.f437385d.f16829f;
        pj3.c cVar = bVar instanceof pj3.c ? (pj3.c) bVar : null;
        if (cVar != null) {
            s0 s0Var = this.f437386e;
            View itemView = s0Var.itemView;
            o.f(itemView, "itemView");
            cVar.o(itemView, this.f437387f, s0Var.getAdapterPosition());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/music/finder/item/MusicPickerFeedItemConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
