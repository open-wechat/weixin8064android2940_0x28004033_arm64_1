package yj5;

import kk5.o0;
import kk5.z0;
import ti5.v0;

/* loaded from: classes14.dex */
public final class j extends g {
    public j(double d16) {
        super(Double.valueOf(d16));
    }

    @Override // yj5.g
    public o0 a(v0 module) {
        kotlin.jvm.internal.o.g(module, "module");
        qi5.o oVarH = module.h();
        oVarH.getClass();
        z0 z0VarT = oVarH.t(qi5.r.f337513s);
        if (z0VarT != null) {
            return z0VarT;
        }
        qi5.o.a(62);
        throw null;
    }

    @Override // yj5.g
    public String toString() {
        return ((Number) this.f437457a).doubleValue() + ".toDouble()";
    }
}
