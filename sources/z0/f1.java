package z0;

import java.util.List;

/* loaded from: classes12.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public static final f1 f440776d = new f1();

    public f1() {
        super(3);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        List measurables = (List) obj;
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(measurables, "measurables");
        d1 d1Var = d1.f440764d;
        e1 e1Var = e1.f440770d;
        t1 t1Var = t1.Horizontal;
        return Integer.valueOf(j2.a(measurables, d1Var, e1Var, iIntValue, iIntValue2, t1Var, t1Var));
    }
}
