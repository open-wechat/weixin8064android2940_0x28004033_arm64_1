package z0;

/* loaded from: classes12.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.s {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f440806d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(l lVar) {
        super(5);
        this.f440806d = lVar;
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
        this.f440806d.c(density, iIntValue, size, outPosition);
        return oh5.f0.f319900a;
    }
}
