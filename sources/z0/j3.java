package z0;

/* loaded from: classes12.dex */
public final class j3 extends androidx.compose.ui.platform.i3 implements o2.j1 {

    /* renamed from: d, reason: collision with root package name */
    public final v1.c f440817d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(v1.c vertical, di5.l inspectorInfo) {
        super(inspectorInfo);
        kotlin.jvm.internal.o.g(vertical, "vertical");
        kotlin.jvm.internal.o.g(inspectorInfo, "inspectorInfo");
        this.f440817d = vertical;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        j3 j3Var = obj instanceof j3 ? (j3) obj : null;
        if (j3Var == null) {
            return false;
        }
        return kotlin.jvm.internal.o.b(this.f440817d, j3Var.f440817d);
    }

    public int hashCode() {
        return this.f440817d.hashCode();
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
        v1.c vertical = this.f440817d;
        kotlin.jvm.internal.o.g(vertical, "vertical");
        k2Var.f440821c = new o0(vertical);
        return k2Var;
    }

    @Override // v1.t
    public v1.t p(v1.t other) {
        kotlin.jvm.internal.o.g(other, "other");
        return v1.q.a(this, other);
    }

    public String toString() {
        return "VerticalAlignModifier(vertical=" + this.f440817d + ')';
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
