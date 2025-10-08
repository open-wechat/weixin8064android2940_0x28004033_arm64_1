package zd2;

/* loaded from: classes3.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f443970a;

    /* renamed from: b, reason: collision with root package name */
    public final int f443971b;

    public o0(String str, int i16) {
        this.f443970a = str;
        this.f443971b = i16;
    }

    public final boolean a(o0 other) {
        kotlin.jvm.internal.o.g(other, "other");
        String str = other.f443970a;
        return (str == null || str.length() == 0) || !kotlin.jvm.internal.o.b(str, this.f443970a) || this.f443971b < other.f443971b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return kotlin.jvm.internal.o.b(this.f443970a, o0Var.f443970a) && this.f443971b == o0Var.f443971b;
    }

    public int hashCode() {
        String str = this.f443970a;
        return ((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.f443971b);
    }

    public String toString() {
        return "CheerInfoVersion[id = " + this.f443970a + ", version = " + this.f443971b + ']';
    }
}
