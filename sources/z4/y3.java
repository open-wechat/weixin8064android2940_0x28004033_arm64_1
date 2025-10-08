package z4;

/* loaded from: classes6.dex */
public final class y3 extends a4 {

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f441844a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(Throwable throwable) {
        super(null);
        kotlin.jvm.internal.o.g(throwable, "throwable");
        this.f441844a = throwable;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof y3) && kotlin.jvm.internal.o.b(this.f441844a, ((y3) obj).f441844a);
        }
        return true;
    }

    public int hashCode() {
        Throwable th6 = this.f441844a;
        if (th6 != null) {
            return th6.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "Error(throwable=" + this.f441844a + ")";
    }
}
