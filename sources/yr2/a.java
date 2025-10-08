package yr2;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f438941a;

    /* renamed from: b, reason: collision with root package name */
    public final String f438942b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f438943c;

    public a(String id6, String token, boolean z16) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(token, "token");
        this.f438941a = id6;
        this.f438942b = token;
        this.f438943c = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.o.b(this.f438941a, aVar.f438941a) && kotlin.jvm.internal.o.b(this.f438942b, aVar.f438942b) && this.f438943c == aVar.f438943c;
    }

    public int hashCode() {
        return (((this.f438941a.hashCode() * 31) + this.f438942b.hashCode()) * 31) + Boolean.hashCode(this.f438943c);
    }

    public String toString() {
        return "MsgState(id=" + this.f438941a + ", token=" + this.f438942b + ", isExposing=" + this.f438943c + ')';
    }
}
