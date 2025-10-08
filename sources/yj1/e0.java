package yj1;

import java.util.HashMap;
import java.util.List;

/* loaded from: classes9.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f437192d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f437193e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f437194f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(f0 f0Var, List list, boolean z16) {
        super(0);
        this.f437192d = f0Var;
        this.f437193e = list;
        this.f437194f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var = this.f437192d;
        int itemCount = f0Var.getItemCount();
        for (xj1.e eVar : this.f437193e) {
            HashMap map = f0Var.f437199g;
            if (!map.containsKey(eVar.field_sessionId)) {
                String field_sessionId = eVar.field_sessionId;
                kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
                map.put(field_sessionId, eVar);
                f0Var.f437198f.add(eVar);
            }
        }
        if (this.f437194f) {
            f0Var.notifyDataSetChanged();
        } else {
            f0Var.notifyItemRangeInserted(itemCount, f0Var.getItemCount());
        }
        return oh5.f0.f319900a;
    }
}
