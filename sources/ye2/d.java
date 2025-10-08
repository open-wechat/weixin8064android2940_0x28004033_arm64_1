package ye2;

/* loaded from: classes2.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f435121d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(p0 p0Var) {
        super(0);
        this.f435121d = p0Var;
    }

    @Override // di5.a
    public Object invoke() {
        p0 p0Var = this.f435121d;
        ef2.b bVar = p0Var.f435204y;
        if (bVar != null) {
            if (bVar.isShowing()) {
                bVar.dismiss();
            }
            p0Var.f435204y = null;
        }
        return oh5.f0.f319900a;
    }
}
