package yj5;

import java.util.Arrays;
import kk5.o0;
import kk5.z0;
import ti5.v0;

/* loaded from: classes14.dex */
public final class e extends t {
    public e(char c16) {
        super(Character.valueOf(c16));
    }

    @Override // yj5.g
    public o0 a(v0 module) {
        kotlin.jvm.internal.o.g(module, "module");
        qi5.o oVarH = module.h();
        oVarH.getClass();
        z0 z0VarT = oVarH.t(qi5.r.f337507m);
        if (z0VarT != null) {
            return z0VarT;
        }
        qi5.o.a(63);
        throw null;
    }

    @Override // yj5.g
    public String toString() {
        String strValueOf;
        Object[] objArr = new Object[2];
        Object obj = this.f437457a;
        boolean z16 = false;
        objArr[0] = Integer.valueOf(((Character) obj).charValue());
        char cCharValue = ((Character) obj).charValue();
        if (cCharValue == '\b') {
            strValueOf = "\\b";
        } else if (cCharValue == '\t') {
            strValueOf = "\\t";
        } else if (cCharValue == '\n') {
            strValueOf = "\\n";
        } else if (cCharValue == '\f') {
            strValueOf = "\\f";
        } else if (cCharValue == '\r') {
            strValueOf = "\\r";
        } else {
            byte type = (byte) Character.getType(cCharValue);
            if (type != 0 && type != 13 && type != 14 && type != 15 && type != 16 && type != 18 && type != 19) {
                z16 = true;
            }
            strValueOf = z16 ? String.valueOf(cCharValue) : "?";
        }
        objArr[1] = strValueOf;
        String str = String.format("\\u%04X ('%s')", Arrays.copyOf(objArr, 2));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return str;
    }
}
