package zi5;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import ph5.p0;

/* loaded from: classes14.dex */
public final class o extends k0 implements jj5.f {

    /* renamed from: a */
    public final Type f445141a;

    /* renamed from: b */
    public final k0 f445142b;

    /* renamed from: c */
    public final Collection f445143c;

    /* JADX WARN: Multi-variable type inference failed */
    public o(Type reflectType) {
        k0 i0Var;
        k0 i0Var2;
        kotlin.jvm.internal.o.g(reflectType, "reflectType");
        this.f445141a = reflectType;
        if (!(reflectType instanceof GenericArrayType)) {
            if (reflectType instanceof Class) {
                Class cls = (Class) reflectType;
                if (cls.isArray()) {
                    Class<?> componentType = cls.getComponentType();
                    kotlin.jvm.internal.o.f(componentType, "getComponentType(...)");
                    i0Var = componentType.isPrimitive() ? new i0(componentType) : ((componentType instanceof GenericArrayType) || componentType.isArray()) ? new o(componentType) : componentType instanceof WildcardType ? new n0((WildcardType) componentType) : new z(componentType);
                }
            }
            throw new IllegalArgumentException("Not an array type (" + reflectType.getClass() + "): " + reflectType);
        }
        Type genericComponentType = ((GenericArrayType) reflectType).getGenericComponentType();
        kotlin.jvm.internal.o.f(genericComponentType, "getGenericComponentType(...)");
        boolean z16 = genericComponentType instanceof Class;
        if (z16) {
            Class cls2 = (Class) genericComponentType;
            if (cls2.isPrimitive()) {
                i0Var2 = new i0(cls2);
                this.f445142b = i0Var2;
                this.f445143c = p0.f327427d;
            }
        }
        i0Var = ((genericComponentType instanceof GenericArrayType) || (z16 && ((Class) genericComponentType).isArray())) ? new o(genericComponentType) : genericComponentType instanceof WildcardType ? new n0((WildcardType) genericComponentType) : new z(genericComponentType);
        i0Var2 = i0Var;
        this.f445142b = i0Var2;
        this.f445143c = p0.f327427d;
    }

    @Override // jj5.d
    public boolean b() {
        return false;
    }

    @Override // zi5.k0
    public Type c() {
        return this.f445141a;
    }

    @Override // jj5.d
    public Collection getAnnotations() {
        return this.f445143c;
    }
}
