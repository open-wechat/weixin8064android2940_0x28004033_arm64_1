package zi5;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;

/* loaded from: classes14.dex */
public final class j0 extends f0 implements jj5.t {

    /* renamed from: a, reason: collision with root package name */
    public final Object f445130a;

    public j0(Object recordComponent) {
        kotlin.jvm.internal.o.g(recordComponent, "recordComponent");
        this.f445130a = recordComponent;
    }

    @Override // zi5.f0
    public Member c() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object recordComponent = this.f445130a;
        kotlin.jvm.internal.o.g(recordComponent, "recordComponent");
        a aVar = b.f445107a;
        Method method = null;
        if (aVar == null) {
            Class<?> cls = recordComponent.getClass();
            try {
                aVar = new a(cls.getMethod("getType", new Class[0]), cls.getMethod("getAccessor", new Class[0]));
            } catch (NoSuchMethodException unused) {
                aVar = new a(null, null);
            }
            b.f445107a = aVar;
        }
        Method method2 = aVar.f445105b;
        if (method2 != null) {
            Object objInvoke = method2.invoke(recordComponent, new Object[0]);
            kotlin.jvm.internal.o.e(objInvoke, "null cannot be cast to non-null type java.lang.reflect.Method");
            method = (Method) objInvoke;
        }
        if (method != null) {
            return method;
        }
        throw new NoSuchMethodError("Can't find `getAccessor` method");
    }

    public jj5.u g() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object recordComponent = this.f445130a;
        kotlin.jvm.internal.o.g(recordComponent, "recordComponent");
        a aVar = b.f445107a;
        Class cls = null;
        if (aVar == null) {
            Class<?> cls2 = recordComponent.getClass();
            try {
                aVar = new a(cls2.getMethod("getType", new Class[0]), cls2.getMethod("getAccessor", new Class[0]));
            } catch (NoSuchMethodException unused) {
                aVar = new a(null, null);
            }
            b.f445107a = aVar;
        }
        Method method = aVar.f445104a;
        if (method != null) {
            Object objInvoke = method.invoke(recordComponent, new Object[0]);
            kotlin.jvm.internal.o.e(objInvoke, "null cannot be cast to non-null type java.lang.Class<*>");
            cls = (Class) objInvoke;
        }
        if (cls != null) {
            return new z(cls);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }
}
