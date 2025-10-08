package z74;

import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f442551d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(b0 b0Var) {
        super(0);
        this.f442551d = b0Var;
    }

    @Override // di5.a
    public Object invoke() {
        b0 b0Var = this.f442551d;
        g74.a aVar = b0Var.f442417d;
        String strR0 = b0Var.r0();
        kotlin.jvm.internal.o.f(strR0, "<get-playerId>(...)");
        return new j(aVar, strR0, new WeakReference(b0Var));
    }
}
