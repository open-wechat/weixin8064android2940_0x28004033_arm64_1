package z82;

import ae2.s;
import ae2.u;
import com.tencent.mm.live.ap.karaoke.SingScore;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.trtc.TRTCCloudDef;
import java.io.IOException;
import java.io.OutputStream;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;

/* loaded from: classes14.dex */
public final class r implements y82.c {

    /* renamed from: b, reason: collision with root package name */
    public y82.a f442830b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f442831c;

    /* renamed from: d, reason: collision with root package name */
    public tg5.a f442832d;

    /* renamed from: e, reason: collision with root package name */
    public long f442833e;

    /* renamed from: f, reason: collision with root package name */
    public s f442834f;

    /* renamed from: g, reason: collision with root package name */
    public a92.a f442835g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f442836h;

    /* renamed from: i, reason: collision with root package name */
    public long f442837i;

    /* renamed from: j, reason: collision with root package name */
    public long f442838j;

    /* renamed from: a, reason: collision with root package name */
    public final String f442829a = "MMScoreCoreImpl_" + hashCode();

    /* renamed from: k, reason: collision with root package name */
    public final oh5.g f442839k = oh5.h.a(o.f442826d);

    @Override // y82.c
    public void V0() throws IOException {
        OutputStream outputStream;
        oh0.j jVarG = g();
        StringBuilder sb6 = new StringBuilder("unInit:");
        sb6.append(jVarG.f319514c);
        sb6.append(" nativeLoader ");
        SingScore singScore = jVarG.f319513b;
        sb6.append(singScore);
        m2.j(jVarG.f319512a, sb6.toString(), null);
        Long l16 = jVarG.f319514c;
        if (l16 != null) {
            singScore.UnInit(l16.longValue());
        }
        jVarG.f319514c = null;
        jVarG.f319515d = null;
        y0.e((x0) ((oh5.n) jVarG.f319518g).getValue(), null, 1, null);
        y0.e((x0) ((oh5.n) jVarG.f319519h).getValue(), null, 1, null);
        this.f442831c = false;
        this.f442833e = 0L;
        a92.a aVar = this.f442835g;
        if (aVar != null && (outputStream = aVar.f1770b) != null) {
            outputStream.close();
        }
        this.f442830b = null;
        m2.j(this.f442829a, "unInit :" + this.f442831c, null);
    }

    @Override // y82.c
    public void a(s songData) {
        kotlin.jvm.internal.o.g(songData, "songData");
        this.f442834f = songData;
        ae2.n nVar = songData.f2683b;
        this.f442838j = nVar.f2670e * 1000;
        m2.j(this.f442829a, "init songDuration: " + this.f442838j, null);
        this.f442832d = nVar.f2667b.f2690c;
        this.f442835g = new a92.a("mm_origin_" + songData.f2682a + ".pcm");
    }

    @Override // y82.c
    public void b(double d16) {
        m2.j(this.f442829a, "setReduceRatio: " + d16, null);
        g().getClass();
    }

    @Override // y82.c
    public void c(y82.a aVar) {
        this.f442830b = aVar;
    }

    @Override // y82.c
    public void d(di5.l lVar) {
        s sVar = this.f442834f;
        if (sVar != null) {
            f(sVar, null);
        }
        oh0.j jVarG = g();
        n nVar = new n(lVar);
        Long l16 = jVarG.f319514c;
        if (l16 == null) {
            m2.j(jVarG.f319512a, "getNoteInfo scoreHandle invalid", null);
        } else {
            kotlinx.coroutines.l.d((x0) ((oh5.n) jVarG.f319518g).getValue(), p1.f293216c, null, new oh0.f(jVarG, l16.longValue(), nVar, null), 2, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00d4  */
    @Override // y82.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(com.tencent.trtc.TRTCCloudDef.TRTCAudioFrame r26, long r27, boolean r29) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: z82.r.e(com.tencent.trtc.TRTCCloudDef$TRTCAudioFrame, long, boolean):void");
    }

    public final int f(s sVar, TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame) {
        int iSentSongInfo;
        com.tencent.mm.protobuf.g gVar;
        if (this.f442836h) {
            return 0;
        }
        oh0.j jVarG = g();
        int i16 = tRTCAudioFrame != null ? tRTCAudioFrame.sampleRate : 48000;
        int i17 = tRTCAudioFrame != null ? tRTCAudioFrame.channel : 2;
        boolean z16 = oh0.b.f319497b;
        String str = jVarG.f319512a;
        if (z16) {
            jVarG.f319514c = Long.valueOf(jVarG.f319513b.Init(i16, i17));
            m2.j(str, "init scoreHandle = " + jVarG.f319514c, null);
        } else {
            m2.e(str, "init error so load", null);
        }
        oh0.j jVarG2 = g();
        u uVar = sVar.f2683b.f2669d;
        byte[] bArr = (uVar == null || (gVar = uVar.f2686c) == null) ? null : gVar.f181696a;
        if (bArr == null) {
            bArr = new byte[0];
        }
        byte[] bArr2 = bArr;
        tg5.a aVar = this.f442832d;
        int[] iArrA = aVar != null ? aVar.a() : null;
        if (iArrA == null) {
            iArrA = new int[0];
        }
        int[] iArr = iArrA;
        jVarG2.getClass();
        Long l16 = jVarG2.f319514c;
        String str2 = jVarG2.f319512a;
        if (l16 != null) {
            iSentSongInfo = jVarG2.f319513b.SentSongInfo(l16.longValue(), bArr2, bArr2.length, iArr, iArr.length);
            m2.j(str2, "setSongInfo res = " + iSentSongInfo, null);
        } else {
            m2.j(str2, "setSongInfo scoreHandle invalid", null);
            iSentSongInfo = -1;
        }
        m2.j(this.f442829a, "checkInitScore res: " + iSentSongInfo, null);
        this.f442836h = true;
        return iSentSongInfo;
    }

    public final oh0.j g() {
        return (oh0.j) ((oh5.n) this.f442839k).getValue();
    }

    @Override // y82.c
    public void setKeyShift(int i16) {
        f0 f0Var;
        oh0.j jVarG = g();
        Long l16 = jVarG.f319514c;
        String str = jVarG.f319512a;
        if (l16 != null) {
            m2.j(str, "setKeyShift res: " + jVarG.f319513b.SetToneChangeVal(l16.longValue(), i16), null);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.j(str, "setKeyShift scoreHandle invalid", null);
        }
    }
}
