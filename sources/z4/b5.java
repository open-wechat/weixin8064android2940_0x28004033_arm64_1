package z4;

/* loaded from: classes12.dex */
public abstract class b5 {

    /* renamed from: a, reason: collision with root package name */
    public final int f441417a;

    /* renamed from: b, reason: collision with root package name */
    public final int f441418b;

    /* renamed from: c, reason: collision with root package name */
    public final int f441419c;

    /* renamed from: d, reason: collision with root package name */
    public final int f441420d;

    public b5(int i16, int i17, int i18, int i19, kotlin.jvm.internal.i iVar) {
        this.f441417a = i16;
        this.f441418b = i17;
        this.f441419c = i18;
        this.f441420d = i19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b5)) {
            return false;
        }
        b5 b5Var = (b5) obj;
        return this.f441417a == b5Var.f441417a && this.f441418b == b5Var.f441418b && this.f441419c == b5Var.f441419c && this.f441420d == b5Var.f441420d;
    }

    public int hashCode() {
        return Integer.hashCode(this.f441417a) + Integer.hashCode(this.f441418b) + Integer.hashCode(this.f441419c) + Integer.hashCode(this.f441420d);
    }
}
