package z0;

/* loaded from: classes12.dex */
public final class g0 implements f0, z {

    /* renamed from: a, reason: collision with root package name */
    public final i3.f f440782a;

    /* renamed from: b, reason: collision with root package name */
    public final long f440783b;

    public g0(i3.f fVar, long j16, kotlin.jvm.internal.i iVar) {
        this.f440782a = fVar;
        this.f440783b = j16;
    }

    @Override // z0.z
    public v1.t a(v1.t tVar, v1.d alignment) {
        kotlin.jvm.internal.o.g(tVar, "<this>");
        kotlin.jvm.internal.o.g(alignment, "alignment");
        boolean z16 = androidx.compose.ui.platform.f3.f6243a;
        return tVar.p(new q(alignment, false, androidx.compose.ui.platform.e3.f6234d));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return kotlin.jvm.internal.o.b(this.f440782a, g0Var.f440782a) && i3.c.b(this.f440783b, g0Var.f440783b);
    }

    public int hashCode() {
        return (this.f440782a.hashCode() * 31) + Long.hashCode(this.f440783b);
    }

    public String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.f440782a + ", constraints=" + ((Object) i3.c.k(this.f440783b)) + ')';
    }
}
