package z0;

import java.util.List;

/* loaded from: classes12.dex */
public abstract class j2 {
    public static final int a(List list, di5.p pVar, di5.p pVar2, int i16, int i17, t1 t1Var, t1 t1Var2) {
        if (t1Var == t1Var2) {
            int size = list.size();
            float f16 = 0.0f;
            int iMax = 0;
            int i18 = 0;
            for (int i19 = 0; i19 < size; i19++) {
                o2.t tVar = (o2.t) list.get(i19);
                float fC = c(b(tVar));
                int iIntValue = ((Number) pVar.invoke(tVar, Integer.valueOf(i16))).intValue();
                if (fC == 0.0f) {
                    i18 += iIntValue;
                } else if (fC > 0.0f) {
                    f16 += fC;
                    iMax = Math.max(iMax, fi5.d.b(iIntValue / fC));
                }
            }
            return fi5.d.b(iMax * f16) + i18 + ((list.size() - 1) * i17);
        }
        int iMin = Math.min((list.size() - 1) * i17, i16);
        int size2 = list.size();
        float f17 = 0.0f;
        int iMax2 = 0;
        for (int i26 = 0; i26 < size2; i26++) {
            o2.t tVar2 = (o2.t) list.get(i26);
            float fC2 = c(b(tVar2));
            if (fC2 == 0.0f) {
                int iMin2 = Math.min(((Number) pVar2.invoke(tVar2, Integer.MAX_VALUE)).intValue(), i16 - iMin);
                iMin += iMin2;
                iMax2 = Math.max(iMax2, ((Number) pVar.invoke(tVar2, Integer.valueOf(iMin2))).intValue());
            } else if (fC2 > 0.0f) {
                f17 += fC2;
            }
        }
        int iB = f17 == 0.0f ? 0 : i16 == Integer.MAX_VALUE ? Integer.MAX_VALUE : fi5.d.b(Math.max(i16 - iMin, 0) / f17);
        int size3 = list.size();
        for (int i27 = 0; i27 < size3; i27++) {
            o2.t tVar3 = (o2.t) list.get(i27);
            float fC3 = c(b(tVar3));
            if (fC3 > 0.0f) {
                iMax2 = Math.max(iMax2, ((Number) pVar.invoke(tVar3, Integer.valueOf(iB != Integer.MAX_VALUE ? fi5.d.b(iB * fC3) : Integer.MAX_VALUE))).intValue());
            }
        }
        return iMax2;
    }

    public static final k2 b(o2.t tVar) {
        Object objG = tVar.g();
        if (objG instanceof k2) {
            return (k2) objG;
        }
        return null;
    }

    public static final float c(k2 k2Var) {
        if (k2Var != null) {
            return k2Var.f440819a;
        }
        return 0.0f;
    }

    public static final o2.s0 d(t1 orientation, di5.s arrangement, float f16, b3 crossAxisSize, p0 crossAxisAlignment) {
        kotlin.jvm.internal.o.g(orientation, "orientation");
        kotlin.jvm.internal.o.g(arrangement, "arrangement");
        kotlin.jvm.internal.o.g(crossAxisSize, "crossAxisSize");
        kotlin.jvm.internal.o.g(crossAxisAlignment, "crossAxisAlignment");
        return new i2(orientation, f16, crossAxisSize, arrangement, crossAxisAlignment);
    }
}
