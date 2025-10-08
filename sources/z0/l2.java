package z0;

/* loaded from: classes12.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.s {

    /* renamed from: d, reason: collision with root package name */
    public static final l2 f440828d = new l2();

    public l2() {
        super(5);
    }

    @Override // di5.s
    public Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int iIntValue = ((Number) obj).intValue();
        int[] size = (int[]) obj2;
        i3.s layoutDirection = (i3.s) obj3;
        i3.f density = (i3.f) obj4;
        int[] outPosition = (int[]) obj5;
        kotlin.jvm.internal.o.g(size, "size");
        kotlin.jvm.internal.o.g(layoutDirection, "layoutDirection");
        kotlin.jvm.internal.o.g(density, "density");
        kotlin.jvm.internal.o.g(outPosition, "outPosition");
        ((j) p.f440845b).b(density, iIntValue, size, layoutDirection, outPosition);
        return oh5.f0.f319900a;
    }
}
