package zx;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f447811a;

    /* renamed from: b, reason: collision with root package name */
    public final int f447812b;

    public e(String actionName, int i16) {
        kotlin.jvm.internal.o.g(actionName, "actionName");
        this.f447811a = actionName;
        this.f447812b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.o.b(this.f447811a, eVar.f447811a) && this.f447812b == eVar.f447812b;
    }

    public int hashCode() {
        return (this.f447811a.hashCode() * 31) + Integer.hashCode(this.f447812b);
    }

    public String toString() {
        return "EcsActionInfo(actionName=" + this.f447811a + ", supportVersion=" + this.f447812b + ')';
    }
}
