package y94;

/* loaded from: classes14.dex */
public class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k94.j f433311d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0 f433312e;

    public k0(l0 l0Var, k94.j jVar) {
        this.f433312e = l0Var;
        this.f433311d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        c1 c1Var = this.f433312e.f433314d.f165174p;
        k94.j jVar = this.f433311d;
        x94.m mVarA = c1Var.A(jVar.f287870g);
        if (mVarA == null || !(mVarA instanceof d0)) {
            return;
        }
        ((c0) mVarA.h().getControlBar()).E(jVar.f287870g);
    }
}
