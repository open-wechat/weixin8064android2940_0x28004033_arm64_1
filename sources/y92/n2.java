package y92;

import android.content.res.Resources;

/* loaded from: classes3.dex */
public final class n2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p2 f433122d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(p2 p2Var) {
        super(0);
        this.f433122d = p2Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        p2 p2Var = this.f433122d;
        if (!(!((ae2.g) p2Var.f433146h.P0(ae2.g.class)).f2617r.isEmpty()) || p2Var.f433149n == 8) {
            p2Var.w();
        } else {
            k72.r0 r0Var = (k72.r0) p2Var.f433146h.T0(k72.r0.class);
            if (r0Var != null) {
                ld2.u.d(r0Var, null, null, new m2(r0Var, p2Var, null), 3, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
