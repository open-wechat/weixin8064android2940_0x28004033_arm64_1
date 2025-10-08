package yj1;

import android.content.Context;
import android.view.View;
import av.a2;
import av.v1;
import java.util.ArrayList;
import yt.h3;

/* loaded from: classes9.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f437186d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f437187e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f437188f;

    public d0(w wVar, f0 f0Var, View view) {
        this.f437186d = wVar;
        this.f437187e = f0Var;
        this.f437188f = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/brandservice/conversation/ui/BizFansConversationAdapter$onCreateViewHolder$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w wVar = this.f437186d;
        xj1.e eVar = (xj1.e) wVar.f20435i;
        x xVar = this.f437187e.f437201i;
        if (xVar != null) {
            View itemView = this.f437188f;
            kotlin.jvm.internal.o.f(itemView, "$itemView");
            wVar.getAdapterPosition();
            kotlin.jvm.internal.o.d(eVar);
            t tVar = (t) xVar;
            if (kotlin.jvm.internal.o.b(eVar.field_sessionId, "bizfansnofiticationholder@bizfansmsg")) {
                rj1.z0.fa().G0("bizfansnofiticationholder@bizfansmsg");
                h3 h3Var = (h3) bv4.n0.c(h3.class);
                Context context = itemView.getContext();
                ((a2) h3Var).getClass();
                kotlin.jvm.internal.o.g(context, "context");
                kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new v1(context, null), 3, null);
            } else {
                wm.u uVar = tVar.f437249a.f61666u;
                if (uVar == null) {
                    kotlin.jvm.internal.o.o("readyChattingUIC");
                    throw null;
                }
                wm.t tVar2 = uVar.f393494d;
                if (tVar2 != null) {
                    ((gx4.l) tVar2).l(eVar.field_sessionId, eVar.field_selfBiz, null, new s(eVar, itemView, tVar));
                }
                di5.l lVar = tVar.f437250b;
                if (lVar != null) {
                    lVar.invoke(eVar);
                }
            }
            String field_talker = eVar.field_talker;
            kotlin.jvm.internal.o.f(field_talker, "field_talker");
            String strW = wk5.n0.W(field_talker, "@bizfansmsg");
            com.tencent.wechat.iam.biz.o oVar = com.tencent.wechat.iam.biz.o.f203015b;
            String strC = com.tencent.wechat.iam.biz.u.f203017b.c();
            kotlin.jvm.internal.o.f(strC, "getPersonalCenterBizSync(...)");
            oVar.f(strC, 2, com.tencent.mm.storage.i1.f183472b, strW, zj1.h.f445215a);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/brandservice/conversation/ui/BizFansConversationAdapter$onCreateViewHolder$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
