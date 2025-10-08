package y64;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import fn2.m0;

/* loaded from: classes14.dex */
public class i implements ITPPlayerListener.IOnPreparedListener, ITPPlayerListener.IOnVideoSizeChangedListener, ITPPlayerListener.IOnInfoListener, ITPPlayerListener.IOnStateChangeListener, ITPPlayerListener.IOnCompletionListener, ITPPlayerListener.IOnErrorListener, ITPPlayerListener.IOnSeekCompleteListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f432435d;

    public i(v vVar) {
        this.f432435d = vVar;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnCompletionListener
    public void onCompletion(ITPPlayer iTPPlayer) {
        v vVar = this.f432435d;
        m2.j(vVar.f432459b, "onCompletion", null);
        di5.l lVar = vVar.f432478u;
        if (lVar != null) {
            lVar.invoke(vVar);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnErrorListener
    public void onError(ITPPlayer iTPPlayer, int i16, int i17, long j16, long j17) {
        b74.r rVar;
        v vVar = this.f432435d;
        m2.j(vVar.f432459b, "onError errorType:" + i16 + " errorCode:" + i17 + ' ' + vVar.w(), null);
        x64.a aVar = vVar.M;
        aVar.f421133j = i16;
        aVar.f421134k = i17;
        vVar.r();
        dm.n nVar = vVar.f432464g;
        v.q(vVar, nVar instanceof q64.b ? (q64.b) nVar : null, false, 2, null);
        dm.n nVar2 = vVar.f432464g;
        q64.b bVar = nVar2 instanceof q64.b ? (q64.b) nVar2 : null;
        if (bVar == null || (rVar = vVar.f432471n) == null) {
            return;
        }
        ((m0) rVar).t(new b74.m(bVar.U1, i17, SystemClock.uptimeMillis()));
    }

    public void onInfo(ITPPlayer iTPPlayer, int i16, long j16, long j17, Object obj) {
        b74.r rVar;
        q64.b bVar;
        di5.l lVar;
        b74.r rVar2;
        v vVar = this.f432435d;
        if (i16 == 105) {
            dm.n nVar = vVar.f432464g;
            if (!(nVar instanceof q64.b) || (rVar = vVar.f432471n) == null) {
                return;
            }
            bVar = nVar instanceof q64.b ? (q64.b) nVar : null;
            ((m0) rVar).o(new b74.i(bVar != null ? bVar.U1 : 0L, SystemClock.uptimeMillis()));
            return;
        }
        if (i16 == 106) {
            vVar.U = true;
            x64.a aVar = vVar.M;
            long j18 = aVar.f421124a;
            boolean z16 = x8.f182599a;
            aVar.f421125b = SystemClock.elapsedRealtime() - j18;
            if (iTPPlayer != null && (lVar = vVar.f432477t) != null) {
                lVar.invoke(iTPPlayer);
            }
            dm.n nVar2 = vVar.f432464g;
            if (nVar2 instanceof q64.b) {
                b74.r rVar3 = vVar.f432471n;
                if (rVar3 != null) {
                    q64.b bVar2 = nVar2 instanceof q64.b ? (q64.b) nVar2 : null;
                    long j19 = bVar2 != null ? bVar2.U1 : 0L;
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    int i17 = vVar.f432472o;
                    c cVar = vVar.f432460c;
                    ((m0) rVar3).p(new b74.j(j19, jUptimeMillis, i17, cVar != null ? ((f0) cVar).f432413h : 0L));
                }
                b74.r rVar4 = vVar.f432471n;
                if (rVar4 != null) {
                    dm.n nVar3 = vVar.f432464g;
                    bVar = nVar3 instanceof q64.b ? (q64.b) nVar3 : null;
                    long j26 = bVar != null ? bVar.U1 : 0L;
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    int i18 = vVar.f432472o;
                    c cVar2 = vVar.f432460c;
                    ((m0) rVar4).q(new b74.j(j26, jUptimeMillis2, i18, cVar2 != null ? ((f0) cVar2).f432413h : 0L));
                    return;
                }
                return;
            }
            return;
        }
        if (i16 == 151) {
            dm.n nVar4 = vVar.f432464g;
            if (!(nVar4 instanceof q64.b) || (rVar2 = vVar.f432471n) == null) {
                return;
            }
            bVar = nVar4 instanceof q64.b ? (q64.b) nVar4 : null;
            ((m0) rVar2).y(new b74.b(bVar != null ? bVar.U1 : 0L, SystemClock.uptimeMillis()));
            return;
        }
        if (i16 == 204) {
            m2.j(vVar.f432459b, "onInfo#videoDecodeType:" + j16, null);
            vVar.f432472o = (int) j16;
            return;
        }
        if (i16 != 200) {
            if (i16 != 201) {
                return;
            }
            di5.l lVar2 = vVar.f432480w;
            if (lVar2 != null) {
                lVar2.invoke(vVar);
            }
            x64.a aVar2 = vVar.M;
            long j27 = aVar2.f421129f;
            if (j27 > 0) {
                aVar2.f421127d++;
                long j28 = aVar2.f421128e;
                boolean z17 = x8.f182599a;
                aVar2.f421128e = j28 + (SystemClock.elapsedRealtime() - j27);
            }
            aVar2.f421129f = 0L;
            dm.n nVar5 = vVar.f432464g;
            v.q(vVar, nVar5 instanceof q64.b ? (q64.b) nVar5 : null, false, 2, null);
            return;
        }
        di5.l lVar3 = vVar.f432479v;
        if (lVar3 != null) {
            lVar3.invoke(vVar);
        }
        x64.a aVar3 = vVar.M;
        aVar3.getClass();
        boolean z18 = x8.f182599a;
        aVar3.f421129f = SystemClock.elapsedRealtime();
        dm.n nVar6 = vVar.f432464g;
        q64.b bVar3 = nVar6 instanceof q64.b ? (q64.b) nVar6 : null;
        if (bVar3 == null) {
            vVar.getClass();
            return;
        }
        Runnable runnable = vVar.S;
        q3 q3Var = vVar.R;
        if (runnable != null) {
            q3Var.removeCallbacks(runnable);
            vVar.S = null;
        }
        l lVar4 = new l(vVar, bVar3, bVar3);
        vVar.S = lVar4;
        q3Var.postDelayed(lVar4, (!vVar.U || vVar.T) ? 1000L : 500L);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnPreparedListener
    public void onPrepared(ITPPlayer iTPPlayer) {
        b74.r rVar;
        v vVar = this.f432435d;
        m2.j(vVar.f432459b, "onPrepared", null);
        long j16 = vVar.Q;
        if (j16 > 0) {
            if (j16 < (iTPPlayer != null ? iTPPlayer.getDurationMs() : 0L) - 1000) {
                b.g(vVar, (int) vVar.Q, true, null, 4, null);
                m2.j(vVar.f432459b, "seek to play " + vVar.Q + ' ' + vVar.w(), null);
                vVar.Q = -1L;
            }
        }
        dm.n nVar = vVar.f432464g;
        boolean z16 = nVar instanceof q64.b;
        if (z16 && (rVar = vVar.f432471n) != null) {
            q64.b bVar = z16 ? (q64.b) nVar : null;
            long j17 = bVar != null ? bVar.U1 : 0L;
            c cVar = vVar.f432460c;
            ((m0) rVar).w(new b74.p(j17, cVar != null ? ((f0) cVar).f432413h : 0L, SystemClock.uptimeMillis()));
        }
        if (vVar.f432469l) {
            vVar.x(0);
        }
        di5.l lVar = vVar.f432475r;
        if (lVar != null) {
            lVar.invoke(iTPPlayer);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnSeekCompleteListener
    public void onSeekComplete(ITPPlayer iTPPlayer) {
        v vVar = this.f432435d;
        m2.j(vVar.f432459b, "onSeekComplete", null);
        di5.l lVar = vVar.f432457J;
        if (lVar != null) {
            lVar.invoke(iTPPlayer);
        }
        vVar.f432457J = null;
        di5.a aVar = vVar.K;
        if (aVar != null) {
            aVar.invoke();
        }
        vVar.T = false;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnStateChangeListener
    public void onStateChange(int i16, int i17) {
        g0 g0Var;
        b74.r rVar;
        g0 g0Var2;
        b74.r rVar2;
        m2.j(this.f432435d.f432459b, "onStateChange() preState:" + i16 + " curState:" + i17 + ' ' + this.f432435d.w(), null);
        this.f432435d.f432462e = i17;
        if (i17 == 1 || i17 == 9) {
            m2.j(this.f432435d.f432459b, "onStateChange() player stop or idle " + this.f432435d.w(), null);
            d74.w wVar = this.f432435d.f432467j;
            if (wVar != null) {
                ((e74.d) wVar).a();
            }
            this.f432435d.f432467j = null;
        }
        if (i17 == 5) {
            v vVar = this.f432435d;
            vVar.getClass();
            ah0.v.V(new m(vVar));
            v vVar2 = this.f432435d;
            dm.n nVar = vVar2.f432464g;
            boolean z16 = nVar instanceof q64.b;
            if (z16 && (rVar2 = vVar2.f432471n) != null) {
                q64.b bVar = z16 ? (q64.b) nVar : null;
                ((m0) rVar2).z(new b74.b(bVar != null ? bVar.U1 : 0L, SystemClock.uptimeMillis()));
            }
            v vVar3 = this.f432435d;
            if (vVar3.f432461d != null && (g0Var2 = vVar3.f432482y) != null) {
                ((i22.c0) g0Var2).f266303a.f4();
            }
        }
        if (i17 == 6) {
            v vVar4 = this.f432435d;
            dm.n nVar2 = vVar4.f432464g;
            boolean z17 = nVar2 instanceof q64.b;
            if (z17 && (rVar = vVar4.f432471n) != null) {
                q64.b bVar2 = z17 ? (q64.b) nVar2 : null;
                ((m0) rVar).s(new b74.l(bVar2 != null ? bVar2.U1 : 0L, SystemClock.uptimeMillis(), null));
            }
            v vVar5 = this.f432435d;
            if (vVar5.f432461d != null && (g0Var = vVar5.f432482y) != null) {
                ((i22.c0) g0Var).f266303a.f4();
            }
        }
        if (this.f432435d.s()) {
            this.f432435d.N();
        } else {
            this.f432435d.R();
        }
        v vVar6 = this.f432435d;
        di5.p pVar = vVar6.L;
        if (pVar != null) {
            pVar.invoke(Integer.valueOf(vVar6.v(i16)), Integer.valueOf(this.f432435d.v(i17)));
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnVideoSizeChangedListener
    public void onVideoSizeChanged(ITPPlayer iTPPlayer, long j16, long j17) {
        di5.p pVar = this.f432435d.f432476s;
        if (pVar != null) {
            pVar.invoke(Long.valueOf(j16), Long.valueOf(j17));
        }
    }
}
