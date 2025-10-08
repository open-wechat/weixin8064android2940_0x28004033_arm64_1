package zi5;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import ph5.p0;

/* loaded from: classes14.dex */
public final class x extends b0 implements jj5.d, jj5.g {

    /* renamed from: a */
    public final Class f445152a;

    public x(Class klass) {
        kotlin.jvm.internal.o.g(klass, "klass");
        this.f445152a = klass;
    }

    @Override // jj5.d
    public jj5.a a(sj5.c fqName) {
        Annotation[] declaredAnnotations;
        kotlin.jvm.internal.o.g(fqName, "fqName");
        Class cls = this.f445152a;
        if (cls == null || (declaredAnnotations = cls.getDeclaredAnnotations()) == null) {
            return null;
        }
        return m.a(declaredAnnotations, fqName);
    }

    @Override // jj5.d
    public boolean b() {
        return false;
    }

    public Collection c() {
        Field[] declaredFields = this.f445152a.getDeclaredFields();
        kotlin.jvm.internal.o.f(declaredFields, "getDeclaredFields(...)");
        return vk5.d0.v(vk5.d0.n(vk5.d0.i(ph5.z.B(declaredFields), r.f445146d), s.f445147d));
    }

    public sj5.c d() {
        sj5.c cVarB = i.a(this.f445152a).b();
        kotlin.jvm.internal.o.f(cVarB, "asSingleFqName(...)");
        return cVarB;
    }

    public Collection e() throws SecurityException {
        Method[] declaredMethods = this.f445152a.getDeclaredMethods();
        kotlin.jvm.internal.o.f(declaredMethods, "getDeclaredMethods(...)");
        return vk5.d0.v(vk5.d0.n(vk5.d0.h(ph5.z.B(declaredMethods), new v(this)), w.f445151d));
    }

    public boolean equals(Object obj) {
        if (obj instanceof x) {
            if (kotlin.jvm.internal.o.b(this.f445152a, ((x) obj).f445152a)) {
                return true;
            }
        }
        return false;
    }

    public sj5.g f() {
        Class cls = this.f445152a;
        if (!cls.isAnonymousClass()) {
            return sj5.g.k(cls.getSimpleName());
        }
        String name = cls.getName();
        return sj5.g.k(wk5.n0.l0(name, ".", name));
    }

    public Collection g() {
        Class clazz = this.f445152a;
        kotlin.jvm.internal.o.g(clazz, "clazz");
        c cVar = d.f445113a;
        if (cVar == null) {
            try {
                cVar = new c(Class.class.getMethod("isSealed", new Class[0]), Class.class.getMethod("getPermittedSubclasses", new Class[0]), Class.class.getMethod("isRecord", new Class[0]), Class.class.getMethod("getRecordComponents", new Class[0]));
            } catch (NoSuchMethodException unused) {
                cVar = new c(null, null, null, null);
            }
            d.f445113a = cVar;
        }
        Method method = cVar.f445111d;
        Object[] objArr = method != null ? (Object[]) method.invoke(clazz, new Object[0]) : null;
        if (objArr == null) {
            objArr = new Object[0];
        }
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList.add(new j0(obj));
        }
        return arrayList;
    }

    @Override // jj5.d
    public Collection getAnnotations() {
        Annotation[] declaredAnnotations;
        Class cls = this.f445152a;
        return (cls == null || (declaredAnnotations = cls.getDeclaredAnnotations()) == null) ? p0.f327427d : m.b(declaredAnnotations);
    }

    @Override // jj5.w
    public List getTypeParameters() {
        TypeVariable[] typeParameters = this.f445152a.getTypeParameters();
        kotlin.jvm.internal.o.f(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable typeVariable : typeParameters) {
            arrayList.add(new l0(typeVariable));
        }
        return arrayList;
    }

    public boolean h() {
        return this.f445152a.isAnnotation();
    }

    public int hashCode() {
        return this.f445152a.hashCode();
    }

    public boolean i() {
        return this.f445152a.isEnum();
    }

    public boolean j() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Class clazz = this.f445152a;
        kotlin.jvm.internal.o.g(clazz, "clazz");
        c cVar = d.f445113a;
        Boolean bool = null;
        if (cVar == null) {
            try {
                cVar = new c(Class.class.getMethod("isSealed", new Class[0]), Class.class.getMethod("getPermittedSubclasses", new Class[0]), Class.class.getMethod("isRecord", new Class[0]), Class.class.getMethod("getRecordComponents", new Class[0]));
            } catch (NoSuchMethodException unused) {
                cVar = new c(null, null, null, null);
            }
            d.f445113a = cVar;
        }
        Method method = cVar.f445110c;
        if (method != null) {
            Object objInvoke = method.invoke(clazz, new Object[0]);
            kotlin.jvm.internal.o.e(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            bool = (Boolean) objInvoke;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public boolean k() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Class clazz = this.f445152a;
        kotlin.jvm.internal.o.g(clazz, "clazz");
        c cVar = d.f445113a;
        Boolean bool = null;
        if (cVar == null) {
            try {
                cVar = new c(Class.class.getMethod("isSealed", new Class[0]), Class.class.getMethod("getPermittedSubclasses", new Class[0]), Class.class.getMethod("isRecord", new Class[0]), Class.class.getMethod("getRecordComponents", new Class[0]));
            } catch (NoSuchMethodException unused) {
                cVar = new c(null, null, null, null);
            }
            d.f445113a = cVar;
        }
        Method method = cVar.f445108a;
        if (method != null) {
            Object objInvoke = method.invoke(clazz, new Object[0]);
            kotlin.jvm.internal.o.e(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            bool = (Boolean) objInvoke;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public String toString() {
        return x.class.getName() + ": " + this.f445152a;
    }
}
