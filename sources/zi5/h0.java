package zi5;

import java.util.Collection;
import ph5.p0;

/* loaded from: classes14.dex */
public final class h0 extends b0 implements jj5.r {

    /* renamed from: a, reason: collision with root package name */
    public final sj5.c f445123a;

    public h0(sj5.c fqName) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        this.f445123a = fqName;
    }

    @Override // jj5.d
    public jj5.a a(sj5.c fqName) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        return null;
    }

    @Override // jj5.d
    public boolean b() {
        return false;
    }

    public boolean equals(Object obj) {
        if (obj instanceof h0) {
            if (kotlin.jvm.internal.o.b(this.f445123a, ((h0) obj).f445123a)) {
                return true;
            }
        }
        return false;
    }

    @Override // jj5.d
    public /* bridge */ /* synthetic */ Collection getAnnotations() {
        return p0.f327427d;
    }

    public int hashCode() {
        return this.f445123a.hashCode();
    }

    public String toString() {
        return h0.class.getName() + ": " + this.f445123a;
    }
}
