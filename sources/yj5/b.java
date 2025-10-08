package yj5;

import java.util.List;
import kk5.o0;
import ti5.v0;

/* loaded from: classes14.dex */
public class b extends g {

    /* renamed from: b, reason: collision with root package name */
    public final di5.l f437452b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(List value, di5.l computeType) {
        super(value);
        kotlin.jvm.internal.o.g(value, "value");
        kotlin.jvm.internal.o.g(computeType, "computeType");
        this.f437452b = computeType;
    }

    @Override // yj5.g
    public o0 a(v0 module) {
        kotlin.jvm.internal.o.g(module, "module");
        o0 o0Var = (o0) this.f437452b.invoke(module);
        if (!qi5.o.z(o0Var) && !qi5.o.G(o0Var) && !qi5.o.C(o0Var, qi5.w.W.i()) && !qi5.o.C(o0Var, qi5.w.X.i()) && !qi5.o.C(o0Var, qi5.w.Y.i())) {
            qi5.o.C(o0Var, qi5.w.Z.i());
        }
        return o0Var;
    }
}
