package y62;

import wq4.rk1;
import wq4.sk1;

/* loaded from: classes3.dex */
public final class z4 extends kotlin.jvm.internal.q implements di5.s {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k5 f432306d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(k5 k5Var) {
        super(5);
        this.f432306d = k5Var;
    }

    @Override // di5.s
    public Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        sk1 sk1Var;
        String gestureId = (String) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        float fFloatValue2 = ((Number) obj3).floatValue();
        float fFloatValue3 = ((Number) obj4).floatValue();
        float fFloatValue4 = ((Number) obj5).floatValue();
        kotlin.jvm.internal.o.g(gestureId, "gestureId");
        float f16 = -fFloatValue;
        float f17 = -fFloatValue3;
        String strValueOf = String.valueOf(System.nanoTime());
        k5 k5Var = this.f432306d;
        String strK5 = ((zd2.v0) k5Var.business(zd2.v0.class)).k5();
        if (strK5 == null) {
            strK5 = "";
        }
        String str = strK5;
        boolean zBooleanValue = ((Boolean) ((b5) k5Var.f431085q).S(str, Float.valueOf(0.5f), gestureId, strValueOf, Float.valueOf(f16), Float.valueOf(fFloatValue2), Float.valueOf(f17), Float.valueOf(fFloatValue4), k5Var.f431086r, "")).booleanValue();
        String str2 = k5Var.f431086r;
        rk1 rk1VarA = h82.a0.f259810a.a(com.tencent.mm.sdk.platformtools.d8.a(gestureId));
        return new th0.a(zBooleanValue, str, 0.5f, gestureId, strValueOf, f16, fFloatValue2, f17, fFloatValue4, str2, (rk1VarA == null || (sk1Var = (sk1) rk1VarA.getCustom(7)) == null) ? -1 : sk1Var.getInteger(3));
    }
}
