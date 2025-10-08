package ze;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f444394a;

    /* renamed from: b, reason: collision with root package name */
    public final int f444395b;

    public a(int i16, int i17) {
        this.f444394a = i16;
        this.f444395b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f444394a == aVar.f444394a && this.f444395b == aVar.f444395b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f444394a) * 31) + Integer.hashCode(this.f444395b);
    }

    public String toString() {
        return "KeyboardDisplayAction(keyboardType=" + this.f444394a + ", viewId=" + this.f444395b + ')';
    }
}
