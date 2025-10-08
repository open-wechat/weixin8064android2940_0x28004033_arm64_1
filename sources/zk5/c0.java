package zk5;

/* loaded from: classes12.dex */
public final class c0 {

    /* renamed from: b, reason: collision with root package name */
    public static final b0 f445938b = new b0();

    /* renamed from: a, reason: collision with root package name */
    public final Object f445939a;

    public static final Throwable a(Object obj) {
        a0 a0Var = obj instanceof a0 ? (a0) obj : null;
        if (a0Var != null) {
            return a0Var.f445933a;
        }
        return null;
    }

    public static final Object b(Object obj) {
        if (obj instanceof b0) {
            return null;
        }
        return obj;
    }

    public boolean equals(Object obj) {
        if (obj instanceof c0) {
            return kotlin.jvm.internal.o.b(this.f445939a, ((c0) obj).f445939a);
        }
        return false;
    }

    public int hashCode() {
        Object obj = this.f445939a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        Object obj = this.f445939a;
        if (obj instanceof a0) {
            return ((a0) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
