package zp0;

/* loaded from: classes6.dex */
public final class h1 implements qr0.a {

    /* renamed from: a */
    public final /* synthetic */ v0 f446584a;

    public h1(v0 v0Var) {
        this.f446584a = v0Var;
    }

    @Override // qr0.a
    public void a(int i16) {
        v0 v0Var = this.f446584a;
        if (i16 == 0) {
            kotlinx.coroutines.l.d(v0Var.getMainScope(), null, null, new f1(v0Var, null), 3, null);
        } else {
            if (i16 != 1) {
                return;
            }
            kotlinx.coroutines.l.d(v0Var.getMainScope(), null, null, new g1(v0Var, null), 3, null);
        }
    }
}
