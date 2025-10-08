package zi5;

import java.lang.annotation.Annotation;
import java.util.Collection;

/* loaded from: classes14.dex */
public final class m0 extends b0 implements jj5.x {

    /* renamed from: a */
    public final k0 f445134a;

    /* renamed from: b */
    public final Annotation[] f445135b;

    /* renamed from: c */
    public final String f445136c;

    /* renamed from: d */
    public final boolean f445137d;

    public m0(k0 type, Annotation[] reflectAnnotations, String str, boolean z16) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(reflectAnnotations, "reflectAnnotations");
        this.f445134a = type;
        this.f445135b = reflectAnnotations;
        this.f445136c = str;
        this.f445137d = z16;
    }

    @Override // jj5.d
    public jj5.a a(sj5.c fqName) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        return m.a(this.f445135b, fqName);
    }

    @Override // jj5.d
    public boolean b() {
        return false;
    }

    @Override // jj5.d
    public Collection getAnnotations() {
        return m.b(this.f445135b);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(m0.class.getName());
        sb6.append(": ");
        sb6.append(this.f445137d ? "vararg " : "");
        String str = this.f445136c;
        sb6.append(str != null ? sj5.g.j(str) : null);
        sb6.append(": ");
        sb6.append(this.f445134a);
        return sb6.toString();
    }
}
