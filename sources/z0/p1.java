package z0;

/* loaded from: classes12.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final p1 f440851d = new p1();

    public p1() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o2.t intrinsicSize = (o2.t) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(intrinsicSize, "$this$intrinsicSize");
        return Integer.valueOf(intrinsicSize.m(iIntValue));
    }
}
