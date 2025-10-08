package y92;

import android.content.res.Resources;

/* loaded from: classes3.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f433164d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(x0 x0Var) {
        super(0);
        this.f433164d = x0Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        x0 x0Var = this.f433164d;
        if (x0Var.P == null) {
            x0Var.X();
        } else {
            com.tencent.mm.plugin.finder.live.widget.d0.J(x0Var, null, false, 0, 7, null);
            x0Var.U();
        }
        return oh5.f0.f319900a;
    }
}
