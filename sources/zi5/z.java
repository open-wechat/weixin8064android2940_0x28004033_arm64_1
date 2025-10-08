package zi5;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Collection;
import ph5.p0;

/* loaded from: classes14.dex */
public final class z extends k0 implements jj5.j {

    /* renamed from: a */
    public final Type f445154a;

    /* renamed from: b */
    public final jj5.i f445155b;

    public z(Type reflectType) {
        jj5.i xVar;
        kotlin.jvm.internal.o.g(reflectType, "reflectType");
        this.f445154a = reflectType;
        if (reflectType instanceof Class) {
            xVar = new x((Class) reflectType);
        } else if (reflectType instanceof TypeVariable) {
            xVar = new l0((TypeVariable) reflectType);
        } else {
            if (!(reflectType instanceof ParameterizedType)) {
                throw new IllegalStateException("Not a classifier type (" + reflectType.getClass() + "): " + reflectType);
            }
            Type rawType = ((ParameterizedType) reflectType).getRawType();
            kotlin.jvm.internal.o.e(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            xVar = new x((Class) rawType);
        }
        this.f445155b = xVar;
    }

    @Override // zi5.k0, jj5.d
    public jj5.a a(sj5.c fqName) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        return null;
    }

    @Override // jj5.d
    public boolean b() {
        return false;
    }

    @Override // zi5.k0
    public Type c() {
        return this.f445154a;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List d() {
        /*
            r6 = this;
            java.lang.reflect.Type r0 = r6.f445154a
            java.util.List r0 = zi5.i.c(r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = ph5.d0.q(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L15:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L65
            java.lang.Object r2 = r0.next()
            java.lang.reflect.Type r2 = (java.lang.reflect.Type) r2
            java.lang.String r3 = "type"
            kotlin.jvm.internal.o.g(r2, r3)
            boolean r3 = r2 instanceof java.lang.Class
            if (r3 == 0) goto L39
            r4 = r2
            java.lang.Class r4 = (java.lang.Class) r4
            boolean r5 = r4.isPrimitive()
            if (r5 == 0) goto L39
            zi5.i0 r2 = new zi5.i0
            r2.<init>(r4)
            goto L61
        L39:
            boolean r4 = r2 instanceof java.lang.reflect.GenericArrayType
            if (r4 != 0) goto L5b
            if (r3 == 0) goto L49
            r3 = r2
            java.lang.Class r3 = (java.lang.Class) r3
            boolean r3 = r3.isArray()
            if (r3 == 0) goto L49
            goto L5b
        L49:
            boolean r3 = r2 instanceof java.lang.reflect.WildcardType
            if (r3 == 0) goto L55
            zi5.n0 r3 = new zi5.n0
            java.lang.reflect.WildcardType r2 = (java.lang.reflect.WildcardType) r2
            r3.<init>(r2)
            goto L60
        L55:
            zi5.z r3 = new zi5.z
            r3.<init>(r2)
            goto L60
        L5b:
            zi5.o r3 = new zi5.o
            r3.<init>(r2)
        L60:
            r2 = r3
        L61:
            r1.add(r2)
            goto L15
        L65:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: zi5.z.d():java.util.List");
    }

    public boolean e() {
        Type type = this.f445154a;
        if (!(type instanceof Class)) {
            return false;
        }
        TypeVariable[] typeParameters = ((Class) type).getTypeParameters();
        kotlin.jvm.internal.o.f(typeParameters, "getTypeParameters(...)");
        return (typeParameters.length == 0) ^ true;
    }

    @Override // jj5.d
    public Collection getAnnotations() {
        return p0.f327427d;
    }
}
