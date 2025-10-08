package zi5;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes14.dex */
public final class j extends b0 implements jj5.a {

    /* renamed from: a */
    public final Annotation f445129a;

    public j(Annotation annotation) {
        kotlin.jvm.internal.o.g(annotation, "annotation");
        this.f445129a = annotation;
    }

    public Collection c() throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Annotation annotation = this.f445129a;
        Method[] declaredMethods = ci5.a.b(ci5.a.a(annotation)).getDeclaredMethods();
        kotlin.jvm.internal.o.f(declaredMethods, "getDeclaredMethods(...)");
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            Object objInvoke = method.invoke(annotation, new Object[0]);
            kotlin.jvm.internal.o.f(objInvoke, "invoke(...)");
            sj5.g gVarK = sj5.g.k(method.getName());
            arrayList.add(i.e(objInvoke.getClass()) ? new c0(gVarK, (Enum) objInvoke) : objInvoke instanceof Annotation ? new l(gVarK, (Annotation) objInvoke) : objInvoke instanceof Object[] ? new n(gVarK, (Object[]) objInvoke) : objInvoke instanceof Class ? new y(gVarK, (Class) objInvoke) : new e0(gVarK, objInvoke));
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        if (obj instanceof j) {
            if (this.f445129a == ((j) obj).f445129a) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return System.identityHashCode(this.f445129a);
    }

    public String toString() {
        return j.class.getName() + ": " + this.f445129a;
    }
}
