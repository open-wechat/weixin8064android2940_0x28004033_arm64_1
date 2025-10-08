package zh3;

import android.graphics.Bitmap;
import android.os.HandlerThread;
import android.os.SystemClock;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Iterator;
import om0.b1;
import om0.u0;
import om0.w0;

/* loaded from: classes13.dex */
public final class a0 extends om0.n implements om0.l {
    public di5.l A;
    public w0 B;
    public long C;
    public final um0.a D;
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f444818J;
    public volatile boolean K;
    public volatile boolean L;
    public final Runnable M;

    /* renamed from: a, reason: collision with root package name */
    public final String f444819a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f444820b;

    /* renamed from: c, reason: collision with root package name */
    public final int f444821c;

    /* renamed from: d, reason: collision with root package name */
    public final String f444822d;

    /* renamed from: e, reason: collision with root package name */
    public final int f444823e;

    /* renamed from: f, reason: collision with root package name */
    public final int f444824f;

    /* renamed from: g, reason: collision with root package name */
    public final int f444825g;

    /* renamed from: h, reason: collision with root package name */
    public final int f444826h;

    /* renamed from: i, reason: collision with root package name */
    public final int f444827i;

    /* renamed from: j, reason: collision with root package name */
    public final int f444828j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f444829k;

    /* renamed from: l, reason: collision with root package name */
    public final di5.l f444830l;

    /* renamed from: m, reason: collision with root package name */
    public final String f444831m;

    /* renamed from: n, reason: collision with root package name */
    public final int f444832n;

    /* renamed from: o, reason: collision with root package name */
    public final long f444833o;

    /* renamed from: p, reason: collision with root package name */
    public final long f444834p;

    /* renamed from: q, reason: collision with root package name */
    public k f444835q;

    /* renamed from: r, reason: collision with root package name */
    public jm0.b f444836r;

    /* renamed from: s, reason: collision with root package name */
    public jm0.r f444837s;

    /* renamed from: t, reason: collision with root package name */
    public gm0.d0 f444838t;

    /* renamed from: u, reason: collision with root package name */
    public final b1 f444839u;

    /* renamed from: v, reason: collision with root package name */
    public km0.a f444840v;

    /* renamed from: w, reason: collision with root package name */
    public HandlerThread f444841w;

    /* renamed from: x, reason: collision with root package name */
    public HandlerThread f444842x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f444843y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f444844z;

    public a0(String str, ArrayList imageList, int i16, String outputFilePath, int i17, int i18, int i19, int i26, int i27, int i28, long j16, long j17, boolean z16, di5.l lVar) {
        boolean z17;
        String str2;
        b1 b1Var;
        String str3;
        kotlin.jvm.internal.o.g(imageList, "imageList");
        kotlin.jvm.internal.o.g(outputFilePath, "outputFilePath");
        this.f444819a = str;
        this.f444820b = imageList;
        this.f444821c = i16;
        this.f444822d = outputFilePath;
        this.f444823e = i17;
        this.f444824f = i18;
        this.f444825g = i19;
        this.f444826h = i26;
        this.f444827i = i27;
        this.f444828j = i28;
        this.f444829k = z16;
        this.f444830l = lVar;
        this.f444831m = "MicroMsg.MediaCodecRemuxerFake";
        this.f444833o = j16;
        this.f444834p = -1L;
        this.D = new um0.a("remuxCost");
        Iterator it = imageList.iterator();
        while (true) {
            if (!it.hasNext()) {
                z17 = true;
                break;
            } else if (!w6.k((String) it.next())) {
                z17 = false;
                break;
            }
        }
        if (!z17 || x8.K0(this.f444822d) || this.f444823e <= 0 || this.f444824f <= 0) {
            m2.e(this.f444831m, "create MediaCodecRemuxer error, outputFilePath:" + this.f444822d + ", outputWidth:" + this.f444823e + ", outputHeight:" + this.f444824f + ", videoFps:" + this.f444832n + ", outputFps:" + this.f444828j, null);
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxVideoParaError", null);
            g0.INSTANCE.B(986L, 10L, 1L);
            throw new IllegalArgumentException("create MediaCodecRemuxer error");
        }
        um0.p.f374274a.c(this.f444821c);
        w6.v(w6.s(this.f444822d));
        ei3.o.f221648a.c();
        int i29 = ei3.o.f221650c;
        int i36 = ei3.o.f221651d;
        this.f444832n = 15;
        if (j17 == 0) {
            this.f444834p = 15000;
        } else {
            this.f444834p = j17;
        }
        boolean z18 = this.f444829k;
        if (z18) {
            m2.j(this.f444831m, "mixMuxerController init useX264Encode, bitrate %s, width %s, height %s, fps %s", Integer.valueOf(this.f444825g), Integer.valueOf(this.f444823e), Integer.valueOf(this.f444824f), Integer.valueOf(this.f444828j));
            str2 = "MicroMsg.MediaEditorIDKeyStat";
            b1Var = new b1(this.f444833o, this.f444834p, this.f444825g, this.f444823e, this.f444824f, this.f444829k, this.f444828j, false, null);
        } else {
            str2 = "MicroMsg.MediaEditorIDKeyStat";
            b1Var = new b1(this.f444833o, this.f444834p, this.f444825g, z18, false, null, 48, null);
        }
        this.f444839u = b1Var;
        m2.o(this.f444831m, "create MediaCodecRemuxer, outputFilePath: " + this.f444822d + ", inputWidth: " + i29 + ", inputHeight: " + i36 + ", videoFps: 15 ,outputBitrate :" + this.f444825g + ", outputAudioBitrate:" + this.f444826h + " , outputWidth: " + this.f444823e + ", outputHeight: " + this.f444824f + ", startTimeMs: " + j16 + ", endTimeMs: " + j17 + " , outputFps: " + this.f444828j + " , videoDuration: 15000 , remuxStartTime: " + this.f444833o + " ,remuxEndTime: " + this.f444834p, new Object[0]);
        String str4 = this.f444831m;
        this.B = new w0(b1Var, null, this.f444822d, this.f444821c, this.f444827i, 1);
        String str5 = this.f444819a;
        if (w6.k(str5)) {
            kotlin.jvm.internal.o.d(str5);
            km0.a aVar = new km0.a(str5);
            if (aVar.f291476k) {
                str3 = str2;
                m2.j(str3, "markRemuxMusicMediaExtractorCreateFailed", null);
                g0.INSTANCE.B(986L, 15L, 1L);
            } else {
                str3 = str2;
            }
            this.f444840v = aVar;
        } else {
            str3 = str2;
        }
        try {
            int i37 = this.f444828j;
            int iMin = i37 > 0 ? Math.min(i37, 15) : 15;
            hm0.d dVar = new hm0.d(false, 1, null);
            dVar.f263311d = this.f444825g;
            dVar.f263312e = iMin;
            dVar.f263310c = this.f444824f;
            dVar.f263309b = this.f444823e;
            dVar.f263317j = true;
            w wVar = new w(this);
            x xVar = new x(this);
            try {
                if (this.f444829k) {
                    m2.j(str4, "useX264Encode", null);
                    com.tencent.mm.plugin.sight.base.h hVar = b1Var.f320683e;
                    jm0.r rVar = new jm0.r(hVar != null ? hVar.f152663a : -1, dVar.f263309b, dVar.f263310c);
                    this.f444837s = rVar;
                    rVar.a();
                } else {
                    this.f444836r = eo.h.c(23) ? new jm0.p(dVar, new o(wVar, xVar)) : new jm0.l(dVar, new p(wVar, xVar));
                }
            } catch (Exception e16) {
                if (dVar.f263317j) {
                    dVar.f263317j = false;
                    try {
                        this.f444836r = eo.h.c(23) ? new jm0.p(dVar, new q(wVar, xVar)) : new jm0.l(dVar, new r(wVar, xVar));
                        g0.INSTANCE.B(1092L, 12L, 1L);
                    } catch (Exception unused) {
                        m2.n(str4, e16, "create encoder again error", new Object[0]);
                        m2.j(str3, "markRemuxH264EncoderInitFailed", null);
                        g0 g0Var = g0.INSTANCE;
                        g0Var.B(986L, 16L, 1L);
                        h(false);
                        g0Var.B(1092L, 11L, 1L);
                    }
                } else {
                    m2.n(str4, e16, "create encoder error", new Object[0]);
                    m2.j(str3, "markRemuxH264EncoderInitFailed", null);
                    g0 g0Var2 = g0.INSTANCE;
                    g0Var2.B(986L, 16L, 1L);
                    h(false);
                    g0Var2.B(1092L, 11L, 1L);
                }
            }
            if (this.f444837s != null || this.f444836r != null) {
                jm0.b bVar = this.f444836r;
                this.f444835q = new k(this.f444820b, this.f444833o, this.f444834p, null, bVar != null ? bVar.c() : null, this.f444823e, this.f444824f, this.f444829k, this.f444828j, new v(this, dVar));
            }
        } catch (Exception e17) {
            m2.n(str4, e17, "remux impl error", new Object[0]);
        }
        this.M = new l(this);
    }

    public static final void e(a0 a0Var) {
        m2.j(a0Var.f444831m, "checkFinishEncode, encodeFrameCount:" + a0Var.I + ", drawFrameCount:" + a0Var.f444818J + ", isFinishEncode:" + a0Var.L + ", isDecodeEnd:" + a0Var.K, null);
        if (a0Var.I >= a0Var.f444818J && a0Var.K) {
            a0Var.f();
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxEndWithFrameNumberMatch", null);
            g0.INSTANCE.B(986L, 90L, 1L);
        } else if (a0Var.K) {
            x3.l(a0Var.M);
            x3.i(a0Var.M, 1000L);
        }
    }

    @Override // om0.l
    public void a(di5.l blendBitmapProvider) {
        kotlin.jvm.internal.o.g(blendBitmapProvider, "blendBitmapProvider");
        this.A = blendBitmapProvider;
    }

    @Override // om0.n, om0.l
    public int b() {
        m2.j(this.f444831m, "start remux, initFinish:" + this.f444843y, null);
        boolean z16 = x8.f182599a;
        this.C = SystemClock.elapsedRealtime();
        this.D.f374252b.b();
        m2.g();
        if (this.f444843y) {
            g0.INSTANCE.B(1092L, 2L, 1L);
            HandlerThread handlerThread = this.f444841w;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            this.f444841w = ah0.v.m("MediaCodecRemux_audioMix", false, new m(this));
            HandlerThread handlerThread2 = this.f444842x;
            if (handlerThread2 != null) {
                handlerThread2.quit();
            }
            if (this.f444835q != null) {
                this.f444842x = ah0.v.m("MediaCodecRemux_videoMix", false, new n(this));
            }
        } else {
            this.f444844z = true;
        }
        return 0;
    }

    @Override // om0.l
    public void c(di5.l blurBgProvider) {
        kotlin.jvm.internal.o.g(blurBgProvider, "blurBgProvider");
    }

    @Override // om0.n
    public void d(Bitmap bitmap) {
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
    }

    public final void f() {
        m2.j(this.f444831m, "finishEncode %s", Boolean.valueOf(this.f444829k));
        if (this.f444829k) {
            jm0.r rVar = this.f444837s;
            if (rVar != null) {
                m2.j("MicroMsg.X264TransEncoder", "stop isCancel:false", null);
                boolean z16 = x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                synchronized (rVar.f281000f) {
                    rVar.f280998d = true;
                    rVar.f280999e = false;
                    rVar.f280997c.quit();
                    yd5.i iVar = rVar.f280996b;
                    if (iVar != null) {
                        iVar.g();
                    }
                    m2.j("MicroMsg.X264TransEncoder", "stop finish, cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms", null);
                }
            }
            g(true);
        } else {
            jm0.b bVar = this.f444836r;
            if (bVar != null) {
                bVar.b();
            }
        }
        x3.l(this.M);
        this.L = true;
    }

    public final synchronized void g(boolean z16) {
        di5.l lVar;
        m2.j(this.f444831m, "finishRemux, isVideo: " + z16 + ", isAudioRemuxFinish:" + this.G + ", isVideoRemuxFinish:" + this.F + ", isInvokeEndCallback:" + this.E, null);
        if (z16) {
            this.F = true;
        } else {
            this.G = true;
        }
        if (this.G && this.F && !this.E) {
            this.D.a();
            this.E = true;
            w0 w0Var = this.B;
            if (w0Var != null && (lVar = w0Var.f320833n) != null) {
                ((u0) lVar).invoke(this.f444830l);
            }
            HandlerThread handlerThread = this.f444841w;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
            HandlerThread handlerThread2 = this.f444842x;
            if (handlerThread2 != null) {
                handlerThread2.quitSafely();
            }
            long j16 = this.C;
            boolean z17 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
            m2.j(this.f444831m, "remux used " + jElapsedRealtime + " decodeFrame:" + this.H + ", encodeFrame:" + this.I + ", drawFrameCount:" + this.f444818J, null);
            try {
                if (com.tencent.mm.plugin.sight.base.e.c(this.f444822d, true) != null) {
                    um0.p pVar = um0.p.f374274a;
                    pVar.d(this.f444821c, jElapsedRealtime);
                    pVar.e(r0.f152631b, r0.f152634e, this.f444832n);
                    if (this.H / this.I >= 1.5d) {
                        m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxFrameCountDiffError", null);
                        g0.INSTANCE.B(986L, 53L, 1L);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public final synchronized void h(boolean z16) {
        m2.j(this.f444831m, "onDecoderEncoderFailed, isDecoder:" + z16, null);
        if (!this.E) {
            this.D.a();
            this.E = true;
            try {
                HandlerThread handlerThread = this.f444841w;
                if (handlerThread != null) {
                    handlerThread.quit();
                }
                HandlerThread handlerThread2 = this.f444842x;
                if (handlerThread2 != null) {
                    handlerThread2.quit();
                }
                w6.h(this.f444822d);
                long j16 = this.C;
                boolean z17 = x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
                m2.j(this.f444831m, "onDecoderEncoderFailed, finish, costTime:" + jElapsedRealtime, null);
            } catch (Exception e16) {
                m2.n(this.f444831m, e16, "onDecoderEncoderFailed error:" + e16.getMessage(), new Object[0]);
            }
            di5.l lVar = this.f444830l;
            if (lVar != null) {
                lVar.invoke(null);
            }
        }
    }
}
