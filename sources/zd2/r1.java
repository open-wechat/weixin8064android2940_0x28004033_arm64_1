package zd2;

/* loaded from: classes3.dex */
public final class r1 {

    /* renamed from: a, reason: collision with root package name */
    public t1 f444047a;

    /* renamed from: b, reason: collision with root package name */
    public v1 f444048b;

    public r1(t1 range, v1 trans) {
        kotlin.jvm.internal.o.g(range, "range");
        kotlin.jvm.internal.o.g(trans, "trans");
        this.f444047a = range;
        this.f444048b = trans;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r1)) {
            return false;
        }
        r1 r1Var = (r1) obj;
        return this.f444047a == r1Var.f444047a && this.f444048b == r1Var.f444048b;
    }

    public int hashCode() {
        return (this.f444047a.hashCode() * 31) + this.f444048b.hashCode();
    }

    public String toString() {
        return "DanmakuConfig(range=" + this.f444047a + ", trans=" + this.f444048b + ')';
    }
}
