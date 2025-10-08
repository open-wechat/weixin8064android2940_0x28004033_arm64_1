package zd2;

/* loaded from: classes.dex */
public final class i2 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f443837a;

    /* renamed from: b, reason: collision with root package name */
    public final int f443838b;

    public i2(boolean z16, int i16) {
        this.f443837a = z16;
        this.f443838b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i2)) {
            return false;
        }
        i2 i2Var = (i2) obj;
        return this.f443837a == i2Var.f443837a && this.f443838b == i2Var.f443838b;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f443837a) * 31) + Integer.hashCode(this.f443838b);
    }

    public String toString() {
        return "PanelTurnOnParameters(isTurnOn=" + this.f443837a + ", from=" + this.f443838b + ')';
    }

    public /* synthetic */ i2(boolean z16, int i16, int i17, kotlin.jvm.internal.i iVar) {
        this(z16, (i17 & 2) != 0 ? 0 : i16);
    }
}
