package yj5;

import kk5.o0;
import kk5.z0;
import ti5.l0;
import ti5.v0;

/* loaded from: classes14.dex */
public final class e0 extends i0 {
    public e0(byte b16) {
        super(Byte.valueOf(b16));
    }

    @Override // yj5.g
    public o0 a(v0 module) {
        kotlin.jvm.internal.o.g(module, "module");
        ti5.g gVarA = l0.a(module, qi5.w.S);
        z0 z0VarK = gVarA != null ? gVarA.k() : null;
        return z0VarK == null ? mk5.m.c(mk5.l.F, "UByte") : z0VarK;
    }

    @Override // yj5.g
    public String toString() {
        return ((Number) this.f437457a).intValue() + ".toUByte()";
    }
}
