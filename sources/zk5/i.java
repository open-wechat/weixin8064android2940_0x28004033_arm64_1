package zk5;

/* loaded from: classes12.dex */
public final class i implements kotlinx.coroutines.selects.g {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f445951d;

    public i(k kVar) {
        this.f445951d = kVar;
    }

    @Override // kotlinx.coroutines.selects.g
    public void m(kotlinx.coroutines.selects.h hVar, di5.p pVar) {
        k kVar = this.f445951d;
        kVar.getClass();
        while (true) {
            kotlinx.coroutines.selects.f fVar = (kotlinx.coroutines.selects.f) hVar;
            if (fVar.y()) {
                return;
            }
            if (kVar.A()) {
                e eVar = new e(kVar, fVar, pVar, 1);
                boolean zX = kVar.x(eVar);
                if (zX) {
                    fVar.u(eVar);
                }
                if (zX) {
                    return;
                }
            } else {
                Object objE = kVar.E(fVar);
                if (objE == kotlinx.coroutines.selects.i.f293285b) {
                    return;
                }
                if (objE != l.f445967d && objE != kotlinx.coroutines.internal.c.f293135b) {
                    boolean z16 = objE instanceof e0;
                    if (!z16) {
                        if (z16) {
                            objE = new a0(((e0) objE).f445946g);
                        }
                        bl5.a.a(pVar, new c0(objE), fVar);
                    } else if (fVar.B()) {
                        bl5.a.a(pVar, new c0(new a0(((e0) objE).f445946g)), fVar);
                    }
                }
            }
        }
    }
}
