package yj5;

/* loaded from: classes5.dex */
public final class v extends w {

    /* renamed from: a, reason: collision with root package name */
    public final f f437472a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(f value) {
        super(null);
        kotlin.jvm.internal.o.g(value, "value");
        this.f437472a = value;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v) && kotlin.jvm.internal.o.b(this.f437472a, ((v) obj).f437472a);
    }

    public int hashCode() {
        return this.f437472a.hashCode();
    }

    public String toString() {
        return "NormalClass(value=" + this.f437472a + ')';
    }
}
