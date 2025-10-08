package yu1;

import ah0.v;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.h0;
import oh5.f0;

/* loaded from: classes10.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f439740d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f439741e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, List list) {
        super(0);
        this.f439740d = kVar;
        this.f439741e = list;
    }

    @Override // di5.a
    public Object invoke() {
        h0 h0Var = new h0();
        k kVar = this.f439740d;
        LinkedList linkedList = kVar.f439744c;
        List newList = this.f439741e;
        synchronized (linkedList) {
            LinkedList oldList = kVar.f439744c;
            kotlin.jvm.internal.o.g(oldList, "oldList");
            kotlin.jvm.internal.o.g(newList, "newList");
            h0Var.f292782d = androidx.recyclerview.widget.h0.a(new ou4.c(oldList, newList), false);
            kVar.f439744c.clear();
            kVar.f439744c.addAll(newList);
        }
        v.V(new i(this.f439740d, this.f439741e, h0Var));
        return f0.f319900a;
    }
}
