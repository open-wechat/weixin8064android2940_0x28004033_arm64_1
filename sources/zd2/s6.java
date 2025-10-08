package zd2;

/* loaded from: classes.dex */
public final class s6 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f444073a;

    /* renamed from: b, reason: collision with root package name */
    public final xb5.t f444074b;

    public s6(boolean z16, xb5.t fromScene) {
        kotlin.jvm.internal.o.g(fromScene, "fromScene");
        this.f444073a = z16;
        this.f444074b = fromScene;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s6)) {
            return false;
        }
        s6 s6Var = (s6) obj;
        return this.f444073a == s6Var.f444073a && this.f444074b == s6Var.f444074b;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f444073a) * 31) + this.f444074b.hashCode();
    }

    public String toString() {
        return "WishPanelClickData(open=" + this.f444073a + ", fromScene=" + this.f444074b + ')';
    }

    public /* synthetic */ s6(boolean z16, xb5.t tVar, int i16, kotlin.jvm.internal.i iVar) {
        this(z16, (i16 & 2) != 0 ? xb5.t.f422308d : tVar);
    }
}
