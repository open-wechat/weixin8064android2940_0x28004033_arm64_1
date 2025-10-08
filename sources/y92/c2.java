package y92;

/* loaded from: classes3.dex */
public final class c2 implements ab2.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f2 f432986a;

    public c2(f2 f2Var) {
        this.f432986a = f2Var;
    }

    @Override // ab2.b
    public kotlinx.coroutines.x0 a() {
        return this.f432986a.f433014c.a();
    }

    @Override // ab2.b
    public int b() {
        l92.h hVar;
        l92.a aVar = this.f432986a.f433015d;
        if (aVar == null || (hVar = aVar.f296807b) == null) {
            return 0;
        }
        return hVar.f296835e;
    }
}
