package z0;

import java.util.List;

/* loaded from: classes12.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public static final o1 f440843d = new o1();

    public o1() {
        super(3);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        List measurables = (List) obj;
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(measurables, "measurables");
        m1 m1Var = m1.f440835d;
        n1 n1Var = n1.f440839d;
        t1 t1Var = t1.Vertical;
        return Integer.valueOf(j2.a(measurables, m1Var, n1Var, iIntValue, iIntValue2, t1Var, t1Var));
    }
}
