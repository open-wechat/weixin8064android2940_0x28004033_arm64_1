package zi5;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.TypeVariable;
import java.util.Collection;
import ph5.p0;

/* loaded from: classes14.dex */
public final class l0 extends b0 implements jj5.d, jj5.v {

    /* renamed from: a */
    public final TypeVariable f445133a;

    public l0(TypeVariable typeVariable) {
        kotlin.jvm.internal.o.g(typeVariable, "typeVariable");
        this.f445133a = typeVariable;
    }

    @Override // jj5.d
    public jj5.a a(sj5.c fqName) {
        Annotation[] declaredAnnotations;
        kotlin.jvm.internal.o.g(fqName, "fqName");
        TypeVariable typeVariable = this.f445133a;
        AnnotatedElement annotatedElement = typeVariable instanceof AnnotatedElement ? (AnnotatedElement) typeVariable : null;
        if (annotatedElement == null || (declaredAnnotations = annotatedElement.getDeclaredAnnotations()) == null) {
            return null;
        }
        return m.a(declaredAnnotations, fqName);
    }

    @Override // jj5.d
    public boolean b() {
        return false;
    }

    public boolean equals(Object obj) {
        if (obj instanceof l0) {
            if (kotlin.jvm.internal.o.b(this.f445133a, ((l0) obj).f445133a)) {
                return true;
            }
        }
        return false;
    }

    @Override // jj5.d
    public Collection getAnnotations() {
        Annotation[] declaredAnnotations;
        TypeVariable typeVariable = this.f445133a;
        AnnotatedElement annotatedElement = typeVariable instanceof AnnotatedElement ? (AnnotatedElement) typeVariable : null;
        return (annotatedElement == null || (declaredAnnotations = annotatedElement.getDeclaredAnnotations()) == null) ? p0.f327427d : m.b(declaredAnnotations);
    }

    public int hashCode() {
        return this.f445133a.hashCode();
    }

    public String toString() {
        return l0.class.getName() + ": " + this.f445133a;
    }
}
