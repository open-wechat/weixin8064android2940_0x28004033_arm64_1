package yw0;

import java.util.Iterator;

/* loaded from: classes7.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ q f440066a = new q();

    public final o a(Class clazz) {
        Object next;
        kotlin.jvm.internal.o.g(clazz, "clazz");
        Iterable iterableAll = ((zq.c) zq.g.f(o.class)).all();
        kotlin.jvm.internal.o.f(iterableAll, "all(...)");
        Iterator it = iterableAll.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (clazz.isInstance(((zq.q) next).get())) {
                break;
            }
        }
        zq.q qVar = (zq.q) next;
        o oVar = qVar != null ? (o) qVar.get() : null;
        if (oVar instanceof o) {
            return oVar;
        }
        return null;
    }
}
