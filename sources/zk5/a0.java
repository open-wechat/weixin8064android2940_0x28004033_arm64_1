package zk5;

/* loaded from: classes12.dex */
public final class a0 extends b0 {

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f445933a;

    public a0(Throwable th6) {
        this.f445933a = th6;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a0) {
            if (kotlin.jvm.internal.o.b(this.f445933a, ((a0) obj).f445933a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Throwable th6 = this.f445933a;
        if (th6 != null) {
            return th6.hashCode();
        }
        return 0;
    }

    @Override // zk5.b0
    public String toString() {
        return "Closed(" + this.f445933a + ')';
    }
}
