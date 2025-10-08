package yh0;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import bv4.n0;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.google.android.gms.gcm.Task;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.setting.ui.setting.WaveAudioHAid;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.rtmp.ITXLivePlayListener;
import com.tencent.rtmp.TXLivePlayer;
import com.tencent.rtmp.ui.TXCloudVideoView;
import i90.p0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicBoolean;
import md2.k4;
import ri0.a2;
import s00.x0;
import x52.nl;

/* loaded from: classes13.dex */
public class s implements o, TXLivePlayer.ITXLivePlayVideoRenderListener, TXLivePlayer.ITXAudioRawDataListener {
    public final Object D;
    public int E;
    public int F;
    public Bitmap G;
    public final AtomicBoolean H;
    public Surface I;

    /* renamed from: J, reason: collision with root package name */
    public final b0 f436910J;
    public Handler K;
    public long L;
    public TXLivePlayer.TXLiteAVTexture M;
    public final Message N;
    public String P;
    public long Q;

    /* renamed from: r, reason: collision with root package name */
    public b f436922r;

    /* renamed from: w, reason: collision with root package name */
    public Context f436927w;

    /* renamed from: d, reason: collision with root package name */
    public String f436911d = "Finder.NewCustomRender" + hashCode();

    /* renamed from: e, reason: collision with root package name */
    public boolean f436912e = false;

    /* renamed from: f, reason: collision with root package name */
    public HandlerThread f436913f = null;

    /* renamed from: g, reason: collision with root package name */
    public q3 f436914g = null;

    /* renamed from: h, reason: collision with root package name */
    public q f436915h = null;

    /* renamed from: i, reason: collision with root package name */
    public ai0.b f436916i = null;

    /* renamed from: m, reason: collision with root package name */
    public WeakReference f436917m = null;

    /* renamed from: n, reason: collision with root package name */
    public TXCloudVideoView f436918n = null;

    /* renamed from: o, reason: collision with root package name */
    public d0 f436919o = null;

    /* renamed from: p, reason: collision with root package name */
    public xm4.c f436920p = null;

    /* renamed from: q, reason: collision with root package name */
    public SurfaceTexture f436921q = null;

    /* renamed from: s, reason: collision with root package name */
    public long f436923s = -1;

    /* renamed from: t, reason: collision with root package name */
    public RectF[] f436924t = null;

    /* renamed from: u, reason: collision with root package name */
    public boolean f436925u = false;

    /* renamed from: v, reason: collision with root package name */
    public boolean f436926v = false;

    /* renamed from: x, reason: collision with root package name */
    public ITXLivePlayListener f436928x = null;

    /* renamed from: y, reason: collision with root package name */
    public RectF f436929y = new RectF(-1.0f, -1.0f, -1.0f, -1.0f);

    /* renamed from: z, reason: collision with root package name */
    public final RectF f436930z = new RectF(-1.0f, -1.0f, -1.0f, -1.0f);
    public int A = 0;
    public int B = 1;
    public int C = 0;

    public s(Context context) {
        this.f436922r = null;
        Object obj = new Object();
        this.D = obj;
        this.E = 0;
        this.F = 0;
        this.G = null;
        this.H = new AtomicBoolean(false);
        this.I = null;
        this.f436910J = new b0();
        this.M = null;
        this.N = Message.obtain();
        this.P = "";
        this.Q = 0L;
        this.f436927w = context;
        this.K = new Handler(Looper.getMainLooper());
        synchronized (obj) {
            this.f436922r = new b();
        }
    }

    @Override // yh0.o
    public void C(TXCloudVideoView tXCloudVideoView, c0 c0Var) {
        m2.j(this.f436911d, "setPlayerView glRootView = " + tXCloudVideoView + " listener = " + c0Var, null);
        this.f436919o = c0Var == null ? null : new d0(c0Var, tXCloudVideoView.hashCode());
        if (tXCloudVideoView == null) {
            this.f436918n = null;
            return;
        }
        ai0.b bVar = this.f436916i;
        if (bVar != null && ((ai0.a) bVar).a()) {
            ai0.b bVar2 = this.f436916i;
            if (((ai0.a) bVar2).f3630j == tXCloudVideoView && bVar2.t(tXCloudVideoView)) {
                m2.j(this.f436911d, "setPlayerView repeat setView: " + tXCloudVideoView, null);
                return;
            }
        }
        m2.j(this.f436911d, "setPlayerView check surface render = " + this.f436916i, null);
        ai0.b bVar3 = this.f436916i;
        if (bVar3 != null) {
            bVar3.reset();
        }
        if (tXCloudVideoView.getF64624g() != null) {
            this.f436916i = new ai0.e(this);
        } else {
            this.f436916i = new ai0.h(this);
        }
        ai0.b bVar4 = this.f436916i;
        int i16 = this.A;
        int i17 = this.B;
        int i18 = this.C;
        ai0.a aVar = (ai0.a) bVar4;
        aVar.f3625e = i16;
        aVar.f3626f = i17;
        aVar.f3627g = i18;
        bVar4.u(tXCloudVideoView);
        this.f436918n = tXCloudVideoView;
        j(1000, 1000, null);
        m2.j(this.f436911d, "setPlayerView finish check surface render = " + this.f436916i, null);
    }

    @Override // yh0.o
    public void D2(sm0.a aVar) {
        b bVar = this.f436922r;
        if (bVar != null) {
            if (aVar != null) {
                ((a2) aVar).e(this.f436914g);
            }
            bVar.P = aVar;
        }
    }

    @Override // yh0.o
    public TXCloudVideoView G0() {
        return this.f436918n;
    }

    @Override // yh0.o
    public void J1(RectF rectF) {
        this.f436929y = rectF;
        b bVar = this.f436922r;
        if (bVar != null) {
            bVar.s(rectF);
        }
    }

    @Override // yh0.o
    public void K1(SurfaceTexture surfaceTexture) {
        this.f436921q = surfaceTexture;
    }

    @Override // yh0.o
    public void P3(int i16) {
        this.A = i16;
        this.f436926v = false;
        ai0.b bVar = this.f436916i;
        if (bVar != null) {
            ((ai0.a) bVar).f3625e = i16;
        }
        b bVar2 = this.f436922r;
        if (bVar2 != null) {
            if (i16 == 1) {
                bVar2.m(this.f436927w);
            } else {
                bVar2.z(this.f436927w);
            }
        }
        if (this.A == 2) {
            this.f436912e = true;
        }
    }

    @Override // yh0.o
    public a V8() {
        return this.f436922r;
    }

    @Override // yh0.o
    public void X8(RectF[] rectFArr) {
        this.f436924t = rectFArr;
        b bVar = this.f436922r;
        if (bVar != null) {
            bVar.u(rectFArr);
        }
    }

    public boolean a(b bVar, Object obj) {
        if (bVar == null || !bVar.f436857w || !bVar.w(obj)) {
            return false;
        }
        b(bVar);
        this.f436926v = false;
        return true;
    }

    public void b(b bVar) {
        Context context;
        if (bVar == null || !bVar.f436857w) {
            return;
        }
        try {
            bVar.p();
            xm4.c cVar = this.f436920p;
            if (cVar != null) {
                cVar.a();
                this.f436920p = null;
            }
            bVar.y();
            if (this.A == 1 && (context = this.f436927w) != null) {
                bVar.z(context);
            }
            synchronized (this.D) {
                if (this.f436922r == bVar) {
                    this.f436922r = null;
                    this.f436926v = false;
                } else {
                    m2.s(this.f436911d, "mCustomGLRenderImp != customGLRenderImp", null);
                }
            }
        } catch (Exception unused) {
            m2.e(this.f436911d, "destroyInternal error", null);
            synchronized (this.D) {
                if (this.f436922r == bVar) {
                    this.f436922r = null;
                    this.f436926v = false;
                } else {
                    m2.s(this.f436911d, "mCustomGLRenderImp != customGLRenderImp", null);
                }
            }
        }
    }

    public final ai0.b c() {
        ai0.b bVar = this.f436916i;
        if (bVar != null && ((ai0.a) bVar).a()) {
            return this.f436916i;
        }
        WeakReference weakReference = this.f436917m;
        ai0.b bVar2 = weakReference != null ? (ai0.b) weakReference.get() : null;
        if (bVar2 == null || !((ai0.a) bVar2).a()) {
            return null;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return bVar2;
    }

    public void d() {
        k();
        this.I = null;
        synchronized (this) {
            String str = this.f436911d;
            int i16 = wd5.i.f391268b;
            HandlerThread handlerThreadA = wd5.f.a(str, 10);
            this.f436913f = handlerThreadA;
            handlerThreadA.start();
            m2.j(this.f436911d, "CustomRender mGLThread start " + this.f436913f.isAlive(), null);
            this.f436914g = new q3(this.f436913f.getLooper());
            this.f436915h = new q(this.f436913f.getLooper(), this);
        }
    }

    public void e() {
        this.f436925u = true;
        m2.j(this.f436911d, "startPlay surfaceRender = " + this.f436916i, null);
        boolean zCa = ((up3.t) ((p0) n0.c(p0.class))).Ca();
        int iFa = ((up3.t) ((p0) n0.c(p0.class))).fa();
        int iGa = ((up3.t) ((p0) n0.c(p0.class))).ga();
        ((v4) ((x0) n0.c(x0.class))).getClass();
        k4 k4Var = k4.f304092a;
        int iBa = 0;
        boolean z16 = ((Number) ((o32.g) ((oh5.n) nl.Q2).getValue()).p()).intValue() == 1;
        ((up3.t) ((p0) n0.c(p0.class))).getClass();
        if (zCa && z16) {
            this.L = ((up3.t) ((p0) n0.c(p0.class))).aa();
            iBa = ((up3.t) ((p0) n0.c(p0.class))).Ba(this.L, iFa, iGa, 3, 48000, 2);
        }
        m2.j(this.f436911d, "WaveHAid, enable:%s, type:%s, device:%s, result:%s", Boolean.valueOf(zCa), Integer.valueOf(iFa), Integer.valueOf(iGa), Integer.valueOf(iBa));
        ai0.b bVar = this.f436916i;
        if (bVar != null) {
            bVar.startPlay();
        }
    }

    @Override // yh0.o
    public void f(boolean z16) {
        g(z16);
        synchronized (this.D) {
            if (this.f436915h != null) {
                this.f436923s = this.f436913f.getId();
            }
        }
    }

    public void finalize() {
        m2.j(this.f436911d, "finalize", null);
        k();
        this.K.removeCallbacksAndMessages(null);
        this.K = null;
        this.f436927w = null;
        this.f436928x = null;
        this.f436918n = null;
        this.f436916i = null;
        this.f436917m = null;
        this.f436921q = null;
        this.L = 0L;
    }

    public void g(boolean z16) {
        this.f436925u = false;
        m2.j(this.f436911d, "stopPlay clearLastFrame = " + z16 + " surfaceRender = " + this.f436916i, null);
        ai0.b bVar = this.f436916i;
        if (bVar != null) {
            bVar.stopPlay(z16);
        }
        if (z16) {
            this.f436918n = null;
            this.f436919o = null;
        }
        this.f436917m = null;
        if (this.L != 0) {
            ((up3.t) ((p0) n0.c(p0.class))).da(this.L);
            this.L = 0L;
        }
    }

    public void h(b bVar, Surface surface) {
        b(bVar);
        this.f436926v = false;
    }

    @Override // yh0.o
    public Bitmap h8(Bitmap.Config config) {
        int i16;
        int i17;
        ai0.b bVar = this.f436916i;
        if (bVar != null && (bVar instanceof ai0.h)) {
            if (((ai0.a) bVar).f3630j == null || ((ai0.a) bVar).f3630j.getVideoView() == null) {
                return null;
            }
            return ((ai0.a) this.f436916i).f3630j.getVideoView().getBitmap();
        }
        AtomicBoolean atomicBoolean = this.H;
        if (!atomicBoolean.get() && (i16 = this.E) != 0 && (i17 = this.F) != 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            arrayList.add(Integer.valueOf(i16));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/live/core/core/postprocessor/customrender/NewCustomRender", "getSurfaceViewFrameBitmap", "(Landroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/live/core/core/postprocessor/customrender/NewCustomRender", "getSurfaceViewFrameBitmap", "(Landroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            this.G = bitmapCreateBitmap;
            if (atomicBoolean.compareAndSet(false, true)) {
                this.Q = System.currentTimeMillis();
                j(1000, 1000, null);
            }
        }
        return this.G;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i16 = message.what;
        if (i16 != 2) {
            if (i16 == 3) {
                Object obj = message.obj;
                if (obj instanceof b) {
                    b((b) obj);
                }
                m2.j(this.f436911d, "MSG_DESTROY", null);
                return false;
            }
            if (i16 != 1000) {
                return false;
            }
        }
        this.N.copyFrom(message);
        i((TXLivePlayer.TXLiteAVTexture) message.obj);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0138 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0162  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(com.tencent.rtmp.TXLivePlayer.TXLiteAVTexture r33) {
        /*
            Method dump skipped, instructions count: 953
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yh0.s.i(com.tencent.rtmp.TXLivePlayer$TXLiteAVTexture):void");
    }

    public void j(int i16, int i17, TXLivePlayer.TXLiteAVTexture tXLiteAVTexture) {
        if (tXLiteAVTexture == null && (tXLiteAVTexture = (TXLivePlayer.TXLiteAVTexture) this.N.obj) == null) {
            return;
        }
        synchronized (this) {
            q qVar = this.f436915h;
            if (qVar != null) {
                if (i17 != 0) {
                    qVar.removeMessages(i17);
                }
                this.f436915h.obtainMessage(i16, tXLiteAVTexture).sendToTarget();
            }
        }
    }

    public void k() {
        synchronized (this) {
            HandlerThread handlerThread = this.f436913f;
            if (handlerThread != null && handlerThread.isAlive()) {
                this.f436913f.quitSafely();
                m2.j(this.f436911d, "CustomRender mGLThread quit", null);
            }
            this.f436914g = null;
            this.f436915h = null;
            this.f436913f = null;
        }
    }

    @Override // yh0.o
    public void l(int i16, int i17) {
        ai0.b bVarC = c();
        if (bVarC != null) {
            bVarC.l(i16, i17);
        }
    }

    @Override // yh0.o
    public void n(Surface surface, int i16, int i17) {
        if (surface != null) {
            this.f436916i = new ai0.c(this, surface, i16, i17);
            m2.j(this.f436911d, "setOutsideSurface " + surface, null);
        }
    }

    @Override // com.tencent.rtmp.TXLivePlayer.ITXAudioRawDataListener
    public void onAudioInfoChanged(int i16, int i17, int i18) {
    }

    @Override // com.tencent.rtmp.TXLivePlayer.ITXAudioRawDataListener
    public void onPcmDataAvailable(byte[] bArr, long j16) {
        if (this.L == 0 || bArr.length <= 0) {
            return;
        }
        int length = bArr.length / 2;
        byte[] bArr2 = new byte[bArr.length];
        p0 p0Var = (p0) n0.c(p0.class);
        long j17 = this.L;
        ((up3.t) p0Var).getClass();
        if (WaveAudioHAid.Process(j17, bArr, bArr2, length) == 0) {
            System.arraycopy(bArr2, 0, bArr, 0, bArr.length);
        }
    }

    @Override // com.tencent.rtmp.TXLivePlayer.ITXLivePlayVideoRenderListener
    public void onRenderVideoFrame(TXLivePlayer.TXLiteAVTexture tXLiteAVTexture) {
        int i16;
        TXLivePlayer.TXLiteAVTexture tXLiteAVTexture2 = tXLiteAVTexture;
        int i17 = tXLiteAVTexture2.width;
        int i18 = tXLiteAVTexture2.height;
        if (this.E != i17 || this.F != i18) {
            this.E = i17;
            this.F = i18;
        }
        ai0.b bVar = this.f436916i;
        if (bVar != null) {
            bVar.v(i17, i18);
        }
        b0 b0Var = this.f436910J;
        b0Var.getClass();
        TXLivePlayer.TXLiteAVTexture tXLiteAVTexture3 = b0Var.f436861a;
        if (tXLiteAVTexture3 == null || !kotlin.jvm.internal.o.b(tXLiteAVTexture3.eglContext, tXLiteAVTexture2.eglContext)) {
            TXLivePlayer.TXLiteAVTexture tXLiteAVTexture4 = new TXLivePlayer.TXLiteAVTexture();
            tXLiteAVTexture4.eglContext = tXLiteAVTexture2.eglContext;
            b0Var.f436861a = tXLiteAVTexture4;
        }
        TXLivePlayer.TXLiteAVTexture tXLiteAVTexture5 = b0Var.f436861a;
        if (tXLiteAVTexture5 != null && ((i16 = tXLiteAVTexture5.textureId) == 0 || tXLiteAVTexture5.width != tXLiteAVTexture2.width || tXLiteAVTexture5.height != tXLiteAVTexture2.height)) {
            if (i16 != 0) {
                um0.g gVar = um0.i.f374260a;
                GLES20.glDeleteTextures(1, new int[]{i16}, 0);
                m2.j("SingleTextureCache", "checkResetCache deleteTexture:" + tXLiteAVTexture5.textureId, null);
            }
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            int i19 = iArr[0];
            GLES20.glBindTexture(3553, i19);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glTexParameteri(3553, Task.EXTRAS_LIMIT_BYTES, 9729);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            GLES20.glTexImage2D(3553, 0, NativeBitmapStruct.GLFormat.GL_RGBA, tXLiteAVTexture2.width, tXLiteAVTexture2.height, 0, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
            GLES20.glBindTexture(3553, 0);
            tXLiteAVTexture5.textureId = i19;
            tXLiteAVTexture5.width = tXLiteAVTexture2.width;
            tXLiteAVTexture5.height = tXLiteAVTexture2.height;
            tXLiteAVTexture5.eglContext = tXLiteAVTexture2.eglContext;
            m2.j("SingleTextureCache", "checkResetCache newTextureId:" + i19 + ", width:" + tXLiteAVTexture5.width + ", height:" + tXLiteAVTexture5.height + ", eglContext:" + tXLiteAVTexture5.eglContext, null);
        }
        TXLivePlayer.TXLiteAVTexture tXLiteAVTexture6 = b0Var.f436861a;
        if (tXLiteAVTexture6 != null) {
            int i26 = tXLiteAVTexture6.textureId;
            int i27 = tXLiteAVTexture2.textureId;
            int i28 = tXLiteAVTexture2.width;
            int i29 = tXLiteAVTexture2.height;
            int[] iArr2 = new int[1];
            GLES20.glGenFramebuffers(1, iArr2, 0);
            GLES20.glBindFramebuffer(36160, iArr2[0]);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, i27, 0);
            if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glDeleteFramebuffers(1, iArr2, 0);
                m2.j("SingleTextureCache", "GL_FRAMEBUFFER_COMPLETE failed.", null);
            } else {
                GLES20.glBindTexture(3553, i26);
                GLES20.glCopyTexSubImage2D(3553, 0, 0, 0, 0, 0, i28, i29);
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glBindTexture(3553, 0);
                GLES20.glDeleteFramebuffers(1, iArr2, 0);
            }
        }
        TXLivePlayer.TXLiteAVTexture tXLiteAVTexture7 = b0Var.f436861a;
        if (tXLiteAVTexture7 != null) {
            tXLiteAVTexture2 = tXLiteAVTexture7;
        }
        GLES20.glFinish();
        j(2, 0, tXLiteAVTexture2);
    }

    @Override // yh0.o
    public void q(TXCloudVideoView tXCloudVideoView, int i16, int i17) {
        C(tXCloudVideoView, null);
        l(i16, i17);
    }

    @Override // yh0.o
    public void r7(RectF rectF) {
        this.f436930z.set(rectF);
        b bVar = this.f436922r;
        if (bVar != null) {
            bVar.t(rectF);
            j(1000, 1000, null);
        }
    }

    @Override // yh0.o
    public void s(boolean z16) {
        ai0.b bVar = this.f436916i;
        if (bVar != null) {
            bVar.s(z16);
        }
    }

    @Override // yh0.o
    public void s0(boolean z16) {
        b bVar = this.f436922r;
        if (bVar != null) {
            bVar.v(z16);
        }
    }

    @Override // yh0.o
    public SurfaceTexture s5() {
        return this.f436921q;
    }

    @Override // yh0.o
    public void setPlayListener(ITXLivePlayListener iTXLivePlayListener) {
        m2.j(this.f436911d, "set listener " + iTXLivePlayListener, null);
        this.f436928x = iTXLivePlayListener;
    }

    @Override // yh0.o
    public void setRenderMode(int i16) {
        this.B = i16;
        ai0.b bVar = this.f436916i;
        if (bVar != null) {
            bVar.setRenderMode(i16);
        }
    }

    @Override // yh0.o
    public void setRenderRotation(int i16) {
        this.C = i16;
        ai0.b bVar = this.f436916i;
        if (bVar != null) {
            bVar.setRenderRotation(i16);
        }
    }

    @Override // yh0.o
    public void startPlay() {
        d();
        this.f436926v = false;
        e();
    }

    @Override // yh0.o
    public void stopPlay(boolean z16) {
        g(z16);
        b bVar = this.f436922r;
        synchronized (this.D) {
            if (this.f436915h != null) {
                this.f436923s = this.f436913f.getId();
            }
            if (bVar != null) {
                this.f436922r = null;
            }
            this.f436926v = false;
        }
        synchronized (this) {
            if (bVar != null) {
                q qVar = this.f436915h;
                if (qVar != null) {
                    qVar.obtainMessage(3, bVar).sendToTarget();
                }
                k();
            } else {
                k();
            }
        }
    }

    @Override // yh0.o
    public void w7(SurfaceTexture surfaceTexture, int i16, int i17) {
        if (surfaceTexture != null) {
            this.f436916i = new ai0.c(this, surfaceTexture, i16, i17);
            m2.j(this.f436911d, "setOutsideSurfaceTexture " + surfaceTexture, null);
        }
    }
}
