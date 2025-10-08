package z82;

import ae2.s;
import ae2.u;
import ah0.v;
import ah0.z;
import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import com.tencent.trtc.TRTCCloudDef;
import com.tme.karaoke.lib_singscore.IAllGroveCallback;
import com.tme.karaoke.lib_singscore.NoteItem;
import com.tme.karaoke.lib_singscore.PitchNativeBridge;
import com.tme.karaoke.lib_singscore.ScoreConfig;
import com.tme.karaoke.lib_singscore.ScoreInfo;
import com.tme.karaoke.lib_singscore.ScoreOption;
import com.tme.karaoke.lib_singscore.ScorerNativeBridge;
import di5.r;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.o;
import ph5.b1;
import ph5.c1;
import ph5.n0;
import vg5.h$$f;

/* loaded from: classes14.dex */
public final class l implements y82.c {

    /* renamed from: a, reason: collision with root package name */
    public final String f442810a = "KTVSongTMEScoreCore_" + hashCode();

    /* renamed from: b, reason: collision with root package name */
    public y82.a f442811b;

    /* renamed from: c, reason: collision with root package name */
    public a92.a f442812c;

    /* renamed from: d, reason: collision with root package name */
    public a92.a f442813d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f442814e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f442815f;

    /* renamed from: g, reason: collision with root package name */
    public tg5.a f442816g;

    /* renamed from: h, reason: collision with root package name */
    public long f442817h;

    /* renamed from: i, reason: collision with root package name */
    public long f442818i;

    /* renamed from: j, reason: collision with root package name */
    public s f442819j;

    /* renamed from: k, reason: collision with root package name */
    public long f442820k;

    /* renamed from: l, reason: collision with root package name */
    public final oh5.g f442821l;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f442822m;

    public l() {
        h hVar = new h(this);
        vg5.e eVar = ScorerNativeBridge.Companion;
        eVar.getClass();
        ScorerNativeBridge.log = null;
        eVar.getClass();
        ScorerNativeBridge.log = hVar;
        this.f442821l = oh5.h.a(e.f442803d);
        this.f442822m = oh5.h.a(new g(this));
    }

    @Override // y82.c
    public void V0() throws IOException {
        OutputStream outputStream;
        OutputStream outputStream2;
        if (this.f442815f) {
            ((vg5.g) ((vg5.b) ((oh5.n) this.f442821l).getValue())).a();
        }
        if (this.f442814e) {
            vg5.h hVar = (vg5.h) g();
            Handler handler = hVar.f381566f;
            if (handler == null) {
                kotlin.jvm.internal.o.o("scoreHandler");
                throw null;
            }
            handler.post(new h$$f(hVar));
            HandlerThread handlerThread = hVar.f381565e;
            if (handlerThread != null) {
                handlerThread.quit();
            }
        }
        this.f442815f = false;
        this.f442811b = null;
        this.f442817h = 0L;
        a92.a aVar = this.f442812c;
        if (aVar != null && (outputStream2 = aVar.f1770b) != null) {
            outputStream2.close();
        }
        a92.a aVar2 = this.f442813d;
        if (aVar2 != null && (outputStream = aVar2.f1770b) != null) {
            outputStream.close();
        }
        ScorerNativeBridge.Companion.getClass();
        ScorerNativeBridge.log = null;
        m2.j(this.f442810a, "unInit", null);
    }

    @Override // y82.c
    public void a(s songData) {
        kotlin.jvm.internal.o.g(songData, "songData");
        this.f442819j = songData;
        ae2.n nVar = songData.f2683b;
        this.f442820k = nVar.f2670e * 1000;
        m2.j(this.f442810a, "init songDuraion: " + this.f442820k, null);
        this.f442816g = nVar.f2667b.f2690c;
        StringBuilder sb6 = new StringBuilder("origin_");
        String str = songData.f2682a;
        sb6.append(str);
        sb6.append(".pcm");
        this.f442812c = new a92.a(sb6.toString());
        this.f442813d = new a92.a("score_" + str + ".pcm");
    }

    @Override // y82.c
    public void b(double d16) {
        m2.j(this.f442810a, "setReduceRatio: " + d16, null);
        vg5.h hVar = (vg5.h) g();
        hVar.getClass();
        ScorerNativeBridge.Companion.getClass();
        if (ScorerNativeBridge.loadRet) {
            hVar.f381563c.setReduceRatio(d16);
        }
    }

    @Override // y82.c
    public void c(y82.a aVar) {
        this.f442811b = aVar;
    }

    @Override // y82.c
    public void d(di5.l lVar) throws InterruptedException {
        Handler handler;
        s sVar = this.f442819j;
        if (sVar != null) {
            f(sVar, null, "getNote");
        }
        vg5.c cVarG = g();
        d dVar = new d(lVar, this);
        final vg5.h hVar = (vg5.h) cVarG;
        hVar.getClass();
        hVar.f381569i = dVar;
        ScorerNativeBridge.Companion.getClass();
        if (ScorerNativeBridge.loadRet && (handler = hVar.f381566f) != null) {
            handler.post(new Runnable() { // from class: vg5.h$$e
                @Override // java.lang.Runnable
                public final void run() {
                    h this$0 = hVar;
                    o.g(this$0, "this$0");
                    NoteItem[] allGrove = this$0.f381563c.getAllGrove();
                    IAllGroveCallback iAllGroveCallback = this$0.f381569i;
                    if (iAllGroveCallback != null) {
                        iAllGroveCallback.allGrove(allGrove);
                    }
                }
            });
        }
    }

    @Override // y82.c
    public void e(TRTCCloudDef.TRTCAudioFrame audioFrame, long j16, boolean z16) throws InterruptedException {
        byte[] bArrCopyOf;
        Handler handler;
        int i16;
        Handler handler2;
        Handler handler3;
        kotlin.jvm.internal.o.g(audioFrame, "audioFrame");
        if (!this.f442815f) {
            s sVar = this.f442819j;
            tg5.a aVar = this.f442816g;
            if (sVar != null && aVar != null) {
                this.f442817h = 0L;
                this.f442818i = 0L;
                ArrayList mSentences = aVar.f364354a;
                kotlin.jvm.internal.o.f(mSentences, "mSentences");
                tg5.c cVar = (tg5.c) n0.i0(mSentences);
                if (cVar != null) {
                    long j17 = cVar.f364360b + cVar.f364361c + 200;
                    this.f442817h = j17;
                    long j18 = this.f442820k;
                    if (j18 <= 0 || 6000 + j17 <= j18) {
                        j18 = j17 + 6000;
                    }
                    this.f442818i = j18;
                    m2.j(this.f442810a, "checkFrameInit voiceEndTime: " + this.f442817h + " singFinishTime: " + this.f442818i + " songDuraion: " + this.f442820k, null);
                }
                vg5.b bVar = (vg5.b) ((oh5.n) this.f442821l).getValue();
                final int i17 = audioFrame.sampleRate;
                final int i18 = audioFrame.channel;
                final vg5.g gVar = (vg5.g) bVar;
                gVar.getClass();
                PitchNativeBridge.Companion.getClass();
                if (PitchNativeBridge.loadRet) {
                    HandlerThread handlerThread = gVar.f381545b;
                    if (handlerThread == null) {
                        handlerThread = new HandlerThread(gVar.f381547d);
                    }
                    gVar.f381549f = handlerThread;
                    handlerThread.start();
                    gVar.f381548e = new Handler(handlerThread.getLooper());
                    final CountDownLatch countDownLatch = new CountDownLatch(1);
                    Handler handler4 = gVar.f381548e;
                    if (handler4 == null) {
                        kotlin.jvm.internal.o.o("pitchHandler");
                        throw null;
                    }
                    handler4.post(new Runnable() { // from class: vg5.g$$a
                        @Override // java.lang.Runnable
                        public final void run() {
                            g this$0 = gVar;
                            int i19 = i17;
                            int i26 = i18;
                            CountDownLatch countDownLatch2 = countDownLatch;
                            o.g(this$0, "this$0");
                            o.g(countDownLatch2, "$countDownLatch");
                            this$0.f381550g = this$0.f381546c.init(i19, i26, false);
                            countDownLatch2.countDown();
                        }
                    });
                    countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                    if (gVar.f381550g < 0) {
                        gVar.a();
                    }
                    di5.l lVar = gVar.f381544a;
                    if (lVar != null) {
                        lVar.invoke(c1.j(new oh5.l(OpenSDKTool4Assistant.EXTRA_ERROR_CODE, String.valueOf(gVar.f381550g)), new oh5.l("type", oa.b.SCORE)));
                    }
                    i16 = gVar.f381550g;
                } else {
                    i16 = -1000;
                }
                int iF = f(sVar, audioFrame, "sing");
                m2.j(this.f442810a, "init pitchRes res = " + i16 + " initScoreResult: " + iF, null);
                vg5.c cVarG = g();
                a aVar2 = new a(this, sVar);
                final vg5.h hVar = (vg5.h) cVarG;
                hVar.getClass();
                hVar.f381568h = aVar2;
                ScorerNativeBridge.Companion.getClass();
                if (ScorerNativeBridge.loadRet && (handler3 = hVar.f381566f) != null) {
                    handler3.post(new Runnable() { // from class: vg5.h$$c
                        @Override // java.lang.Runnable
                        public final void run() {
                            h this$0 = hVar;
                            o.g(this$0, "this$0");
                            this$0.f381563c.setScoreUpdateCallback(new j(this$0));
                        }
                    });
                }
                vg5.c cVarG2 = g();
                b bVar2 = new b(this, sVar);
                final vg5.h hVar2 = (vg5.h) cVarG2;
                hVar2.getClass();
                hVar2.f381570j = bVar2;
                if (ScorerNativeBridge.loadRet && (handler2 = hVar2.f381566f) != null) {
                    handler2.post(new Runnable() { // from class: vg5.h$$a
                        @Override // java.lang.Runnable
                        public final void run() {
                            h this$0 = hVar2;
                            o.g(this$0, "this$0");
                            this$0.f381563c.setGroveAndHitCallback(new i(this$0));
                        }
                    });
                }
                y82.a aVar3 = this.f442811b;
                if (aVar3 != null) {
                    aVar3.a(sVar.f2682a, aVar.f364354a.size());
                }
                if (iF == 0 && i16 == 0) {
                    this.f442815f = true;
                    y82.a aVar4 = this.f442811b;
                    if (aVar4 != null) {
                        aVar4.c(sVar.f2682a);
                    }
                } else {
                    this.f442815f = false;
                    y82.a aVar5 = this.f442811b;
                    if (aVar5 != null) {
                        aVar5.g(sVar.f2682a, new y82.d(y82.e.f432861d, iF, "scoreRes = " + iF + " , pitchRes = " + i16, audioFrame.sampleRate, audioFrame.channel));
                    }
                }
            }
        }
        if (this.f442815f) {
            byte[] data = audioFrame.data;
            if (z16) {
                bArrCopyOf = new byte[data.length];
            } else {
                kotlin.jvm.internal.o.f(data, "data");
                bArrCopyOf = Arrays.copyOf(data, data.length);
                kotlin.jvm.internal.o.f(bArrCopyOf, "copyOf(...)");
            }
            final byte[] bArr = bArrCopyOf;
            a92.a aVar6 = this.f442812c;
            if (aVar6 != null) {
                aVar6.b(bArr, bArr.length);
            }
            vg5.b bVar3 = (vg5.b) ((oh5.n) this.f442821l).getValue();
            final int length = bArr.length;
            final float f16 = j16;
            final k kVar = new k(this);
            final vg5.g gVar2 = (vg5.g) bVar3;
            gVar2.getClass();
            PitchNativeBridge.Companion.getClass();
            if (PitchNativeBridge.loadRet && (handler = gVar2.f381548e) != null) {
                handler.post(new Runnable() { // from class: vg5.g$$b
                    @Override // java.lang.Runnable
                    public final void run() {
                        g this$0 = gVar2;
                        o.g(this$0, "this$0");
                        byte[] buffer = bArr;
                        o.g(buffer, "$buffer");
                        r callback = kVar;
                        o.g(callback, "$callback");
                        PitchNativeBridge pitchNativeBridge = this$0.f381546c;
                        int i19 = length;
                        float f17 = f16;
                        pitchNativeBridge.process(buffer, i19, f17);
                        callback.E(buffer, Integer.valueOf(i19), Float.valueOf(f17), pitchNativeBridge.getPitchArray());
                    }
                });
            }
            long j19 = this.f442817h;
            if (1 <= j19 && j19 < j16) {
                m2.j(this.f442810a, "notifyVoiceEnd voiceEndTime: " + this.f442817h + " songTimeStamp: " + j16 + " isFrameInit: " + this.f442815f, null);
                this.f442817h = 0L;
                m2.j(this.f442810a, "notifyVoiceEnd", null);
                v.V(new j(this));
            }
            long j26 = this.f442818i;
            if (1 <= j26 && j26 < j16) {
                m2.j(this.f442810a, "notifyFinishSing voiceEndTime: " + this.f442817h + " songTimeStamp: " + j16 + " isFrameInit: " + this.f442815f, null);
                this.f442818i = 0L;
                m2.j(this.f442810a, "notifyFinishSing", null);
                v.V(new i(this));
            }
        }
    }

    public final int f(s sVar, TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame, String str) throws InterruptedException {
        int i16;
        boolean z16;
        boolean z17;
        com.tencent.mm.protobuf.g gVar;
        int[] iArrA;
        com.tencent.mm.protobuf.g gVar2;
        byte[] bArr;
        com.tencent.mm.protobuf.g gVar3;
        vg5.c cVarG = g();
        final ScoreInfo scoreInfo = new ScoreInfo(tRTCAudioFrame != null ? tRTCAudioFrame.sampleRate : 48000, tRTCAudioFrame != null ? tRTCAudioFrame.channel : 2, 2);
        final ScoreOption scoreOption = new ScoreOption(true, true, false);
        u uVar = sVar.f2683b.f2669d;
        byte[] bArr2 = (uVar == null || (gVar3 = uVar.f2686c) == null) ? null : gVar3.f181696a;
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        tg5.a aVar = this.f442816g;
        int[] iArrA2 = aVar != null ? aVar.a() : null;
        if (iArrA2 == null) {
            iArrA2 = new int[0];
        }
        final ScoreConfig scoreConfig = new ScoreConfig(bArr2, iArrA2, null, null);
        final vg5.h hVar = (vg5.h) cVarG;
        hVar.getClass();
        ScorerNativeBridge.Companion.getClass();
        if (ScorerNativeBridge.loadRet) {
            HandlerThread handlerThread = hVar.f381562b;
            if (handlerThread == null) {
                handlerThread = new HandlerThread(hVar.f381564d);
            }
            hVar.f381565e = handlerThread;
            handlerThread.start();
            hVar.f381566f = new Handler(handlerThread.getLooper());
            hVar.f381567g = 0;
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            Handler handler = hVar.f381566f;
            if (handler == null) {
                kotlin.jvm.internal.o.o("scoreHandler");
                throw null;
            }
            handler.post(new Runnable() { // from class: vg5.h$$b
                @Override // java.lang.Runnable
                public final void run() {
                    h this$0 = hVar;
                    ScoreInfo info = scoreInfo;
                    ScoreOption option = scoreOption;
                    ScoreConfig config = scoreConfig;
                    CountDownLatch countDownLatch2 = countDownLatch;
                    o.g(this$0, "this$0");
                    o.g(info, "$info");
                    o.g(option, "$option");
                    o.g(config, "$config");
                    o.g(countDownLatch2, "$countDownLatch");
                    this$0.f381567g = this$0.f381563c.init(info, option, config);
                    countDownLatch2.countDown();
                }
            });
            countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
            if (hVar.f381567g < 0) {
                Handler handler2 = hVar.f381566f;
                if (handler2 == null) {
                    kotlin.jvm.internal.o.o("scoreHandler");
                    throw null;
                }
                handler2.post(new h$$f(hVar));
                HandlerThread handlerThread2 = hVar.f381565e;
                if (handlerThread2 != null) {
                    handlerThread2.quit();
                }
            }
            di5.l lVar = hVar.f381561a;
            if (lVar != null) {
                lVar.invoke(b1.d(new oh5.l(OpenSDKTool4Assistant.EXTRA_ERROR_CODE, String.valueOf(hVar.f381567g))));
            }
            i16 = hVar.f381567g;
        } else {
            i16 = -1000;
        }
        int i17 = i16;
        this.f442814e = true;
        String str2 = this.f442810a;
        StringBuilder sb6 = new StringBuilder("init iScore res = ");
        sb6.append(i17);
        sb6.append(" noteSize: ");
        u uVar2 = sVar.f2683b.f2669d;
        sb6.append((uVar2 == null || (gVar2 = uVar2.f2686c) == null || (bArr = gVar2.f181696a) == null) ? null : Integer.valueOf(bArr.length));
        sb6.append(" lyricSize: ");
        tg5.a aVar2 = this.f442816g;
        sb6.append((aVar2 == null || (iArrA = aVar2.a()) == null) ? null : Integer.valueOf(iArrA.length));
        sb6.append(" sampleRate: ");
        sb6.append(tRTCAudioFrame != null ? Integer.valueOf(tRTCAudioFrame.sampleRate) : null);
        sb6.append(" channel: ");
        sb6.append(tRTCAudioFrame != null ? Integer.valueOf(tRTCAudioFrame.sampleRate) : null);
        m2.j(str2, sb6.toString(), null);
        if (i17 != 0) {
            u uVar3 = sVar.f2683b.f2669d;
            byte[] bArr3 = (uVar3 == null || (gVar = uVar3.f2686c) == null) ? null : gVar.f181696a;
            if (bArr3 == null) {
                bArr3 = new byte[0];
            }
            int length = bArr3.length;
            int i18 = 0;
            while (true) {
                if (i18 >= length) {
                    z16 = true;
                    break;
                }
                if (bArr3[i18] != 0) {
                    z16 = false;
                    break;
                }
                i18++;
            }
            tg5.a aVar3 = this.f442816g;
            int[] iArrA3 = aVar3 != null ? aVar3.a() : null;
            if (iArrA3 == null) {
                iArrA3 = new int[0];
            }
            int length2 = iArrA3.length;
            int i19 = 0;
            while (true) {
                if (i19 >= length2) {
                    z17 = true;
                    break;
                }
                if (iArrA3[i19] != 0) {
                    z17 = false;
                    break;
                }
                i19++;
            }
            z.a(np2.b.f313277b, "tmeScoreInitError", false, null, null, false, false, new c(i17, z16, z17, sVar, tRTCAudioFrame, str), 60, null);
        }
        return i17;
    }

    public final vg5.c g() {
        return (vg5.c) ((oh5.n) this.f442822m).getValue();
    }

    @Override // y82.c
    public void setKeyShift(int i16) {
        vg5.h hVar = (vg5.h) g();
        hVar.getClass();
        ScorerNativeBridge.Companion.getClass();
        if (ScorerNativeBridge.loadRet) {
            hVar.f381563c.setKeyShift(i16);
        }
    }
}
