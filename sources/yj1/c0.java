package yj1;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.view.TouchableLayout;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class c0 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f437179d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f437180e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f437181f;

    public c0(w wVar, f0 f0Var, View view) {
        this.f437179d = wVar;
        this.f437180e = f0Var;
        this.f437181f = view;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/brandservice/conversation/ui/BizFansConversationAdapter$onCreateViewHolder$1$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        w wVar = this.f437179d;
        xj1.e eVar = (xj1.e) wVar.f20435i;
        y yVar = this.f437180e.f437200h;
        if (yVar != null) {
            View itemView = this.f437181f;
            kotlin.jvm.internal.o.f(itemView, "$itemView");
            int adapterPosition = wVar.getAdapterPosition();
            kotlin.jvm.internal.o.d(eVar);
            v vVar = (v) yVar;
            vVar.f437253d = eVar;
            o55.r rVar = new o55.r(itemView.getContext());
            rVar.L = vVar;
            rVar.g(itemView, adapterPosition, 0L, vVar, vVar, TouchableLayout.f200170d, TouchableLayout.f200171e);
            rVar.m();
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/brandservice/conversation/ui/BizFansConversationAdapter$onCreateViewHolder$1$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
