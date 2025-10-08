package yj5;

import kk5.o0;
import kk5.z0;
import ti5.v0;

/* loaded from: classes14.dex */
public final class b0 extends g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(String value) {
        super(value);
        kotlin.jvm.internal.o.g(value, "value");
    }

    @Override // yj5.g
    public o0 a(v0 module) {
        kotlin.jvm.internal.o.g(module, "module");
        z0 z0VarV = module.h().v();
        kotlin.jvm.internal.o.f(z0VarV, "getStringType(...)");
        return z0VarV;
    }

    @Override // yj5.g
    public String toString() {
        return "\"" + ((String) this.f437457a) + '\"';
    }
}
