package z0;

/* loaded from: classes12.dex */
public final class o0 extends p0 {

    /* renamed from: a, reason: collision with root package name */
    public final v1.c f440842a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(v1.c vertical) {
        super(null);
        kotlin.jvm.internal.o.g(vertical, "vertical");
        this.f440842a = vertical;
    }

    @Override // z0.p0
    public int a(int i16, i3.s layoutDirection, o2.m1 placeable, int i17) {
        kotlin.jvm.internal.o.g(layoutDirection, "layoutDirection");
        kotlin.jvm.internal.o.g(placeable, "placeable");
        return ((v1.f) this.f440842a).a(0, i16);
    }
}
