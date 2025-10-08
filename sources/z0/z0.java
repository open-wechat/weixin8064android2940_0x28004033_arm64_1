package z0;

import java.util.List;

/* loaded from: classes12.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public static final z0 f440909d = new z0();

    public z0() {
        super(3);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        List measurables = (List) obj;
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(measurables, "measurables");
        x0 x0Var = x0.f440898d;
        y0 y0Var = y0.f440904d;
        t1 t1Var = t1.Horizontal;
        return Integer.valueOf(j2.a(measurables, x0Var, y0Var, iIntValue, iIntValue2, t1Var, t1Var));
    }
}
