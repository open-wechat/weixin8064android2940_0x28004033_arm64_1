package z4;

/* loaded from: classes12.dex */
public final class v0 extends y0 {

    /* renamed from: b, reason: collision with root package name */
    public final Throwable f441790b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(Throwable error) {
        super(false, null);
        kotlin.jvm.internal.o.g(error, "error");
        this.f441790b = error;
    }

    public boolean equals(Object obj) {
        if (obj instanceof v0) {
            v0 v0Var = (v0) obj;
            if (this.f441829a == v0Var.f441829a && kotlin.jvm.internal.o.b(this.f441790b, v0Var.f441790b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f441829a) + this.f441790b.hashCode();
    }

    public String toString() {
        return "Error(endOfPaginationReached=" + this.f441829a + ", error=" + this.f441790b + ')';
    }
}
