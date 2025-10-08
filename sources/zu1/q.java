package zu1;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import vn.i1;
import wk5.n0;

/* loaded from: classes13.dex */
public final class q extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final Surface f447520c;

    /* renamed from: d, reason: collision with root package name */
    public final String f447521d;

    /* renamed from: e, reason: collision with root package name */
    public i1 f447522e;

    /* renamed from: f, reason: collision with root package name */
    public MediaFormat f447523f;

    /* renamed from: g, reason: collision with root package name */
    public final fo.c f447524g;

    /* renamed from: h, reason: collision with root package name */
    public final String f447525h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f447526i;

    /* renamed from: j, reason: collision with root package name */
    public long f447527j;

    /* renamed from: k, reason: collision with root package name */
    public final HandlerThread f447528k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f447529l;

    /* renamed from: m, reason: collision with root package name */
    public final p f447530m;

    public q(String videoPath, int i16, Surface surface) {
        kotlin.jvm.internal.o.g(videoPath, "videoPath");
        kotlin.jvm.internal.o.g(surface, "surface");
        this.f447520c = surface;
        this.f447521d = "MicroMsg.EmojiMixVideoDecoderAsync";
        fo.c cVar = new fo.c();
        this.f447524g = cVar;
        this.f447525h = "";
        int i17 = wd5.i.f391268b;
        this.f447528k = wd5.f.a("EmojiMixVideoDecoderAsync_decodeThread", 5);
        this.f447529l = new Object();
        this.f447530m = new p(this);
        try {
            m2.j("MicroMsg.EmojiMixVideoDecoderAsync", "create decoder with path: ".concat(videoPath), null);
            cVar.k(videoPath);
            int iD = cVar.d();
            for (int i18 = 0; i18 < iD; i18++) {
                MediaFormat mediaFormatE = this.f447524g.e(i18);
                kotlin.jvm.internal.o.f(mediaFormatE, "getTrackFormat(...)");
                String string = mediaFormatE.getString("mime");
                kotlin.jvm.internal.o.d(string);
                if (n0.y(string, "video", false)) {
                    String string2 = mediaFormatE.getString("mime");
                    kotlin.jvm.internal.o.d(string2);
                    this.f447525h = string2;
                    this.f447523f = mediaFormatE;
                    m2.j(this.f447521d, "find video format " + this.f447523f + ", mime: " + string2, null);
                    this.f447524g.i(i18);
                    return;
                }
            }
        } catch (Exception e16) {
            m2.n(this.f447521d, e16, "init create extractor error", new Object[0]);
        }
    }

    public static final void d(q qVar, MediaCodec.BufferInfo bufferInfo) {
        m2.j(qVar.f447521d, "processDecodeBuffer pts: " + bufferInfo.presentationTimeUs + ", size: " + bufferInfo.size, null);
        di5.l lVar = qVar.f447471a;
        if (lVar != null) {
            lVar.invoke(Long.valueOf(bufferInfo.presentationTimeUs * 1000));
        }
        synchronized (qVar.f447529l) {
            try {
                qVar.f447529l.wait(3000L);
            } catch (Exception e16) {
                m2.n(qVar.f447521d, e16, "", new Object[0]);
            }
        }
    }

    @Override // zu1.a0
    public int a() {
        if (this.f447523f == null) {
            return -1;
        }
        String str = this.f447525h;
        if (x8.K0(str)) {
            return -1;
        }
        try {
            i1 i1VarC = i1.c(str);
            this.f447522e = i1VarC;
            i1VarC.a(this.f447523f, this.f447520c, null, 0);
            boolean zC = eo.h.c(23);
            p pVar = this.f447530m;
            if (zC) {
                HandlerThread handlerThread = this.f447528k;
                handlerThread.start();
                Handler handler = new Handler(handlerThread.getLooper());
                i1 i1Var = this.f447522e;
                if (i1Var != null) {
                    i1Var.f384831a.setCallback(pVar, handler);
                }
            } else {
                i1 i1Var2 = this.f447522e;
                if (i1Var2 != null) {
                    i1Var2.f384831a.setCallback(pVar);
                }
            }
            return 0;
        } catch (Exception e16) {
            m2.e(this.f447521d, "init decoder error " + e16.getMessage(), null);
            return -1;
        }
    }

    @Override // zu1.a0
    public void b(boolean z16) {
        if (z16) {
            return;
        }
        synchronized (this.f447529l) {
            try {
                this.f447529l.notifyAll();
            } catch (Exception e16) {
                m2.n(this.f447521d, e16, "", new Object[0]);
            }
        }
    }

    @Override // zu1.a0
    public void c() {
        i1 i1Var = this.f447522e;
        if (i1Var != null) {
            if (i1Var != null) {
                i1Var.x();
            }
        } else {
            di5.a aVar = this.f447472b;
            if (aVar != null) {
                aVar.invoke();
            }
        }
    }
}
