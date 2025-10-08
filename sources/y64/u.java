package y64;

import android.os.SystemClock;
import fn2.m0;

/* loaded from: classes14.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f432454d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar) {
        super(0);
        this.f432454d = vVar;
    }

    @Override // di5.a
    public Object invoke() {
        v vVar = this.f432454d;
        if (vVar.f432464g instanceof q64.b) {
            c cVar = vVar.f432460c;
            long currentPositionMs = cVar != null ? ((f0) cVar).getCurrentPositionMs() : 0L;
            c cVar2 = vVar.f432460c;
            long playerBufferedDurationMs = cVar2 != null ? ((f0) cVar2).getPlayerBufferedDurationMs() : 0L;
            c cVar3 = vVar.f432460c;
            long currentPositionMs2 = playerBufferedDurationMs - (cVar3 != null ? ((f0) cVar3).getCurrentPositionMs() : 0L);
            c cVar4 = vVar.f432460c;
            long durationMs = cVar4 != null ? ((f0) cVar4).getDurationMs() : 0L;
            b74.r rVar = vVar.f432471n;
            if (rVar != null) {
                dm.n nVar = vVar.f432464g;
                q64.b bVar = nVar instanceof q64.b ? (q64.b) nVar : null;
                long j16 = 1000;
                ((m0) rVar).u(new b74.q(bVar != null ? bVar.U1 : 0L, currentPositionMs / j16, durationMs / j16, currentPositionMs2, SystemClock.uptimeMillis()));
            }
        }
        return oh5.f0.f319900a;
    }
}
