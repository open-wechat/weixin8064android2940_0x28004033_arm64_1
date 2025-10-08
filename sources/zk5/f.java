package zk5;

/* loaded from: classes12.dex */
public final class f extends kotlinx.coroutines.i {

    /* renamed from: d */
    public final s0 f445947d;

    /* renamed from: e */
    public final /* synthetic */ k f445948e;

    public f(k kVar, s0 s0Var) {
        this.f445948e = kVar;
        this.f445947d = s0Var;
    }

    @Override // kotlinx.coroutines.o
    public void a(Throwable th6) {
        if (this.f445947d.q()) {
            this.f445948e.getClass();
        }
    }

    @Override // di5.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Throwable) obj);
        return oh5.f0.f319900a;
    }

    public String toString() {
        return "RemoveReceiveOnCancel[" + this.f445947d + ']';
    }
}
