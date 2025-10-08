package zd2;

/* loaded from: classes3.dex */
public final class j4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f443857d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4(k4 k4Var) {
        super(0);
        this.f443857d = k4Var;
    }

    @Override // di5.a
    public Object invoke() {
        xi0.g gVar = xi0.k.f423962a;
        if (gVar != null) {
            k4 k4Var = this.f443857d;
            gVar.onCloseLiveMic(new xi0.f(((x0) k4Var.business(x0.class)).f444317q.getLong(0), "", "", ((v0) k4Var.business(v0.class)).k5(), 0, 16, null));
        }
        return oh5.f0.f319900a;
    }
}
