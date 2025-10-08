package zk2;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class x3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a4 f445855d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(a4 a4Var) {
        super(0);
        this.f445855d = a4Var;
    }

    @Override // di5.a
    public Object invoke() {
        a4 a4Var = this.f445855d;
        vk2.r rVar = a4Var.f445398q;
        ArrayList arrayList = rVar.f383880i;
        try {
            Iterator it = arrayList.iterator();
            kotlin.jvm.internal.o.f(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                kotlin.jvm.internal.o.f(next, "next(...)");
                vk2.e eVar = (vk2.e) next;
                if (eVar.f383745b) {
                    it.remove();
                    rVar.f383881m.add(rVar.I(eVar.f383744a));
                }
            }
            rVar.G(arrayList, "after deleteProducts");
        } catch (Exception e16) {
            j42.c.a(e16, "FinderLiveShoppingEditAdapter,deleteProducts:");
        }
        a4Var.f445398q.notifyDataSetChanged();
        a4Var.a(false);
        a4Var.b();
        return oh5.f0.f319900a;
    }
}
