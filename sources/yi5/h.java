package yi5;

import kotlin.jvm.internal.o;
import lj5.j0;
import lj5.k0;
import wk5.i0;

/* loaded from: classes14.dex */
public final class h implements k0 {

    /* renamed from: a, reason: collision with root package name */
    public final ClassLoader f437114a;

    /* renamed from: b, reason: collision with root package name */
    public final hk5.f f437115b;

    public h(ClassLoader classLoader) {
        o.g(classLoader, "classLoader");
        this.f437114a = classLoader;
        this.f437115b = new hk5.f();
    }

    public j0 a(sj5.b classId, rj5.g jvmMetadataVersion) {
        g gVarA;
        o.g(classId, "classId");
        o.g(jvmMetadataVersion, "jvmMetadataVersion");
        String strS = i0.s(classId.i().b(), '.', '$', false, 4, null);
        if (!classId.h().d()) {
            strS = classId.h() + '.' + strS;
        }
        Class clsA = e.a(this.f437114a, strS);
        if (clsA == null || (gVarA = g.f437111c.a(clsA)) == null) {
            return null;
        }
        return new lj5.i0(gVarA, null, 2, null);
    }
}
