package zi5;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import ph5.p0;

/* loaded from: classes14.dex */
public final class n0 extends k0 implements jj5.y {

    /* renamed from: a */
    public final WildcardType f445139a;

    /* renamed from: b */
    public final Collection f445140b;

    public n0(WildcardType reflectType) {
        kotlin.jvm.internal.o.g(reflectType, "reflectType");
        this.f445139a = reflectType;
        this.f445140b = p0.f327427d;
    }

    @Override // jj5.d
    public boolean b() {
        return false;
    }

    @Override // zi5.k0
    public Type c() {
        return this.f445139a;
    }

    public jj5.u d() {
        jj5.u oVar;
        WildcardType wildcardType = this.f445139a;
        Type[] upperBounds = wildcardType.getUpperBounds();
        Type[] lowerBounds = wildcardType.getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            throw new UnsupportedOperationException("Wildcard types with many bounds are not yet supported: " + wildcardType);
        }
        if (lowerBounds.length != 1) {
            if (upperBounds.length == 1) {
                Type type = (Type) ph5.z.g0(upperBounds);
                if (!kotlin.jvm.internal.o.b(type, Object.class)) {
                    kotlin.jvm.internal.o.d(type);
                    boolean z16 = type instanceof Class;
                    if (z16) {
                        Class cls = (Class) type;
                        if (cls.isPrimitive()) {
                            return new i0(cls);
                        }
                    }
                    oVar = ((type instanceof GenericArrayType) || (z16 && ((Class) type).isArray())) ? new o(type) : type instanceof WildcardType ? new n0((WildcardType) type) : new z(type);
                }
            }
            return null;
        }
        Object objG0 = ph5.z.g0(lowerBounds);
        kotlin.jvm.internal.o.f(objG0, "single(...)");
        Type type2 = (Type) objG0;
        boolean z17 = type2 instanceof Class;
        if (z17) {
            Class cls2 = (Class) type2;
            if (cls2.isPrimitive()) {
                return new i0(cls2);
            }
        }
        oVar = ((type2 instanceof GenericArrayType) || (z17 && ((Class) type2).isArray())) ? new o(type2) : type2 instanceof WildcardType ? new n0((WildcardType) type2) : new z(type2);
        return oVar;
    }

    @Override // jj5.d
    public Collection getAnnotations() {
        return this.f445140b;
    }
}
