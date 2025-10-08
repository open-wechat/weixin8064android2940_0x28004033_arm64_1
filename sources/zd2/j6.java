package zd2;

import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class j6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o6 f443858d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g6 f443859e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6(o6 o6Var, g6 g6Var) {
        super(0);
        this.f443858d = o6Var;
        this.f443859e = g6Var;
    }

    @Override // di5.a
    public Object invoke() {
        g6 g6Var;
        Object next;
        o6 o6Var = this.f443858d;
        Iterator it = o6Var.f443975f.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            g6Var = this.f443859e;
            if (!zHasNext) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((g6) next).f443805a.f443826d, g6Var.f443805a.f443826d)) {
                break;
            }
        }
        if (next == null) {
            LinkedList linkedList = o6Var.f443975f;
            linkedList.add(g6Var);
            if (linkedList.size() > 1) {
                ph5.g0.t(linkedList, new i6());
            }
            com.tencent.mm.sdk.platformtools.m2.j("LiveToastManagerSlice", "offer state: " + g6Var + " toastList: " + linkedList, null);
        }
        return oh5.f0.f319900a;
    }
}
