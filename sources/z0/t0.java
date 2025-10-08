package z0;

/* loaded from: classes12.dex */
public final class t0 extends androidx.compose.ui.platform.i3 implements o2.j1 {

    /* renamed from: d, reason: collision with root package name */
    public final v1.b f440869d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(v1.b horizontal, di5.l inspectorInfo) {
        super(inspectorInfo);
        kotlin.jvm.internal.o.g(horizontal, "horizontal");
        kotlin.jvm.internal.o.g(inspectorInfo, "inspectorInfo");
        this.f440869d = horizontal;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        t0 t0Var = obj instanceof t0 ? (t0) obj : null;
        if (t0Var == null) {
            return false;
        }
        return kotlin.jvm.internal.o.b(this.f440869d, t0Var.f440869d);
    }

    public int hashCode() {
        return this.f440869d.hashCode();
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
        v1.b horizontal = this.f440869d;
        kotlin.jvm.internal.o.g(horizontal, "horizontal");
        k2Var.f440821c = new n0(horizontal);
        return k2Var;
    }

    @Override // v1.t
    public v1.t p(v1.t other) {
        kotlin.jvm.internal.o.g(other, "other");
        return v1.q.a(this, other);
    }

    public String toString() {
        return "HorizontalAlignModifier(horizontal=" + this.f440869d + ')';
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
