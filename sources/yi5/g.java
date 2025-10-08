package yi5;

import kotlin.jvm.internal.o;
import lj5.q0;
import wk5.i0;

/* loaded from: classes14.dex */
public final class g implements q0 {

    /* renamed from: c, reason: collision with root package name */
    public static final f f437111c = new f(null);

    /* renamed from: a, reason: collision with root package name */
    public final Class f437112a;

    /* renamed from: b, reason: collision with root package name */
    public final mj5.c f437113b;

    public g(Class cls, mj5.c cVar, kotlin.jvm.internal.i iVar) {
        this.f437112a = cls;
        this.f437113b = cVar;
    }

    public sj5.b a() {
        return zi5.i.a(this.f437112a);
    }

    public String b() {
        return i0.s(this.f437112a.getName(), '.', '/', false, 4, null).concat(".class");
    }

    public boolean equals(Object obj) {
        if (obj instanceof g) {
            if (o.b(this.f437112a, ((g) obj).f437112a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f437112a.hashCode();
    }

    public String toString() {
        return g.class.getName() + ": " + this.f437112a;
    }
}
