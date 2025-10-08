package z0;

import java.util.List;

/* loaded from: classes12.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public static final c1 f440751d = new c1();

    public c1() {
        super(3);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        List measurables = (List) obj;
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(measurables, "measurables");
        return Integer.valueOf(j2.a(measurables, a1.f440727d, b1.f440741d, iIntValue, iIntValue2, t1.Horizontal, t1.Vertical));
    }
}
