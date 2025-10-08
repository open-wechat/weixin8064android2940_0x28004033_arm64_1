package z0;

/* loaded from: classes12.dex */
public final class n0 extends p0 {

    /* renamed from: a, reason: collision with root package name */
    public final v1.b f440838a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(v1.b horizontal) {
        super(null);
        kotlin.jvm.internal.o.g(horizontal, "horizontal");
        this.f440838a = horizontal;
    }

    @Override // z0.p0
    public int a(int i16, i3.s layoutDirection, o2.m1 placeable, int i17) {
        kotlin.jvm.internal.o.g(layoutDirection, "layoutDirection");
        kotlin.jvm.internal.o.g(placeable, "placeable");
        return ((v1.e) this.f440838a).a(0, i16, layoutDirection);
    }
}
