package zi5;

import java.lang.reflect.Type;
import java.util.Iterator;

/* loaded from: classes14.dex */
public abstract class k0 implements jj5.u {
    @Override // jj5.d
    public jj5.a a(sj5.c fqName) {
        Object next;
        kotlin.jvm.internal.o.g(fqName, "fqName");
        Iterator it = getAnnotations().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(i.a(ci5.a.b(ci5.a.a(((j) ((jj5.a) next)).f445129a))).b(), fqName)) {
                break;
            }
        }
        return (jj5.a) next;
    }

    public abstract Type c();

    public boolean equals(Object obj) {
        return (obj instanceof k0) && kotlin.jvm.internal.o.b(c(), ((k0) obj).c());
    }

    public int hashCode() {
        return c().hashCode();
    }

    public String toString() {
        return getClass().getName() + ": " + c();
    }
}
