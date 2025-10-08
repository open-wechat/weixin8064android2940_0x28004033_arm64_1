package zd2;

/* loaded from: classes3.dex */
public final class s1 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f444066a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f444067b;

    public s1(Object msg, boolean z16) {
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f444066a = msg;
        this.f444067b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s1)) {
            return false;
        }
        s1 s1Var = (s1) obj;
        return kotlin.jvm.internal.o.b(this.f444066a, s1Var.f444066a) && this.f444067b == s1Var.f444067b;
    }

    public int hashCode() {
        return (this.f444066a.hashCode() * 31) + Boolean.hashCode(this.f444067b);
    }

    public String toString() {
        return "DanmakuMsg(msg=" + this.f444066a + ", mustShow=" + this.f444067b + ')';
    }
}
