package zc;

/* loaded from: classes6.dex */
public class i0 implements ad.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f443402a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ vc.g f443403b;

    public i0(l0 l0Var, c cVar, vc.g gVar) {
        this.f443402a = cVar;
        this.f443403b = gVar;
    }

    @Override // ad.e
    public void a(ad.d dVar) {
        ad.d dVar2 = ad.d.PASS;
        vc.g gVar = this.f443403b;
        if (dVar != dVar2) {
            gVar.a("system:access_denied", null);
            return;
        }
        c cVar = this.f443402a;
        b bVar = new b(cVar);
        bVar.f443391a = cVar.f443393d;
        bVar.f443392b = gVar;
        cVar.a(bVar);
    }
}
