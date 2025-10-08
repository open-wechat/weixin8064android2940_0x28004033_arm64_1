package z0;

/* loaded from: classes12.dex */
public final class e2 implements d2 {

    /* renamed from: a, reason: collision with root package name */
    public final float f440771a;

    /* renamed from: b, reason: collision with root package name */
    public final float f440772b;

    /* renamed from: c, reason: collision with root package name */
    public final float f440773c;

    /* renamed from: d, reason: collision with root package name */
    public final float f440774d;

    public e2(float f16, float f17, float f18, float f19, kotlin.jvm.internal.i iVar) {
        this.f440771a = f16;
        this.f440772b = f17;
        this.f440773c = f18;
        this.f440774d = f19;
    }

    public float a(i3.s layoutDirection) {
        kotlin.jvm.internal.o.g(layoutDirection, "layoutDirection");
        return layoutDirection == i3.s.Ltr ? this.f440771a : this.f440773c;
    }

    public float b(i3.s layoutDirection) {
        kotlin.jvm.internal.o.g(layoutDirection, "layoutDirection");
        return layoutDirection == i3.s.Ltr ? this.f440773c : this.f440771a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e2)) {
            return false;
        }
        e2 e2Var = (e2) obj;
        return i3.h.a(this.f440771a, e2Var.f440771a) && i3.h.a(this.f440772b, e2Var.f440772b) && i3.h.a(this.f440773c, e2Var.f440773c) && i3.h.a(this.f440774d, e2Var.f440774d);
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f440771a) * 31) + Float.hashCode(this.f440772b)) * 31) + Float.hashCode(this.f440773c)) * 31) + Float.hashCode(this.f440774d);
    }

    public String toString() {
        return "PaddingValues(start=" + ((Object) i3.h.b(this.f440771a)) + ", top=" + ((Object) i3.h.b(this.f440772b)) + ", end=" + ((Object) i3.h.b(this.f440773c)) + ", bottom=" + ((Object) i3.h.b(this.f440774d)) + ')';
    }
}
