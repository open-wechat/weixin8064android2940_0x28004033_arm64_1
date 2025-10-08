package z0;

/* loaded from: classes12.dex */
public final class q extends androidx.compose.ui.platform.i3 implements o2.j1 {

    /* renamed from: d, reason: collision with root package name */
    public final v1.d f440852d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f440853e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(v1.d alignment, boolean z16, di5.l inspectorInfo) {
        super(inspectorInfo);
        kotlin.jvm.internal.o.g(alignment, "alignment");
        kotlin.jvm.internal.o.g(inspectorInfo, "inspectorInfo");
        this.f440852d = alignment;
        this.f440853e = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        q qVar = obj instanceof q ? (q) obj : null;
        if (qVar == null) {
            return false;
        }
        return kotlin.jvm.internal.o.b(this.f440852d, qVar.f440852d) && this.f440853e == qVar.f440853e;
    }

    public int hashCode() {
        return (this.f440852d.hashCode() * 31) + Boolean.hashCode(this.f440853e);
    }

    @Override // v1.t
    public boolean m(di5.l predicate) {
        kotlin.jvm.internal.o.g(predicate, "predicate");
        return v1.r.a(this, predicate);
    }

    @Override // o2.j1
    public Object o(i3.f fVar, Object obj) {
        kotlin.jvm.internal.o.g(fVar, "<this>");
        return this;
    }

    @Override // v1.t
    public v1.t p(v1.t other) {
        kotlin.jvm.internal.o.g(other, "other");
        return v1.q.a(this, other);
    }

    public String toString() {
        return "BoxChildData(alignment=" + this.f440852d + ", matchParentSize=" + this.f440853e + ')';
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
