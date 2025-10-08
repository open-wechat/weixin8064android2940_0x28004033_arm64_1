package yj5;

import kk5.o0;
import kk5.z0;
import ti5.l0;
import ti5.v0;

/* loaded from: classes14.dex */
public final class f0 extends i0 {
    public f0(int i16) {
        super(Integer.valueOf(i16));
    }

    @Override // yj5.g
    public o0 a(v0 module) {
        kotlin.jvm.internal.o.g(module, "module");
        ti5.g gVarA = l0.a(module, qi5.w.U);
        z0 z0VarK = gVarA != null ? gVarA.k() : null;
        return z0VarK == null ? mk5.m.c(mk5.l.F, "UInt") : z0VarK;
    }

    @Override // yj5.g
    public String toString() {
        return ((Number) this.f437457a).intValue() + ".toUInt()";
    }
}
