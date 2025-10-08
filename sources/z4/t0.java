package z4;

/* loaded from: classes12.dex */
public final class t0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f441764a;

    /* renamed from: b, reason: collision with root package name */
    public final b5 f441765b;

    public t0(int i16, b5 hint) {
        kotlin.jvm.internal.o.g(hint, "hint");
        this.f441764a = i16;
        this.f441765b = hint;
    }

    public final int a(a1 loadType) {
        kotlin.jvm.internal.o.g(loadType, "loadType");
        int iOrdinal = loadType.ordinal();
        if (iOrdinal == 0) {
            throw new IllegalArgumentException("Cannot get presentedItems for loadType: REFRESH");
        }
        b5 b5Var = this.f441765b;
        if (iOrdinal == 1) {
            return b5Var.f441417a;
        }
        if (iOrdinal == 2) {
            return b5Var.f441418b;
        }
        throw new oh5.j();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return this.f441764a == t0Var.f441764a && kotlin.jvm.internal.o.b(this.f441765b, t0Var.f441765b);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f441764a) * 31;
        b5 b5Var = this.f441765b;
        return iHashCode + (b5Var != null ? b5Var.hashCode() : 0);
    }

    public String toString() {
        return "GenerationalViewportHint(generationId=" + this.f441764a + ", hint=" + this.f441765b + ")";
    }
}
