package y65;

import j1.u2;

/* loaded from: classes12.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f432633d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(u2 u2Var) {
        super(1);
        this.f432633d = u2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        y1.i0 it = (y1.i0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        u2 u2Var = this.f432633d;
        y1.j0 j0Var = (y1.j0) it;
        if (((Boolean) u2Var.getValue()).booleanValue() != j0Var.i()) {
            u2Var.setValue(Boolean.valueOf(j0Var.i()));
        }
        return oh5.f0.f319900a;
    }
}
