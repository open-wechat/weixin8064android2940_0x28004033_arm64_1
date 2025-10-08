package yi5;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.o;
import lj5.m0;
import lj5.n0;
import lj5.o0;
import ph5.z;
import qi5.r;
import qi5.w;

/* loaded from: classes14.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f437109a = new c();

    public final yj5.f a(Class cls) {
        int i16 = 0;
        while (cls.isArray()) {
            i16++;
            cls = cls.getComponentType();
            o.f(cls, "getComponentType(...)");
        }
        if (cls.isPrimitive()) {
            if (o.b(cls, Void.TYPE)) {
                return new yj5.f(sj5.b.l(w.f337534e.h()), i16);
            }
            r rVarI = bk5.e.b(cls.getName()).i();
            o.f(rVarI, "getPrimitiveType(...)");
            return i16 > 0 ? new yj5.f(sj5.b.l((sj5.c) rVarI.f337518g.getValue()), i16 - 1) : new yj5.f(sj5.b.l((sj5.c) rVarI.f337517f.getValue()), i16);
        }
        sj5.b bVarA = zi5.i.a(cls);
        si5.d dVar = si5.d.f356677a;
        sj5.c cVarB = bVarA.b();
        o.f(cVarB, "asSingleFqName(...)");
        sj5.b bVarF = dVar.f(cVarB);
        if (bVarF != null) {
            bVarA = bVarF;
        }
        return new yj5.f(bVarA, i16);
    }

    public final void b(Class klass, o0 visitor) {
        o.g(klass, "klass");
        o.g(visitor, "visitor");
        Annotation[] declaredAnnotations = klass.getDeclaredAnnotations();
        o.f(declaredAnnotations, "getDeclaredAnnotations(...)");
        for (Annotation annotation : declaredAnnotations) {
            o.d(annotation);
            Class clsB = ci5.a.b(ci5.a.a(annotation));
            m0 m0VarB = visitor.b(zi5.i.a(clsB), new b(annotation));
            if (m0VarB != null) {
                f437109a.c(m0VarB, annotation, clsB);
            }
        }
        visitor.a();
    }

    public final void c(m0 m0Var, Annotation annotation, Class cls) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method[] declaredMethods = cls.getDeclaredMethods();
        o.f(declaredMethods, "getDeclaredMethods(...)");
        for (Method method : declaredMethods) {
            try {
                Object objInvoke = method.invoke(annotation, new Object[0]);
                o.d(objInvoke);
                sj5.g gVarK = sj5.g.k(method.getName());
                Class<?> enclosingClass = objInvoke.getClass();
                if (o.b(enclosingClass, Class.class)) {
                    m0Var.f(gVarK, a((Class) objInvoke));
                } else if (i.f437116a.contains(enclosingClass)) {
                    m0Var.b(gVarK, objInvoke);
                } else if (zi5.i.e(enclosingClass)) {
                    if (!enclosingClass.isEnum()) {
                        enclosingClass = enclosingClass.getEnclosingClass();
                    }
                    o.d(enclosingClass);
                    m0Var.c(gVarK, zi5.i.a(enclosingClass), sj5.g.k(((Enum) objInvoke).name()));
                } else if (Annotation.class.isAssignableFrom(enclosingClass)) {
                    Class<?>[] interfaces = enclosingClass.getInterfaces();
                    o.f(interfaces, "getInterfaces(...)");
                    Class cls2 = (Class) z.g0(interfaces);
                    o.d(cls2);
                    m0 m0VarE = m0Var.e(gVarK, zi5.i.a(cls2));
                    if (m0VarE != null) {
                        c(m0VarE, (Annotation) objInvoke, cls2);
                    }
                } else {
                    if (!enclosingClass.isArray()) {
                        throw new UnsupportedOperationException("Unsupported annotation argument value (" + enclosingClass + "): " + objInvoke);
                    }
                    n0 n0VarD = m0Var.d(gVarK);
                    if (n0VarD != null) {
                        Class<?> componentType = enclosingClass.getComponentType();
                        if (componentType.isEnum()) {
                            sj5.b bVarA = zi5.i.a(componentType);
                            for (Object obj : (Object[]) objInvoke) {
                                o.e(obj, "null cannot be cast to non-null type kotlin.Enum<*>");
                                n0VarD.b(bVarA, sj5.g.k(((Enum) obj).name()));
                            }
                        } else if (o.b(componentType, Class.class)) {
                            for (Object obj2 : (Object[]) objInvoke) {
                                o.e(obj2, "null cannot be cast to non-null type java.lang.Class<*>");
                                n0VarD.e(a((Class) obj2));
                            }
                        } else if (Annotation.class.isAssignableFrom(componentType)) {
                            for (Object obj3 : (Object[]) objInvoke) {
                                m0 m0VarD = n0VarD.d(zi5.i.a(componentType));
                                if (m0VarD != null) {
                                    o.e(obj3, "null cannot be cast to non-null type kotlin.Annotation");
                                    c(m0VarD, (Annotation) obj3, componentType);
                                }
                            }
                        } else {
                            for (Object obj4 : (Object[]) objInvoke) {
                                n0VarD.c(obj4);
                            }
                        }
                        n0VarD.a();
                    }
                }
            } catch (IllegalAccessException unused) {
            }
        }
        m0Var.a();
    }
}
