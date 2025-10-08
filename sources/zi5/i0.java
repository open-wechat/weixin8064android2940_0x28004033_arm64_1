package zi5;

import java.lang.reflect.Type;
import java.util.Collection;
import ph5.p0;

/* loaded from: classes14.dex */
public final class i0 extends k0 implements jj5.s {

    /* renamed from: a, reason: collision with root package name */
    public final Class f445127a;

    /* renamed from: b, reason: collision with root package name */
    public final Collection f445128b;

    public i0(Class reflectType) {
        kotlin.jvm.internal.o.g(reflectType, "reflectType");
        this.f445127a = reflectType;
        this.f445128b = p0.f327427d;
    }

    @Override // jj5.d
    public boolean b() {
        return false;
    }

    @Override // zi5.k0
    public Type c() {
        return this.f445127a;
    }

    @Override // jj5.d
    public Collection getAnnotations() {
        return this.f445128b;
    }
}
