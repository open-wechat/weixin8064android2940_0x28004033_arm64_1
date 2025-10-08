package z0;

import java.util.List;

/* loaded from: classes12.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public static final l1 f440827d = new l1();

    public l1() {
        super(3);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        List measurables = (List) obj;
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(measurables, "measurables");
        return Integer.valueOf(j2.a(measurables, j1.f440816d, k1.f440818d, iIntValue, iIntValue2, t1.Vertical, t1.Horizontal));
    }
}
