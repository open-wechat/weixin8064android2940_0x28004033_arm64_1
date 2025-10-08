package y92;

/* loaded from: classes3.dex */
public final class o1 implements ab2.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r1 f433127a;

    public o1(r1 r1Var) {
        this.f433127a = r1Var;
    }

    @Override // ab2.b
    public kotlinx.coroutines.x0 a() {
        return this.f433127a.f433173c.a();
    }

    @Override // ab2.b
    public int b() {
        l92.h hVar;
        l92.a aVar = this.f433127a.f433174d;
        if (aVar == null || (hVar = aVar.f296807b) == null) {
            return 0;
        }
        return hVar.f296835e;
    }
}
