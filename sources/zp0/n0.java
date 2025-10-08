package zp0;

import com.tencent.maas.moviecomposing.segments.MovieTitleSegment;
import js0.m7;
import js0.v4;
import js0.w4;
import rq0.la;

/* loaded from: classes6.dex */
public final class n0 implements cq0.d {

    /* renamed from: a */
    public final /* synthetic */ v0 f446611a;

    public n0(v0 v0Var) {
        this.f446611a = v0Var;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.a
    public void a(qo0.a operation) {
        pq0.a0 a0Var;
        dq0.f currentPage;
        MovieTitleSegment movieTitleSegmentE4;
        kotlin.jvm.internal.o.g(operation, "operation");
        int iOrdinal = operation.ordinal();
        v0 v0Var = this.f446611a;
        if (iOrdinal == 1) {
            pq0.a0 a0Var2 = v0Var.L3().f348262w;
            if (a0Var2 == null) {
                return;
            }
            pq0.r rVarN = a0Var2.n();
            if ((rVarN != null ? rVarN.f329849c : null) == bg.m.Caption) {
                pq0.r rVarN2 = a0Var2.n();
                if ((rVarN2 != null ? rVarN2.f329851e : null) != lq0.b.f299245e || (a0Var = v0Var.L3().f348262w) == null) {
                    return;
                }
                pq0.r rVarN3 = a0Var.n();
                pq0.b bVar = rVarN3 instanceof pq0.b ? (pq0.b) rVarN3 : null;
                if (bVar == null) {
                    return;
                }
                if (a0Var.G(bVar.f329848b, false, lq0.e.f299255d)) {
                    v0Var.B3().e4(bVar.f329849c);
                }
                pq0.i0.m(a0Var);
                kotlinx.coroutines.l.d(v0Var.getMainScope(), null, null, new l(v0Var, null), 3, null);
            }
            return;
        }
        switch (iOrdinal) {
            case 14:
                g gVar = (g) v0Var.f65158w;
                currentPage = gVar != null ? gVar.getCurrentPage() : null;
                if ((currentPage != null ? h.f446581b[currentPage.ordinal()] : -1) == 4) {
                    v0.p4(v0Var, null, kq0.b.f293550n, null, 5, null);
                    break;
                }
                break;
            case 15:
                g gVar2 = (g) v0Var.f65158w;
                dq0.f currentPage2 = gVar2 != null ? gVar2.getCurrentPage() : null;
                int i16 = currentPage2 != null ? h.f446581b[currentPage2.ordinal()] : -1;
                if (i16 == 1) {
                    if (v0Var.L3().e4() != null) {
                        v0.r4(v0Var, zo0.e.f446466f, null, 2, null);
                        break;
                    }
                } else if (i16 == 2) {
                    v0.q4(v0Var, zo0.e.f446466f, null, 2, null);
                    break;
                } else if (i16 == 4) {
                    v0.p4(v0Var, zo0.e.f446466f, kq0.b.f293550n, null, 4, null);
                    break;
                }
                break;
            case 16:
                g gVar3 = (g) v0Var.f65158w;
                currentPage = gVar3 != null ? gVar3.getCurrentPage() : null;
                if ((currentPage != null ? h.f446581b[currentPage.ordinal()] : -1) == 1 && (movieTitleSegmentE4 = v0Var.L3().e4()) != null) {
                    oh5.g gVar4 = v0Var.E;
                    if (!((uo0.f0) ((oh5.n) gVar4).getValue()).R3()) {
                        com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k.d4(v0Var, (uo0.f0) ((oh5.n) gVar4).getValue(), ph5.c1.h(new oh5.l("key_dest_segment_id", movieTitleSegmentE4.f29972a)), null, null, new h0(v0Var, movieTitleSegmentE4), 12, null);
                        break;
                    }
                }
                break;
        }
    }

    public void b(boolean z16) {
        v0 v0Var = this.f446611a;
        if (z16) {
            m7 m7Var = (m7) v0Var.E3().O3();
            kotlinx.coroutines.l.d(m7Var.ga(), null, null, new v4(m7Var, null), 3, null);
        } else {
            m7 m7Var2 = (m7) v0Var.E3().O3();
            kotlinx.coroutines.l.d(m7Var2.ga(), null, null, new w4(m7Var2, null), 3, null);
        }
        ((la) ((oh5.n) v0Var.f8220t).getValue()).cancel();
        ((ho0.o0) ((oh5.n) v0Var.M).getValue()).b(v0Var.L3().U3());
    }
}
