package z0;

import java.util.List;

/* loaded from: classes12.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public static final i1 f440807d = new i1();

    public i1() {
        super(3);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        List measurables = (List) obj;
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(measurables, "measurables");
        g1 g1Var = g1.f440784d;
        h1 h1Var = h1.f440789d;
        t1 t1Var = t1.Vertical;
        return Integer.valueOf(j2.a(measurables, g1Var, h1Var, iIntValue, iIntValue2, t1Var, t1Var));
    }
}
