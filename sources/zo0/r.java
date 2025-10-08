package zo0;

import android.content.res.Resources;
import ph5.n0;

/* loaded from: classes12.dex */
public final class r implements uq0.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f446485a;

    public r(t tVar) {
        this.f446485a = tVar;
    }

    @Override // uq0.m
    public void a(int i16) throws Resources.NotFoundException {
        t tVar;
        t tVar2 = this.f446485a;
        dq0.c cVar = (dq0.c) n0.Y(tVar2.f446492y0, i16);
        if (cVar != null) {
            e eVar = cVar.f215426b;
            tVar2.f446490q1 = eVar;
            f fVar = tVar2.f446489p1;
            if (fVar != null) {
                int iOrdinal = eVar.ordinal();
                i0 i0Var = ((h0) fVar).f446473a;
                if (iOrdinal == 0) {
                    t tVar3 = (t) i0Var.f65158w;
                    if (tVar3 != null) {
                        tVar3.O();
                    }
                } else if (iOrdinal == 1 && (tVar = (t) i0Var.f65158w) != null) {
                    tVar.P();
                }
            }
            if (tVar2.getViewPager().getCurrentItem() != i16) {
                tVar2.getViewPager().setCurrentItem(i16, false);
            }
        }
    }

    @Override // uq0.m
    public void b(int i16) {
    }
}
