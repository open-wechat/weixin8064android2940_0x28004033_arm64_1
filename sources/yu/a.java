package yu;

import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f439696a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.a f439697b;

    public a(String name, di5.a execute) {
        o.g(name, "name");
        o.g(execute, "execute");
        this.f439696a = name;
        this.f439697b = execute;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f439696a, aVar.f439696a) && o.b(this.f439697b, aVar.f439697b);
    }

    public int hashCode() {
        return (this.f439696a.hashCode() * 31) + this.f439697b.hashCode();
    }

    public String toString() {
        return "TestItem(name=" + this.f439696a + ", execute=" + this.f439697b + ')';
    }
}
