package yd2;

/* loaded from: classes3.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f434928a;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f434929b;

    public k0(boolean z16, com.tencent.mm.protobuf.g gVar) {
        this.f434928a = z16;
        this.f434929b = gVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return this.f434928a == k0Var.f434928a && kotlin.jvm.internal.o.b(this.f434929b, k0Var.f434929b);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.f434928a) * 31;
        com.tencent.mm.protobuf.g gVar = this.f434929b;
        return iHashCode + (gVar == null ? 0 : gVar.hashCode());
    }

    public String toString() {
        return "BoxRedDotInfo(hasRedDot=" + this.f434928a + ", lastBuffer=" + this.f434929b + ')';
    }
}
