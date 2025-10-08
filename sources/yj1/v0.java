package yj1;

/* loaded from: classes9.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f437254d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(z0 z0Var) {
        super(1);
        this.f437254d = z0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        z0 z0Var = this.f437254d;
        if (zBooleanValue) {
            xj1.a aVar = z0Var.f437268J;
            kotlin.jvm.internal.o.d(aVar);
            kotlin.jvm.internal.o.d(z0Var.f437268J);
            aVar.field_inBlacklist = !r1.field_inBlacklist;
            ah0.v.V(new t0(z0Var));
        } else {
            ah0.v.V(new u0(z0Var));
        }
        return oh5.f0.f319900a;
    }
}
