package z0;

/* loaded from: classes12.dex */
public final class u1 extends androidx.compose.ui.platform.i3 implements o2.j1 {

    /* renamed from: d, reason: collision with root package name */
    public final float f440875d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f440876e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(float f16, boolean z16, di5.l inspectorInfo) {
        super(inspectorInfo);
        kotlin.jvm.internal.o.g(inspectorInfo, "inspectorInfo");
        this.f440875d = f16;
        this.f440876e = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        u1 u1Var = obj instanceof u1 ? (u1) obj : null;
        if (u1Var == null) {
            return false;
        }
        return ((this.f440875d > u1Var.f440875d ? 1 : (this.f440875d == u1Var.f440875d ? 0 : -1)) == 0) && this.f440876e == u1Var.f440876e;
    }

    public int hashCode() {
        return (Float.hashCode(this.f440875d) * 31) + Boolean.hashCode(this.f440876e);
    }

    @Override // v1.t
    public boolean m(di5.l predicate) {
        kotlin.jvm.internal.o.g(predicate, "predicate");
        return v1.r.a(this, predicate);
    }

    @Override // o2.j1
    public Object o(i3.f fVar, Object obj) {
        kotlin.jvm.internal.o.g(fVar, "<this>");
        k2 k2Var = obj instanceof k2 ? (k2) obj : null;
        if (k2Var == null) {
            k2Var = new k2(0.0f, false, null, 7, null);
        }
        k2Var.f440819a = this.f440875d;
        k2Var.f440820b = this.f440876e;
        return k2Var;
    }

    @Override // v1.t
    public v1.t p(v1.t other) {
        kotlin.jvm.internal.o.g(other, "other");
        return v1.q.a(this, other);
    }

    public String toString() {
        return "LayoutWeightImpl(weight=" + this.f440875d + ", fill=" + this.f440876e + ')';
    }

    @Override // v1.t
    public Object w(Object obj, di5.p operation) {
        kotlin.jvm.internal.o.g(operation, "operation");
        return operation.invoke(this, obj);
    }

    @Override // v1.t
    public Object x(Object obj, di5.p operation) {
        kotlin.jvm.internal.o.g(operation, "operation");
        return operation.invoke(obj, this);
    }
}
