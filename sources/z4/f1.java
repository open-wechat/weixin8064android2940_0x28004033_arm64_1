package z4;

/* loaded from: classes12.dex */
public final class f1 extends l1 {

    /* renamed from: a, reason: collision with root package name */
    public final a1 f441481a;

    /* renamed from: b, reason: collision with root package name */
    public final int f441482b;

    /* renamed from: c, reason: collision with root package name */
    public final int f441483c;

    /* renamed from: d, reason: collision with root package name */
    public final int f441484d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(a1 loadType, int i16, int i17, int i18) {
        super(null);
        kotlin.jvm.internal.o.g(loadType, "loadType");
        this.f441481a = loadType;
        this.f441482b = i16;
        this.f441483c = i17;
        this.f441484d = i18;
        if (!(loadType != a1.REFRESH)) {
            throw new IllegalArgumentException("Drop load type must be PREPEND or APPEND".toString());
        }
        if (!(b() > 0)) {
            throw new IllegalArgumentException(("Drop count must be > 0, but was " + b()).toString());
        }
        if (i18 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Invalid placeholdersRemaining " + i18).toString());
    }

    public final int b() {
        return (this.f441483c - this.f441482b) + 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) obj;
        return kotlin.jvm.internal.o.b(this.f441481a, f1Var.f441481a) && this.f441482b == f1Var.f441482b && this.f441483c == f1Var.f441483c && this.f441484d == f1Var.f441484d;
    }

    public int hashCode() {
        a1 a1Var = this.f441481a;
        return ((((((a1Var != null ? a1Var.hashCode() : 0) * 31) + Integer.hashCode(this.f441482b)) * 31) + Integer.hashCode(this.f441483c)) * 31) + Integer.hashCode(this.f441484d);
    }

    public String toString() {
        return "Drop(loadType=" + this.f441481a + ", minPageOffset=" + this.f441482b + ", maxPageOffset=" + this.f441483c + ", placeholdersRemaining=" + this.f441484d + ")";
    }
}
