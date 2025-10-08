package yi5;

import cj5.v;
import cj5.w;
import kotlin.jvm.internal.o;
import wk5.i0;
import zi5.x;

/* loaded from: classes14.dex */
public final class d implements w {

    /* renamed from: a, reason: collision with root package name */
    public final ClassLoader f437110a;

    public d(ClassLoader classLoader) {
        o.g(classLoader, "classLoader");
        this.f437110a = classLoader;
    }

    public jj5.g a(v request) {
        o.g(request, "request");
        sj5.b bVar = request.f24366a;
        sj5.c cVarH = bVar.h();
        o.f(cVarH, "getPackageFqName(...)");
        String strB = bVar.i().b();
        o.f(strB, "asString(...)");
        String strS = i0.s(strB, '.', '$', false, 4, null);
        if (!cVarH.d()) {
            strS = cVarH.b() + '.' + strS;
        }
        Class clsA = e.a(this.f437110a, strS);
        if (clsA != null) {
            return new x(clsA);
        }
        return null;
    }
}
