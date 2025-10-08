package yu1;

import ah0.v;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.h0;
import oh5.f0;

/* loaded from: classes10.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k f439734d;

    /* renamed from: e */
    public final /* synthetic */ List f439735e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k kVar, List list) {
        super(0);
        this.f439734d = kVar;
        this.f439735e = list;
    }

    @Override // di5.a
    public Object invoke() {
        h0 h0Var = new h0();
        k kVar = this.f439734d;
        LinkedList linkedList = kVar.f439745d;
        List newList = this.f439735e;
        synchronized (linkedList) {
            LinkedList oldList = kVar.f439745d;
            kotlin.jvm.internal.o.g(oldList, "oldList");
            kotlin.jvm.internal.o.g(newList, "newList");
            h0Var.f292782d = androidx.recyclerview.widget.h0.a(new ou4.c(oldList, newList), false);
            kVar.f439745d.clear();
            kVar.f439745d.addAll(newList);
        }
        v.V(new f(this.f439734d, this.f439735e, h0Var));
        return f0.f319900a;
    }
}
