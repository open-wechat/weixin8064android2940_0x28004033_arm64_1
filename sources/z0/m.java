package z0;

/* loaded from: classes10.dex */
public final class m extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final m f440833d = new m();

    public m() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        i3.s layoutDirection = (i3.s) obj2;
        kotlin.jvm.internal.o.g(layoutDirection, "layoutDirection");
        int i16 = v1.d.f377760a;
        return Integer.valueOf(fi5.d.b(((iIntValue + 0) / 2.0f) * (1 + (layoutDirection != i3.s.Ltr ? (-1.0f) * (-1) : -1.0f))));
    }
}
