package zj0;

import java.util.Map;
import js0.o7;

/* loaded from: classes6.dex */
public interface m0 extends bv4.m {
    static /* synthetic */ void Hf(m0 m0Var, String str, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: markEventBegin");
        }
        if ((i16 & 2) != 0) {
            str2 = null;
        }
        ((o7) m0Var).fa(str, str2);
    }

    static /* synthetic */ void Pf(m0 m0Var, String str, String str2, String str3, Map map, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: markEventEnd");
        }
        if ((i16 & 2) != 0) {
            str2 = null;
        }
        if ((i16 & 4) != 0) {
            str3 = null;
        }
        if ((i16 & 8) != 0) {
            map = null;
        }
        ((o7) m0Var).ga(str, str2, str3, map);
    }

    static /* synthetic */ void h2(m0 m0Var, Map map, String str, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addParams");
        }
        if ((i16 & 4) != 0) {
            str2 = null;
        }
        ((o7) m0Var).aa(map, str, str2);
    }
}
