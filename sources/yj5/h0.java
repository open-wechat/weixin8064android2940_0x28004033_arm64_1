package yj5;

import kk5.o0;
import kk5.z0;
import ti5.l0;
import ti5.v0;

/* loaded from: classes14.dex */
public final class h0 extends i0 {
    public h0(short s16) {
        super(Short.valueOf(s16));
    }

    @Override // yj5.g
    public o0 a(v0 module) {
        kotlin.jvm.internal.o.g(module, "module");
        ti5.g gVarA = l0.a(module, qi5.w.T);
        z0 z0VarK = gVarA != null ? gVarA.k() : null;
        return z0VarK == null ? mk5.m.c(mk5.l.F, "UShort") : z0VarK;
    }

    @Override // yj5.g
    public String toString() {
        return ((Number) this.f437457a).intValue() + ".toUShort()";
    }
}
