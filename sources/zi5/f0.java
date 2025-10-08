package zi5;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.util.Collection;
import ph5.p0;
import ti5.s2;
import ti5.v2;
import ti5.y2;

/* loaded from: classes14.dex */
public abstract class f0 extends b0 implements jj5.d, jj5.p {
    @Override // jj5.d
    public jj5.a a(sj5.c fqName) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        Member memberC = c();
        kotlin.jvm.internal.o.e(memberC, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        Annotation[] declaredAnnotations = ((AnnotatedElement) memberC).getDeclaredAnnotations();
        if (declaredAnnotations != null) {
            return m.a(declaredAnnotations, fqName);
        }
        return null;
    }

    @Override // jj5.d
    public boolean b() {
        return false;
    }

    public abstract Member c();

    public sj5.g d() {
        String name = c().getName();
        sj5.g gVarK = name != null ? sj5.g.k(name) : null;
        return gVarK == null ? sj5.i.f356881a : gVarK;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List e(java.lang.reflect.Type[] r13, java.lang.annotation.Annotation[][] r14, boolean r15) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zi5.f0.e(java.lang.reflect.Type[], java.lang.annotation.Annotation[][], boolean):java.util.List");
    }

    public boolean equals(Object obj) {
        return (obj instanceof f0) && kotlin.jvm.internal.o.b(c(), ((f0) obj).c());
    }

    public y2 f() {
        int modifiers = c().getModifiers();
        return Modifier.isPublic(modifiers) ? v2.f364924c : Modifier.isPrivate(modifiers) ? s2.f364907c : Modifier.isProtected(modifiers) ? Modifier.isStatic(modifiers) ? xi5.c.f424048c : xi5.b.f424047c : xi5.a.f424046c;
    }

    @Override // jj5.d
    public Collection getAnnotations() {
        Member memberC = c();
        kotlin.jvm.internal.o.e(memberC, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        Annotation[] declaredAnnotations = ((AnnotatedElement) memberC).getDeclaredAnnotations();
        return declaredAnnotations != null ? m.b(declaredAnnotations) : p0.f327427d;
    }

    public int hashCode() {
        return c().hashCode();
    }

    public String toString() {
        return getClass().getName() + ": " + c();
    }
}
