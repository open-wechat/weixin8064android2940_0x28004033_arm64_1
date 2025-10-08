package yj1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ht4.u0 f437167d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f437168e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(ht4.u0 u0Var, f0 f0Var) {
        super(0);
        this.f437167d = u0Var;
        this.f437168e = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("[onConversationStorageChange] eventData.eventId = ");
        ht4.u0 u0Var = this.f437167d;
        sb6.append(u0Var.f264843b);
        sb6.append(',');
        m2.j("BizFans.BizFansConversationAdapter", sb6.toString(), null);
        int i16 = u0Var.f264843b;
        f0 f0Var = this.f437168e;
        if (i16 == 1 || i16 == 2) {
            Object obj = u0Var.f264845d;
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.brandservice.conversation.storage.BizFansConversation");
            f0.y(f0Var, (xj1.e) obj);
        } else if (i16 == 5) {
            Object obj2 = u0Var.f264845d;
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.plugin.brandservice.conversation.storage.BizFansConversation");
            xj1.e eVar = (xj1.e) obj2;
            HashMap map = f0Var.f437199g;
            xj1.e eVar2 = (xj1.e) map.get(eVar.field_sessionId);
            ArrayList arrayList = f0Var.f437198f;
            int iA0 = ph5.n0.a0(arrayList, eVar2);
            eVar.D0();
            if (iA0 >= 0 && iA0 < arrayList.size()) {
                arrayList.set(iA0, eVar);
                String field_sessionId = eVar.field_sessionId;
                kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
                map.put(field_sessionId, eVar);
                if (iA0 >= 0 && iA0 < arrayList.size()) {
                    f0Var.notifyItemChanged(iA0);
                }
            }
        } else if (i16 == 6) {
            Object obj3 = u0Var.f264845d;
            kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type com.tencent.mm.plugin.brandservice.conversation.storage.BizFansConversation");
            xj1.e eVar3 = (xj1.e) obj3;
            HashMap map2 = f0Var.f437199g;
            xj1.e eVar4 = (xj1.e) map2.get(eVar3.field_sessionId);
            ArrayList arrayList2 = f0Var.f437198f;
            int iA02 = ph5.n0.a0(arrayList2, eVar4);
            if (iA02 >= 0 && iA02 < arrayList2.size()) {
                arrayList2.remove(iA02);
                map2.remove(eVar3.field_sessionId);
                f0Var.notifyItemRemoved(iA02);
            }
        } else if (i16 == 7) {
            Object obj4 = u0Var.f264845d;
            kotlin.jvm.internal.o.e(obj4, "null cannot be cast to non-null type com.tencent.mm.plugin.brandservice.conversation.storage.BizFansConversation");
            f0.y(f0Var, (xj1.e) obj4);
        } else if (i16 == 8) {
            Iterator it = f0Var.f437198f.iterator();
            while (it.hasNext()) {
                xj1.e eVar5 = (xj1.e) it.next();
                eVar5.D0();
                eVar5.field_unReadCount = 0;
                eVar5.field_readStatus = 1;
                HashMap map3 = f0Var.f437199g;
                String field_sessionId2 = eVar5.field_sessionId;
                kotlin.jvm.internal.o.f(field_sessionId2, "field_sessionId");
                map3.put(field_sessionId2, eVar5);
            }
            f0Var.notifyDataSetChanged();
        }
        return oh5.f0.f319900a;
    }
}
