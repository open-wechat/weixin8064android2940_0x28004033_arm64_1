package z0;

/* loaded from: classes12.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.s {

    /* renamed from: d, reason: collision with root package name */
    public static final h0 f440788d = new h0();

    public h0() {
        super(5);
    }

    @Override // di5.s
    public Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int iIntValue = ((Number) obj).intValue();
        int[] size = (int[]) obj2;
        i3.f density = (i3.f) obj4;
        int[] outPosition = (int[]) obj5;
        kotlin.jvm.internal.o.g(size, "size");
        kotlin.jvm.internal.o.g((i3.s) obj3, "<anonymous parameter 2>");
        kotlin.jvm.internal.o.g(density, "density");
        kotlin.jvm.internal.o.g(outPosition, "outPosition");
        ((k) p.f440847d).c(density, iIntValue, size, outPosition);
        return oh5.f0.f319900a;
    }
}
