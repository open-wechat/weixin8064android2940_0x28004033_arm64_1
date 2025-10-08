package zu1;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import vn.i1;
import wk5.n0;

/* loaded from: classes13.dex */
public final class o extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final Surface f447508c;

    /* renamed from: d, reason: collision with root package name */
    public final String f447509d;

    /* renamed from: e, reason: collision with root package name */
    public i1 f447510e;

    /* renamed from: f, reason: collision with root package name */
    public MediaFormat f447511f;

    /* renamed from: g, reason: collision with root package name */
    public final fo.c f447512g;

    /* renamed from: h, reason: collision with root package name */
    public final String f447513h;

    /* renamed from: i, reason: collision with root package name */
    public final long f447514i;

    /* renamed from: j, reason: collision with root package name */
    public final long f447515j;

    /* renamed from: k, reason: collision with root package name */
    public final int f447516k;

    /* renamed from: l, reason: collision with root package name */
    public final MediaCodec.BufferInfo f447517l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f447518m;

    public o(String videoPath, Surface surface) {
        kotlin.jvm.internal.o.g(videoPath, "videoPath");
        kotlin.jvm.internal.o.g(surface, "surface");
        this.f447508c = surface;
        this.f447509d = "MicroMsg.MixVideoDecoder";
        fo.c cVar = new fo.c();
        this.f447512g = cVar;
        this.f447513h = "";
        this.f447514i = 60000L;
        this.f447515j = 10000L;
        this.f447516k = 10;
        this.f447517l = new MediaCodec.BufferInfo();
        this.f447518m = new Object();
        try {
            m2.j("MicroMsg.MixVideoDecoder", "create decoder with path: ".concat(videoPath), null);
            cVar.k(videoPath);
            int iD = cVar.d();
            for (int i16 = 0; i16 < iD; i16++) {
                MediaFormat mediaFormatE = this.f447512g.e(i16);
                kotlin.jvm.internal.o.f(mediaFormatE, "getTrackFormat(...)");
                String string = mediaFormatE.getString("mime");
                kotlin.jvm.internal.o.d(string);
                if (n0.y(string, "video", false)) {
                    String string2 = mediaFormatE.getString("mime");
                    kotlin.jvm.internal.o.d(string2);
                    this.f447513h = string2;
                    this.f447511f = mediaFormatE;
                    String str = this.f447509d;
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append("find video format ");
                    MediaFormat mediaFormat = this.f447511f;
                    if (mediaFormat == null) {
                        kotlin.jvm.internal.o.o("mediaFormat");
                        throw null;
                    }
                    sb6.append(mediaFormat);
                    sb6.append(", mime: ");
                    sb6.append(string2);
                    m2.j(str, sb6.toString(), null);
                    this.f447512g.i(i16);
                    return;
                }
            }
        } catch (Exception e16) {
            m2.n(this.f447509d, e16, "init create extractor error", new Object[0]);
        }
    }

    @Override // zu1.a0
    public int a() {
        if (this.f447511f != null) {
            String str = this.f447513h;
            if (!x8.K0(str)) {
                try {
                    i1 i1VarC = i1.c(str);
                    this.f447510e = i1VarC;
                    MediaFormat mediaFormat = this.f447511f;
                    if (mediaFormat == null) {
                        kotlin.jvm.internal.o.o("mediaFormat");
                        throw null;
                    }
                    i1VarC.a(mediaFormat, this.f447508c, null, 0);
                    i1 i1Var = this.f447510e;
                    if (i1Var != null) {
                        i1Var.x();
                        return 0;
                    }
                    kotlin.jvm.internal.o.o("decoder");
                    throw null;
                } catch (Exception e16) {
                    m2.e(this.f447509d, "init decoder error " + e16.getMessage(), null);
                }
            }
        }
        return -1;
    }

    @Override // zu1.a0
    public void b(boolean z16) {
        if (z16) {
            return;
        }
        synchronized (this.f447518m) {
            try {
                this.f447518m.notifyAll();
            } catch (Exception e16) {
                m2.n(this.f447509d, e16, "", new Object[0]);
            }
        }
    }

    @Override // zu1.a0
    public void c() {
        ah0.v.m("EmojiMixVideoDecoder_decodeThread", true, new n(this));
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x0167, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean d() {
        /*
            Method dump skipped, instructions count: 384
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zu1.o.d():boolean");
    }
}
