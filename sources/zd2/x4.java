package zd2;

/* loaded from: classes3.dex */
public final class x4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a5 f444330d;

    public x4(a5 a5Var) {
        this.f444330d = a5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a5 a5Var = this.f444330d;
        synchronized (a5Var) {
            a5Var.f443575m.clear();
        }
    }
}
