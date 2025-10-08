package y64;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import bv4.n0;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.feature.performance.p4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.pigeon.flutter_thumb_player.FlutterTPPlayFeedbackInfo;
import com.tencent.thumbplayer.api.TPAudioAttributes;
import com.tencent.thumbplayer.api.TPOptionalParam;
import com.tencent.thumbplayer.api.TPVideoInfo;
import com.tencent.thumbplayer.api.proxy.TPDownloadParamData;
import dz0.w6;
import fn2.m0;
import java.util.concurrent.atomic.AtomicBoolean;
import pp2.f5;
import rd5.t0;
import rd5.u0;
import sf2.d3;

/* loaded from: classes14.dex */
public class v implements b {

    /* renamed from: a0 */
    public static final f f432455a0 = new f(null);

    /* renamed from: b0 */
    public static final oh5.g f432456b0 = oh5.h.b(oh5.i.f319903d, e.f432404d);
    public long A;
    public boolean B;
    public de5.c C;
    public long D;
    public long E;
    public boolean F;
    public int G;
    public boolean H;
    public boolean I;

    /* renamed from: J */
    public di5.l f432457J;
    public di5.a K;
    public di5.p L;
    public final x64.a M;
    public boolean N;
    public long O;
    public boolean P;
    public long Q;
    public final q3 R;
    public Runnable S;
    public boolean T;
    public boolean U;
    public long V;
    public long W;
    public final int X;
    public final int Y;
    public de5.c Z;

    /* renamed from: a */
    public final Context f432458a;

    /* renamed from: b */
    public final String f432459b;

    /* renamed from: c */
    public c f432460c;

    /* renamed from: d */
    public r64.a f432461d;

    /* renamed from: e */
    public volatile int f432462e;

    /* renamed from: f */
    public h f432463f;

    /* renamed from: g */
    public dm.n f432464g;

    /* renamed from: h */
    public boolean f432465h;

    /* renamed from: i */
    public final AtomicBoolean f432466i;

    /* renamed from: j */
    public d74.w f432467j;

    /* renamed from: k */
    public boolean f432468k;

    /* renamed from: l */
    public boolean f432469l;

    /* renamed from: m */
    public float f432470m;

    /* renamed from: n */
    public b74.r f432471n;

    /* renamed from: o */
    public int f432472o;

    /* renamed from: p */
    public di5.l f432473p;

    /* renamed from: q */
    public di5.l f432474q;

    /* renamed from: r */
    public di5.l f432475r;

    /* renamed from: s */
    public di5.p f432476s;

    /* renamed from: t */
    public di5.l f432477t;

    /* renamed from: u */
    public di5.l f432478u;

    /* renamed from: v */
    public di5.l f432479v;

    /* renamed from: w */
    public di5.l f432480w;

    /* renamed from: x */
    public di5.q f432481x;

    /* renamed from: y */
    public g0 f432482y;

    /* renamed from: z */
    public volatile d74.v f432483z;

    public v(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f432458a = context;
        this.f432459b = "MicroMsg.TP.MMCdnTPPlayer@" + hashCode();
        this.f432466i = new AtomicBoolean(true);
        this.f432470m = 1.0f;
        this.A = 200L;
        this.D = -1L;
        this.E = -1L;
        this.G = 3;
        this.M = new x64.a();
        i iVarM = m();
        f0 f0Var = new f0(context, null);
        this.f432460c = f0Var;
        f0Var.setOnErrorListener(iVarM);
        c cVar = this.f432460c;
        if (cVar != null) {
            ((f0) cVar).setOnPreparedListener(iVarM);
        }
        c cVar2 = this.f432460c;
        if (cVar2 != null) {
            ((f0) cVar2).setOnVideoSizeChangedListener(iVarM);
        }
        c cVar3 = this.f432460c;
        if (cVar3 != null) {
            ((f0) cVar3).f432422q = iVarM;
        }
        if (cVar3 != null) {
            ((f0) cVar3).setOnInfoListener(iVarM);
        }
        c cVar4 = this.f432460c;
        if (cVar4 != null) {
            ((f0) cVar4).setOnCompletionListener(iVarM);
        }
        c cVar5 = this.f432460c;
        if (cVar5 != null) {
            ((f0) cVar5).setOnSeekCompleteListener(iVarM);
        }
        this.P = true;
        this.Q = -1L;
        this.R = new q3(Looper.getMainLooper());
        this.X = 5000;
        this.Y = 3;
    }

    public static final void j(v vVar) {
        dm.n nVar = vVar.f432464g;
        q64.b bVar = nVar instanceof q64.b ? (q64.b) nVar : null;
        if (bVar != null) {
            f5 f5Var = (f5) n0.c(f5.class);
            long j16 = bVar.U1;
            String str = bVar.field_mediaId;
            String str2 = str == null ? "" : str;
            String str3 = str == null ? "" : str;
            String str4 = bVar.W1;
            String str5 = str4 == null ? "" : str4;
            int i16 = bVar.field_requestVideoFormat;
            String str6 = bVar.V1;
            long j17 = bVar.f333497g2;
            long j18 = bVar.f333498h2;
            ((w6) f5Var).Hg(j16, str2, str3, str5, i16, str6, 0, j17, j18, j17 >= j18 ? 3 : 0, ((int) bVar.f333491a2) / 1000, bVar.X1, bVar.P1, bVar.f333496f2);
        }
    }

    public static void q(v vVar, q64.b bVar, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleOnBufferingEnd");
        }
        if (bVar == null) {
            vVar.getClass();
            return;
        }
        Runnable runnable = vVar.S;
        if (runnable != null) {
            vVar.R.removeCallbacks(runnable);
            vVar.S = null;
        }
        b74.r rVar = vVar.f432471n;
        if (rVar != null) {
            ((m0) rVar).D(new b74.b(bVar.U1, SystemClock.uptimeMillis()));
        }
        ((t0) t0.f344539d).j(new j(bVar), 20L);
    }

    public void A(boolean z16) {
        this.F = z16;
        c cVar = this.f432460c;
        if (cVar != null) {
            ((f0) cVar).setLoopback(z16);
        }
    }

    public void B(r64.a mediaInfo) {
        kotlin.jvm.internal.o.g(mediaInfo, "mediaInfo");
        this.f432461d = mediaInfo;
        h hVar = this.f432463f;
        if (!kotlin.jvm.internal.o.b(hVar != null ? hVar.f432426d : null, mediaInfo.f342883s)) {
            String mediaId = mediaInfo.f342883s;
            kotlin.jvm.internal.o.f(mediaId, "mediaId");
            String path = mediaInfo.f342884t;
            kotlin.jvm.internal.o.f(path, "path");
            this.f432463f = new h(this, mediaId, path);
        }
        StringBuilder sb6 = new StringBuilder("setMediaInfo, resourceLoader:");
        h hVar2 = this.f432463f;
        sb6.append(hVar2 != null ? hVar2.hashCode() : 0);
        sb6.append(", isLocal:");
        r64.a aVar = this.f432461d;
        sb6.append(aVar != null ? Boolean.valueOf(aVar.f342869e) : null);
        m2.j(this.f432459b, sb6.toString(), null);
    }

    public void C(boolean z16) {
        c cVar = this.f432460c;
        if (cVar != null) {
            ((f0) cVar).setOutputMute(z16);
        }
    }

    public void D(di5.q qVar) {
        this.f432481x = qVar;
        if (this.M.f421134k != 1000) {
            r();
        }
    }

    public final void E(di5.l lVar) {
        this.f432477t = lVar;
        if (this.M.f421125b > 0) {
            if (lVar != null) {
                lVar.invoke(this.f432460c);
            }
            E(null);
        }
    }

    public void F(di5.l lVar) {
        this.f432473p = lVar;
        if (!s() || lVar == null) {
            return;
        }
        ah0.v.V(new m(this));
    }

    public void G(di5.l lVar) {
        this.f432475r = lVar;
        if (!t() || lVar == null) {
            return;
        }
        c cVar = this.f432460c;
        di5.l lVar2 = this.f432475r;
        if (lVar2 != null) {
            lVar2.invoke(cVar);
        }
    }

    public void H(long j16, long j17) {
        m2.j(this.f432459b, "setPlayRange: " + j16 + " - " + j17, null);
        this.D = j16;
        this.E = j17;
        l();
        k();
    }

    public void I(d74.v vVar, long j16) {
        this.f432483z = vVar;
        if (j16 < 0) {
            m2.s(this.f432459b, "setProgressListener: invalid interval " + j16, null);
        } else {
            this.A = j16;
        }
        l();
    }

    public void J(Surface surface, boolean z16) {
        StringBuilder sb6 = new StringBuilder("setSurface() surface:");
        sb6.append(surface != null ? Integer.valueOf(surface.hashCode()) : null);
        sb6.append(' ');
        sb6.append(w());
        m2.j(this.f432459b, sb6.toString(), null);
        c cVar = this.f432460c;
        if (cVar != null) {
            ((f0) cVar).setSurface(surface);
        }
        if (z16) {
            x(1);
        }
    }

    public void K(float f16) {
        m2.j(this.f432459b, "setVolume: " + f16, null);
        c cVar = this.f432460c;
        if (cVar != null) {
            ((f0) cVar).setAudioGainRatio(f16);
        }
    }

    public void L() {
        boolean z16 = this.f432465h;
        String str = this.f432459b;
        if (z16) {
            m2.j(str, "startCdnDownload() already start cdn " + w(), null);
            return;
        }
        h hVar = this.f432463f;
        r64.a aVar = this.f432461d;
        if (hVar == null || aVar == null) {
            return;
        }
        if (hVar.f432429g || aVar.f342869e || this.I) {
            m2.j(str, "local file or complete or fromExternResourceLoader", null);
            return;
        }
        m2.j(str, "startCdnDownload", null);
        s64.r rVarGa = ((na0.z) n0.c(na0.z.class)).ga();
        String str2 = aVar.f342883s;
        if (str2 == null) {
            str2 = "";
        }
        rVarGa.g(str2, new o(this), new p(this, rVarGa, aVar));
        this.f432465h = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void M() {
        /*
            r9 = this;
            de5.c r0 = r9.Z
            if (r0 == 0) goto L5
            return
        L5:
            java.lang.String r0 = r9.f432459b
            java.lang.String r1 = "startCheckCdn"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            y64.h r0 = r9.f432463f
            r1 = 0
            if (r0 == 0) goto L19
            boolean r0 = r0.f432429g
            r3 = 1
            if (r0 != r3) goto L19
            goto L1a
        L19:
            r3 = r1
        L1a:
            if (r3 == 0) goto L25
            java.lang.String r0 = r9.f432459b
            java.lang.String r1 = "startCheckCdn but isAllComplete"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            return
        L25:
            y64.q r4 = new y64.q
            r4.<init>(r9)
            de5.c r0 = r9.Z
            if (r0 == 0) goto L31
            r0.cancel(r1)
        L31:
            rd5.u0 r0 = rd5.t0.f344539d
            r5 = 1000(0x3e8, double:4.94E-321)
            r7 = 1000(0x3e8, double:4.94E-321)
            r3 = r0
            rd5.t0 r3 = (rd5.t0) r3
            de5.c r0 = r3.d(r4, r5, r7)
            r9.Z = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y64.v.M():void");
    }

    public final void N() {
        m2.j(this.f432459b, "startProgressTimer " + w(), null);
        kotlin.jvm.internal.g0 g0Var = new kotlin.jvm.internal.g0();
        g0Var.f292780d = -1L;
        kotlin.jvm.internal.g0 g0Var2 = new kotlin.jvm.internal.g0();
        g0Var2.f292780d = -1L;
        r rVar = new r(g0Var2, this, g0Var);
        de5.c cVar = this.C;
        if (cVar != null) {
            cVar.cancel(false);
        }
        u0 u0Var = t0.f344539d;
        long j16 = this.A;
        this.C = ((t0) u0Var).d(rVar, j16, j16);
    }

    public void O() {
        m2.j(this.f432459b, "startToPlay: currentPlayState=" + this.f432462e, null);
        M();
        if (!u()) {
            ((p4) f.a(f432455a0)).b(this);
            this.f432469l = true;
            b.e(this, null, 1, null);
            return;
        }
        m2.j(this.f432459b, "already start " + w(), null);
        x(3);
        if (s()) {
            ah0.v.V(new m(this));
        }
    }

    public void P() {
        m2.j(this.f432459b, "stopAsync() " + w(), null);
        x64.a aVar = this.M;
        long j16 = aVar.f421124a;
        boolean z16 = x8.f182599a;
        aVar.f421126c = SystemClock.elapsedRealtime() - j16;
        ah0.v.N("TP.Player", new s(this));
    }

    public final void Q() {
        if (this.Z != null) {
            m2.j(this.f432459b, "stopCheckCdn", null);
            de5.c cVar = this.Z;
            if (cVar != null) {
                cVar.cancel(false);
            }
            this.Z = null;
        }
    }

    public void R() {
        m2.j(this.f432459b, "stopProgressTimer " + w(), null);
        ah0.v.V(new u(this));
        de5.c cVar = this.C;
        if (cVar != null) {
            cVar.cancel(false);
        }
        this.C = null;
    }

    public final void S(boolean z16) {
        m2.j(this.f432459b, "updateIsReaStartDownloader() isReaStartDownloader:" + z16, null);
        this.f432466i.set(z16);
    }

    @Override // y64.b
    public void a(di5.a finish) {
        kotlin.jvm.internal.o.g(finish, "finish");
        boolean z16 = this.f432465h;
        String str = this.f432459b;
        if (!z16) {
            m2.j(str, "stopCdnDownload() not start cdn " + w(), null);
            finish.invoke();
            return;
        }
        m2.j(str, "stopCdnDownload", null);
        s64.r rVarGa = ((na0.z) n0.c(na0.z.class)).ga();
        r64.a aVar = this.f432461d;
        String str2 = aVar != null ? aVar.f342883s : null;
        if (str2 == null) {
            str2 = "";
        }
        rVarGa.j(str2, new t(this, finish));
        this.f432465h = false;
        h hVar = this.f432463f;
        if (hVar != null) {
            hVar.f432430h = false;
        }
    }

    @Override // y64.b
    public void c(boolean z16, boolean z17) {
        c cVar;
        m2.j(this.f432459b, "pause: currentPlayState=" + this.f432462e + ", " + w() + ", " + z16 + ", " + z17, null);
        ((p4) f.a(f432455a0)).a(this);
        this.f432469l = false;
        if (u() && s()) {
            c cVar2 = this.f432460c;
            if (cVar2 != null) {
                ((f0) cVar2).pause();
            }
            if (z16 && (cVar = this.f432460c) != null) {
                ((f0) cVar).pauseDownload();
            }
            if (!this.f432468k) {
                dm.n nVar = this.f432464g;
                q(this, nVar instanceof q64.b ? (q64.b) nVar : null, false, 2, null);
            }
        }
        Q();
        if (z16) {
            if (!this.I) {
                r64.a aVar = this.f432461d;
                if ((aVar == null || aVar.f342869e) ? false : true) {
                    b.i(this, null, 1, null);
                    return;
                }
            }
            this.f432465h = false;
        }
    }

    @Override // y64.b
    public void d(String str) {
        String str2 = this.f432459b;
        try {
            h hVar = this.f432463f;
            r64.a aVar = this.f432461d;
            if (hVar == null || aVar == null) {
                return;
            }
            String strI = com.tencent.mm.vfs.w6.i(aVar.f342884t, false);
            m2.j(str2, "startToPlay(), cache file:" + strI + ", isLocal:" + aVar.f342869e + ", isExists:" + com.tencent.mm.vfs.w6.k(strI) + ' ' + w(), null);
            int i16 = this.G;
            int i17 = j9.d0.f278579a;
            int i18 = 4;
            int i19 = i16 != 0 ? i16 != 1 ? i16 != 2 ? i16 != 4 ? i16 != 5 ? i16 != 8 ? 1 : 3 : 5 : 4 : 6 : 13 : 2;
            if (i16 == 0) {
                i18 = 1;
            } else if (i16 != 1 && i16 != 2 && i16 != 4 && i16 != 5 && i16 != 8) {
                i18 = 2;
            }
            TPAudioAttributes tPAudioAttributesBuild = new TPAudioAttributes.Builder().setUsage(i19).setContentType(i18).setFlag(256).build();
            if (aVar.f342869e || hVar.f432429g) {
                c cVar = this.f432460c;
                if (cVar != null) {
                    String mediaId = aVar.f342883s;
                    kotlin.jvm.internal.o.f(mediaId, "mediaId");
                    ((f0) cVar).f432414i = mediaId;
                }
                c cVar2 = this.f432460c;
                if (cVar2 != null) {
                    ((f0) cVar2).setPlayerOptionalParam(new TPOptionalParam().buildObject(414, tPAudioAttributesBuild));
                }
                c cVar3 = this.f432460c;
                if (cVar3 != null) {
                    ((f0) cVar3).setDataSource(strI);
                }
            } else {
                TPVideoInfo.Builder builder = new TPVideoInfo.Builder();
                builder.fileId(aVar.f342883s);
                if (str == null || wk5.n0.K(str)) {
                    builder.downloadParam(new TPDownloadParamData(11));
                } else {
                    c cVar4 = this.f432460c;
                    if (cVar4 != null) {
                        ((f0) cVar4).setPlayerOptionalParam(new TPOptionalParam().buildQueueString(453, new String[]{str}));
                    }
                    builder.downloadParam(new TPDownloadParamData(0));
                }
                c cVar5 = this.f432460c;
                if (cVar5 != null) {
                    String mediaId2 = aVar.f342883s;
                    kotlin.jvm.internal.o.f(mediaId2, "mediaId");
                    ((f0) cVar5).f432414i = mediaId2;
                }
                c cVar6 = this.f432460c;
                if (cVar6 != null) {
                    ((f0) cVar6).setPlayerOptionalParam(new TPOptionalParam().buildLong(102, 1000L).buildObject(414, tPAudioAttributesBuild));
                }
                c cVar7 = this.f432460c;
                if (cVar7 != null) {
                    ((f0) cVar7).setVideoInfo(builder.build());
                }
                c cVar8 = this.f432460c;
                if (cVar8 != null) {
                    ((f0) cVar8).setDataSource(aVar.f342885u);
                }
                if (str == null || wk5.n0.K(str)) {
                    L();
                } else {
                    c cVar9 = this.f432460c;
                    if (cVar9 != null) {
                        ((f0) cVar9).prepareAsync();
                    }
                }
            }
            y(1);
            x64.a aVar2 = this.M;
            aVar2.getClass();
            boolean z16 = x8.f182599a;
            aVar2.f421124a = SystemClock.elapsedRealtime();
        } catch (Exception e16) {
            m2.e(str2, "prepare media:" + this.f432461d + " fail:" + e16.getLocalizedMessage(), null);
            P();
            recycle();
        }
    }

    public final void k() {
        c cVar = this.f432460c;
        long currentPositionMs = cVar != null ? ((f0) cVar).getCurrentPositionMs() : 0L;
        long j16 = this.E;
        long j17 = this.D;
        if (0 <= j17 && j17 < j16) {
            c cVar2 = this.f432460c;
            if (currentPositionMs < Math.min(j16, (cVar2 != null ? ((f0) cVar2).getDurationMs() : 0L) - ((long) 34)) && j17 <= currentPositionMs) {
                return;
            }
            if (this.F) {
                c cVar3 = this.f432460c;
                if (cVar3 != null) {
                    ((f0) cVar3).seekTo((int) this.D, 3);
                    return;
                }
                return;
            }
            m2.j(this.f432459b, "checkPlayRange currentMs:" + currentPositionMs + " not in playRange:[" + this.D + ", " + this.E + ']', null);
            stop();
        }
    }

    public final void l() {
        long j16 = this.E;
        long j17 = this.D;
        boolean z16 = ((0L > j17 ? 1 : (0L == j17 ? 0 : -1)) <= 0 && (j17 > j16 ? 1 : (j17 == j16 ? 0 : -1)) < 0) || this.f432483z != null;
        if (z16 && !this.B) {
            this.B = true;
            if (s()) {
                N();
                return;
            }
            return;
        }
        if (z16) {
            return;
        }
        R();
        de5.c cVar = this.C;
        if (cVar != null) {
            cVar.cancel(false);
        }
        this.C = null;
        this.B = false;
    }

    public i m() {
        return new i(this);
    }

    public dm.n n() {
        q64.c cVar = q64.c.f333499a;
        r64.a aVar = this.f432461d;
        String str = aVar != null ? aVar.f342883s : null;
        if (str == null) {
            str = "";
        }
        String str2 = aVar != null ? aVar.f342885u : null;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = aVar != null ? aVar.f342884t : null;
        if (str3 == null) {
            str3 = "";
        }
        int i16 = aVar != null ? aVar.f342865a : 2;
        String str4 = aVar != null ? aVar.f342866b : null;
        if (str4 == null) {
            str4 = "xV2";
        }
        String str5 = aVar != null ? aVar.f342867c : null;
        if (str5 == null) {
            str5 = "";
        }
        String str6 = aVar != null ? aVar.f342868d : null;
        if (str6 == null) {
            str6 = "";
        }
        String str7 = aVar != null ? aVar.f342882r : null;
        return cVar.b(str, str2, str3, i16, str4, str5, str6, str7 == null ? "" : str7, this.f432463f, this.f432459b);
    }

    public long o() {
        c cVar = this.f432460c;
        if (cVar != null) {
            return ((f0) cVar).getCurrentPositionMs();
        }
        return 0L;
    }

    public final FlutterTPPlayFeedbackInfo p() {
        b74.r rVar;
        dm.n nVar = this.f432464g;
        q64.b bVar = nVar instanceof q64.b ? (q64.b) nVar : null;
        if (bVar == null || (rVar = this.f432471n) == null) {
            return null;
        }
        fn2.d0 d0Var = (fn2.d0) ((m0) rVar).f232146d.get(Long.valueOf(bVar.U1));
        if (d0Var == null) {
            return null;
        }
        d3 d3VarC = dl2.w.c(dl2.w.f214876a, d0Var.f231995d, false, false, false, 14, null);
        int i16 = d3VarC.field_videoCodecId;
        d0Var.f232032v0 = i16 != 26 ? i16 != 172 ? i16 != 193 ? Platform.UNKNOWN : "H266" : "H265" : "H264";
        d0Var.f232026s0 = d3VarC.field_videoBitrate;
        d0Var.f232028t0 = d3VarC.field_audioBitrate;
        d0Var.f232036x0 = d3VarC.field_frameRate;
        long j16 = d0Var.P0;
        long j17 = d0Var.f232039z;
        long j18 = d0Var.f232013m;
        long j19 = d0Var.f232017o;
        long j26 = d0Var.R;
        int i17 = d0Var.A0;
        return new FlutterTPPlayFeedbackInfo(j16, j17, j18, j19, j26, i17, String.valueOf(i17), d0Var.f232003h * 1000, (long) d0Var.f232038y0, (long) d0Var.f232040z0, d0Var.f232005i, d0Var.f232026s0, d0Var.f232032v0, d0Var.Y, d0Var.F, d0Var.f232019p, d0Var.I);
    }

    public final void r() {
        ((p4) f.a(f432455a0)).a(this);
        di5.q qVar = this.f432481x;
        if (qVar != null) {
            c cVar = this.f432460c;
            x64.a aVar = this.M;
            qVar.invoke(cVar, Integer.valueOf(aVar.f421134k), Integer.valueOf(aVar.f421133j));
        }
    }

    @Override // y64.b
    public void recycle() {
        m2.j(this.f432459b, "recycle " + w(), null);
        ((p4) f.a(f432455a0)).a(this);
        b.f(this, null, false, 2, null);
        ah0.v.N("TP.Player", new n(this));
        R();
        de5.c cVar = this.C;
        if (cVar != null) {
            cVar.cancel(false);
        }
        this.C = null;
        this.B = false;
        this.f432482y = null;
    }

    public boolean s() {
        return this.f432462e == 5;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00ea  */
    @Override // y64.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void stop() {
        /*
            Method dump skipped, instructions count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y64.v.stop():void");
    }

    public boolean t() {
        int i16 = this.f432462e;
        return i16 == 4 || i16 == 5 || i16 == 6 || i16 == 7;
    }

    public boolean u() {
        switch (this.f432462e) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return true;
            default:
                return false;
        }
    }

    public final int v(int i16) {
        dm.n nVar = this.f432464g;
        if ((nVar instanceof q64.b ? (q64.b) nVar : null) == null) {
            return i16;
        }
        if (i16 > 4) {
            if (i16 == 5) {
                return 1;
            }
            if (i16 == 6) {
                return 2;
            }
            if (i16 == 10) {
                return 4;
            }
            if (i16 >= 8 && i16 <= 11) {
                return 3;
            }
        }
        return 0;
    }

    public String w() {
        StringBuilder sb6 = new StringBuilder("mediaId:");
        r64.a aVar = this.f432461d;
        sb6.append(aVar != null ? aVar.f342883s : null);
        sb6.append(" isViewFocused:");
        sb6.append(this.f432468k);
        sb6.append(" width:");
        r64.a aVar2 = this.f432461d;
        sb6.append(aVar2 != null ? Integer.valueOf(aVar2.f342886v) : null);
        sb6.append(" height:");
        r64.a aVar3 = this.f432461d;
        sb6.append(aVar3 != null ? Integer.valueOf(aVar3.f342887w) : null);
        sb6.append(" duration:");
        r64.a aVar4 = this.f432461d;
        sb6.append(aVar4 != null ? Long.valueOf(aVar4.f342871g) : null);
        sb6.append(", timeOffset:");
        r64.a aVar5 = this.f432461d;
        sb6.append(aVar5 != null ? Long.valueOf(aVar5.f342880p) : null);
        return sb6.toString();
    }

    public boolean x(int i16) {
        m2.j(this.f432459b, "playWithSource source=" + i16 + ' ' + w() + ' ', null);
        if (!this.f432468k) {
            m2.j(this.f432459b, "playWithSource() return for isViewFocused:" + this.f432468k, null);
            return false;
        }
        if (!u()) {
            m2.j(this.f432459b, "playWithSource() return for currentState:" + this.f432462e, null);
            return false;
        }
        boolean zS = s();
        if (zS) {
            m2.j(this.f432459b, "playWithSource() return for isPlaying:" + zS, null);
        } else if (t()) {
            m2.j(this.f432459b, "realPlay()", null);
            c cVar = this.f432460c;
            if (cVar != null) {
                ((f0) cVar).start();
            }
        }
        L();
        c cVar2 = this.f432460c;
        if (cVar2 == null) {
            return true;
        }
        ((f0) cVar2).resumeDownload();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x008e, code lost:
    
        if (r5.N == false) goto L101;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean y(int r6) {
        /*
            r5 = this;
            java.lang.String r0 = r5.f432459b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "prepareVideo() source:"
            r1.<init>(r2)
            r1.append(r6)
            java.lang.String r6 = " isMoovReady:"
            r1.append(r6)
            y64.h r6 = r5.f432463f
            r2 = 0
            if (r6 == 0) goto L1e
            boolean r6 = r6.f432428f
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            goto L1f
        L1e:
            r6 = r2
        L1f:
            r1.append(r6)
            java.lang.String r6 = " isAllCompleted:"
            r1.append(r6)
            y64.h r6 = r5.f432463f
            if (r6 == 0) goto L32
            boolean r6 = r6.f432429g
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            goto L33
        L32:
            r6 = r2
        L33:
            r1.append(r6)
            java.lang.String r6 = " downloadUrl:"
            r1.append(r6)
            r64.a r6 = r5.f432461d
            if (r6 == 0) goto L42
            java.lang.String r6 = r6.f342885u
            goto L43
        L42:
            r6 = r2
        L43:
            r1.append(r6)
            r6 = 32
            r1.append(r6)
            java.lang.String r6 = r5.w()
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r6, r2)
            r5.M()
            boolean r6 = r5.t()
            r0 = 0
            if (r6 != 0) goto Lc0
            int r6 = r5.f432462e
            r1 = 3
            r3 = 1
            if (r6 != r1) goto L6b
            r6 = r3
            goto L6c
        L6b:
            r6 = r0
        L6c:
            if (r6 == 0) goto L6f
            goto Lc0
        L6f:
            y64.h r6 = r5.f432463f
            if (r6 == 0) goto Lbf
            boolean r1 = r6.f432428f
            if (r1 != 0) goto L90
            boolean r1 = r6.f432429g
            if (r1 != 0) goto L90
            r64.a r1 = r5.f432461d
            if (r1 == 0) goto L85
            boolean r1 = r1.f342869e
            if (r1 != r3) goto L85
            r1 = r3
            goto L86
        L85:
            r1 = r0
        L86:
            if (r1 != 0) goto L90
            boolean r1 = r5.I
            if (r1 != 0) goto L90
            boolean r1 = r5.N
            if (r1 == 0) goto Lbf
        L90:
            java.lang.String r1 = r5.f432459b
            java.lang.String r4 = "real prepare player"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r4, r2)
            y64.c r1 = r5.f432460c
            if (r1 == 0) goto Lac
            com.tencent.thumbplayer.api.TPOptionalParam r2 = new com.tencent.thumbplayer.api.TPOptionalParam
            r2.<init>()
            r4 = 123(0x7b, float:1.72E-43)
            com.tencent.thumbplayer.api.TPOptionalParam r0 = r2.buildBoolean(r4, r0)
            y64.f0 r1 = (y64.f0) r1
            r1.setPlayerOptionalParam(r0)
        Lac:
            y64.c r0 = r5.f432460c
            if (r0 == 0) goto Lb5
            y64.f0 r0 = (y64.f0) r0
            r0.enableTPAssetResourceLoader(r6)
        Lb5:
            y64.c r6 = r5.f432460c
            if (r6 == 0) goto Lbe
            y64.f0 r6 = (y64.f0) r6
            r6.prepareAsync()
        Lbe:
            return r3
        Lbf:
            return r0
        Lc0:
            java.lang.String r6 = r5.f432459b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "prepareVideo return for state:"
            r1.<init>(r3)
            int r3 = r5.f432462e
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: y64.v.y(int):boolean");
    }

    public void z(int i16, boolean z16, di5.l lVar) {
        b74.r rVar;
        StringBuilder sb6 = new StringBuilder("seekTo:");
        sb6.append(i16);
        sb6.append(", accurate:");
        sb6.append(z16);
        sb6.append(", isPause:");
        sb6.append(this.f432462e == 6);
        m2.j(this.f432459b, sb6.toString(), null);
        this.f432457J = lVar;
        if (z16) {
            c cVar = this.f432460c;
            if (cVar != null) {
                ((f0) cVar).seekTo(i16, 3);
            }
        } else {
            c cVar2 = this.f432460c;
            if (cVar2 != null) {
                ((f0) cVar2).seekTo(i16);
            }
        }
        this.T = true;
        dm.n nVar = this.f432464g;
        q64.b bVar = nVar instanceof q64.b ? (q64.b) nVar : null;
        if (bVar != null && (rVar = this.f432471n) != null) {
            long j16 = bVar.U1;
            SystemClock.uptimeMillis();
            fn2.d0 d0Var = (fn2.d0) ((m0) rVar).f232146d.get(Long.valueOf(j16));
            if (d0Var != null) {
                d0Var.f232018o0 = 1;
            }
        }
        if (s()) {
            x(2);
        }
    }
}
