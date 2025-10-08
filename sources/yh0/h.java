package yh0;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import android.view.TextureView;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.setting.ui.setting.WaveAudioHAid;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.rtmp.ITXLivePlayListener;
import com.tencent.rtmp.TXLivePlayer;
import com.tencent.rtmp.ui.TXCloudVideoView;
import com.tencent.wxmm.v2helper;
import i90.p0;
import java.util.concurrent.ThreadLocalRandom;
import md2.k4;
import ri0.a2;
import s00.x0;
import x52.nl;

/* loaded from: classes13.dex */
public class h implements o, TXLivePlayer.ITXLivePlayVideoRenderListener, TXLivePlayer.ITXAudioRawDataListener {
    public b A;
    public final Object C;
    public int D;
    public int E;
    public boolean F;
    public boolean G;
    public Context H;
    public ITXLivePlayListener I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f436867J;
    public boolean K;
    public RectF L;
    public RectF[] M;
    public int N;
    public long P;

    /* renamed from: r, reason: collision with root package name */
    public Surface f436879r;

    /* renamed from: y, reason: collision with root package name */
    public boolean f436886y;

    /* renamed from: d, reason: collision with root package name */
    public String f436868d = "CustomRender_" + hashCode();

    /* renamed from: e, reason: collision with root package name */
    public boolean f436869e = false;

    /* renamed from: f, reason: collision with root package name */
    public HandlerThread f436870f = null;

    /* renamed from: g, reason: collision with root package name */
    public q3 f436871g = null;

    /* renamed from: h, reason: collision with root package name */
    public g f436872h = null;

    /* renamed from: i, reason: collision with root package name */
    public TXCloudVideoView f436873i = null;

    /* renamed from: m, reason: collision with root package name */
    public TextureView f436874m = null;

    /* renamed from: n, reason: collision with root package name */
    public m f436875n = null;

    /* renamed from: o, reason: collision with root package name */
    public SurfaceTexture f436876o = null;

    /* renamed from: p, reason: collision with root package name */
    public SurfaceTexture f436877p = null;

    /* renamed from: q, reason: collision with root package name */
    public Surface f436878q = null;

    /* renamed from: s, reason: collision with root package name */
    public int f436880s = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f436881t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f436882u = 0;

    /* renamed from: v, reason: collision with root package name */
    public int f436883v = 0;

    /* renamed from: w, reason: collision with root package name */
    public xm4.c f436884w = null;

    /* renamed from: x, reason: collision with root package name */
    public SurfaceTexture f436885x = null;

    /* renamed from: z, reason: collision with root package name */
    public boolean f436887z = false;
    public long B = -1;

    public h(Context context) {
        this.f436886y = false;
        this.A = null;
        Object obj = new Object();
        this.C = obj;
        this.D = 1;
        this.E = 0;
        this.F = false;
        this.G = false;
        this.I = null;
        this.f436867J = false;
        this.K = false;
        this.L = new RectF(-1.0f, -1.0f, -1.0f, -1.0f);
        this.M = null;
        this.N = 0;
        this.H = context;
        this.f436886y = true;
        synchronized (obj) {
            this.A = new b();
        }
    }

    @Override // yh0.o
    public void C(TXCloudVideoView tXCloudVideoView, c0 c0Var) {
        TextureView videoView;
        TXCloudVideoView tXCloudVideoView2 = this.f436873i;
        if (tXCloudVideoView2 != null && tXCloudVideoView2 != tXCloudVideoView && (videoView = tXCloudVideoView2.getVideoView()) != null) {
            this.f436873i.removeView(videoView);
        }
        TXCloudVideoView tXCloudVideoView3 = this.f436873i;
        if ((tXCloudVideoView3 == null && tXCloudVideoView != null) || (tXCloudVideoView3 != null && !tXCloudVideoView3.equals(tXCloudVideoView))) {
            this.f436867J = false;
        }
        this.f436873i = tXCloudVideoView;
        if (tXCloudVideoView != null) {
            TextureView videoView2 = tXCloudVideoView.getVideoView();
            this.f436874m = videoView2;
            if (videoView2 == null) {
                this.f436874m = new TextureView(this.f436873i.getContext());
            }
            this.f436874m.setOpaque(false);
            this.f436874m.setTransform(new Matrix());
            this.f436874m.setScaleX(1.0f);
            this.f436874m.setScaleY(1.0f);
            this.f436874m.setRotation(0.0f);
            if (this.f436874m.getParent() != null && (this.f436874m.getParent() instanceof ViewGroup)) {
                ((ViewGroup) this.f436874m.getParent()).removeView(this.f436874m);
            }
            this.f436873i.addVideoView(this.f436874m);
        }
        TextureView textureView = this.f436874m;
        if (textureView != null && this.f436885x == null) {
            textureView.setSurfaceTextureListener(null);
        }
        if (this.f436874m.getWidth() != 0 && this.f436874m.getHeight() != 0) {
            this.f436876o = this.f436874m.getSurfaceTexture();
            this.f436880s = this.f436874m.getWidth();
            this.f436881t = this.f436874m.getHeight();
        }
        TextureView textureView2 = this.f436874m;
        if (textureView2 != null && this.N != 1) {
            this.f436880s = textureView2.getWidth();
            this.f436881t = this.f436874m.getHeight();
            m mVar = new m(this.f436874m);
            this.f436875n = mVar;
            mVar.f(this.f436882u, this.f436883v);
            this.f436875n.g(this.f436880s, this.f436881t);
            this.f436875n.b(this.D);
            this.f436875n.d(this.E % v2helper.VOIP_ENC_HEIGHT_LV1);
        }
        this.f436874m.setSurfaceTextureListener(new d(this));
        if (this.f436885x != null) {
            SurfaceTexture surfaceTexture = this.f436874m.getSurfaceTexture();
            SurfaceTexture surfaceTexture2 = this.f436885x;
            if (surfaceTexture == surfaceTexture2) {
                m2.j(this.f436868d, "not setSurfaceTexture old surfaceTexture " + this.f436874m.getSurfaceTexture() + ", new surfaceTexture " + this.f436885x, null);
                return;
            }
            try {
                this.f436874m.setSurfaceTexture(surfaceTexture2);
                this.f436876o = this.f436885x;
            } catch (Exception e16) {
                m2.j(this.f436868d, "setSurfaceTexture error " + e16, null);
                this.f436876o = this.f436874m.getSurfaceTexture();
            }
        }
    }

    @Override // yh0.o
    public void D2(sm0.a aVar) {
        b bVar = this.A;
        if (bVar != null) {
            if (aVar != null) {
                ((a2) aVar).e(this.f436871g);
            }
            bVar.P = aVar;
        }
    }

    @Override // yh0.o
    public TXCloudVideoView G0() {
        return null;
    }

    @Override // yh0.o
    public void J1(RectF rectF) {
        this.L = rectF;
        b bVar = this.A;
        if (bVar != null) {
            bVar.s(rectF);
        }
    }

    @Override // yh0.o
    public void K1(SurfaceTexture surfaceTexture) {
        this.f436885x = surfaceTexture;
    }

    @Override // yh0.o
    public void P3(int i16) {
        this.N = i16;
        this.G = false;
        b bVar = this.A;
        if (bVar != null) {
            if (i16 == 1) {
                bVar.m(this.H);
            } else {
                bVar.z(this.H);
            }
        }
        if (this.N == 2) {
            this.f436869e = true;
        }
    }

    @Override // yh0.o
    public a V8() {
        return this.A;
    }

    @Override // yh0.o
    public void X8(RectF[] rectFArr) {
        this.M = rectFArr;
        b bVar = this.A;
        if (bVar != null) {
            bVar.u(rectFArr);
        }
    }

    public boolean a(b bVar, Object obj) {
        if (bVar == null || !bVar.f436857w || !bVar.w(obj)) {
            return false;
        }
        m2.j(this.f436868d, "shared eglcontext changed!", null);
        b(bVar);
        this.G = false;
        return true;
    }

    public void b(b bVar) {
        Context context;
        if (bVar == null || !bVar.f436857w) {
            return;
        }
        try {
            bVar.p();
            xm4.c cVar = this.f436884w;
            if (cVar != null) {
                cVar.a();
                this.f436884w = null;
            }
            bVar.y();
            if (this.N == 1 && (context = this.H) != null) {
                bVar.z(context);
            }
            synchronized (this.C) {
                if (this.A == bVar) {
                    this.A = null;
                    this.G = false;
                } else {
                    m2.s(this.f436868d, "mCustomGLRenderImp != customGLRenderImp", null);
                }
            }
        } catch (Exception unused) {
            m2.e(this.f436868d, "destroyInternal error", null);
            synchronized (this.C) {
                if (this.A == bVar) {
                    this.A = null;
                    this.G = false;
                } else {
                    m2.s(this.f436868d, "mCustomGLRenderImp != customGLRenderImp", null);
                }
            }
        }
    }

    public void c() {
        i();
        this.K = true;
        synchronized (this) {
            String str = "GL.CustomRender_" + ThreadLocalRandom.current().nextInt(0, 10000);
            int i16 = wd5.i.f391268b;
            HandlerThread handlerThreadA = wd5.f.a(str, 10);
            this.f436870f = handlerThreadA;
            handlerThreadA.start();
            m2.j(this.f436868d, "CustomRender mGLThread start " + this.f436870f.isAlive() + " threadName = " + str + "@" + hashCode(), null);
            this.f436871g = new q3(this.f436870f.getLooper());
            this.f436872h = new g(this.f436870f.getLooper(), this);
        }
    }

    public void d() {
        this.F = true;
        this.f436886y = true;
        TXCloudVideoView tXCloudVideoView = this.f436873i;
        int iBa = 0;
        if (tXCloudVideoView != null) {
            tXCloudVideoView.clearLog();
            this.f436873i.setVisibility(0);
        }
        TextureView textureView = this.f436874m;
        if (textureView != null) {
            textureView.setVisibility(0);
        }
        boolean zCa = ((up3.t) ((p0) n0.c(p0.class))).Ca();
        int iFa = ((up3.t) ((p0) n0.c(p0.class))).fa();
        int iGa = ((up3.t) ((p0) n0.c(p0.class))).ga();
        ((v4) ((x0) n0.c(x0.class))).getClass();
        k4 k4Var = k4.f304092a;
        boolean z16 = ((Number) ((o32.g) ((oh5.n) nl.Q2).getValue()).p()).intValue() == 1;
        if (zCa && z16) {
            this.P = ((up3.t) ((p0) n0.c(p0.class))).aa();
            iBa = ((up3.t) ((p0) n0.c(p0.class))).Ba(this.P, iFa, iGa, 3, 48000, 2);
        }
        m2.j(this.f436868d, "WaveHAid, enable:%s, type:%s, device:%s, result:%s", Boolean.valueOf(zCa), Integer.valueOf(iFa), Integer.valueOf(iGa), Integer.valueOf(iBa));
    }

    public void e(boolean z16) {
        if (!this.f436887z || z16) {
            this.f436886y = false;
        } else {
            this.f436886y = true;
        }
        this.f436887z = false;
        this.F = false;
        this.f436867J = false;
        this.f436885x = null;
        if (z16) {
            TXCloudVideoView tXCloudVideoView = this.f436873i;
            if (tXCloudVideoView != null) {
                tXCloudVideoView.setVisibility(8);
            }
            TextureView textureView = this.f436874m;
            if (textureView != null) {
                textureView.setVisibility(8);
            }
        }
        if (this.P != 0) {
            ((up3.t) ((p0) n0.c(p0.class))).da(this.P);
            this.P = 0L;
        }
    }

    @Override // yh0.o
    public void f(boolean z16) {
        stopPlay(z16);
    }

    public void finalize() {
        i();
        this.H = null;
        this.I = null;
        this.P = 0L;
    }

    public void g(b bVar, SurfaceTexture surfaceTexture) {
        b(bVar);
        this.G = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(com.tencent.rtmp.TXLivePlayer.TXLiteAVTexture r13) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yh0.h.h(com.tencent.rtmp.TXLivePlayer$TXLiteAVTexture):void");
    }

    @Override // yh0.o
    public Bitmap h8(Bitmap.Config config) {
        return null;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i16 = message.what;
        if (i16 == 2) {
            h((TXLivePlayer.TXLiteAVTexture) message.obj);
            return false;
        }
        if (i16 != 3) {
            return false;
        }
        Object obj = message.obj;
        m2.j(this.f436868d, "MSG_DESTROY customRenderImpl = " + obj + " mCustomGLRenderImp = " + this.A, null);
        if (obj instanceof b) {
            b((b) obj);
        }
        m2.j(this.f436868d, "MSG_DESTROY", null);
        return false;
    }

    public void i() {
        synchronized (this) {
            HandlerThread handlerThread = this.f436870f;
            if (handlerThread != null && handlerThread.isAlive()) {
                this.f436870f.quitSafely();
                m2.j(this.f436868d, "CustomRender mGLThread quit", null);
            }
            this.f436871g = null;
            this.f436872h = null;
            this.f436870f = null;
        }
    }

    @Override // yh0.o
    public void l(int i16, int i17) {
        if (i16 == this.f436880s && i17 == this.f436881t) {
            return;
        }
        this.f436880s = i16;
        this.f436881t = i17;
        m mVar = this.f436875n;
        if (mVar == null || this.N == 1) {
            return;
        }
        mVar.g(i16, i17);
    }

    @Override // yh0.o
    public void n(Surface surface, int i16, int i17) {
        this.f436878q = surface;
        l(i16, i17);
    }

    @Override // com.tencent.rtmp.TXLivePlayer.ITXAudioRawDataListener
    public void onAudioInfoChanged(int i16, int i17, int i18) {
    }

    @Override // com.tencent.rtmp.TXLivePlayer.ITXAudioRawDataListener
    public void onPcmDataAvailable(byte[] bArr, long j16) {
        if (this.P == 0 || bArr.length <= 0) {
            return;
        }
        int length = bArr.length / 2;
        byte[] bArr2 = new byte[bArr.length];
        p0 p0Var = (p0) n0.c(p0.class);
        long j17 = this.P;
        ((up3.t) p0Var).getClass();
        if (WaveAudioHAid.Process(j17, bArr, bArr2, length) == 0) {
            System.arraycopy(bArr2, 0, bArr, 0, bArr.length);
        }
    }

    @Override // com.tencent.rtmp.TXLivePlayer.ITXLivePlayVideoRenderListener
    public void onRenderVideoFrame(TXLivePlayer.TXLiteAVTexture tXLiteAVTexture) {
        int i16 = tXLiteAVTexture.width;
        int i17 = tXLiteAVTexture.height;
        if (this.f436882u != i16 || this.f436883v != i17) {
            this.f436882u = i16;
            this.f436883v = i17;
            m mVar = this.f436875n;
            if (mVar != null && this.N != 1) {
                mVar.f(i16, i17);
            }
        }
        GLES20.glFinish();
        synchronized (this) {
            g gVar = this.f436872h;
            if (gVar != null) {
                gVar.obtainMessage(2, tXLiteAVTexture).sendToTarget();
            }
        }
    }

    @Override // yh0.o
    public void q(TXCloudVideoView tXCloudVideoView, int i16, int i17) {
        TXCloudVideoView tXCloudVideoView2 = this.f436873i;
        if ((tXCloudVideoView2 == null && tXCloudVideoView != null) || (tXCloudVideoView2 != null && !tXCloudVideoView2.equals(tXCloudVideoView))) {
            this.f436867J = false;
        }
        this.f436873i = tXCloudVideoView;
        if (tXCloudVideoView != null) {
            TextureView videoView = tXCloudVideoView.getVideoView();
            this.f436874m = videoView;
            if (videoView == null) {
                m2.e(this.f436868d, "switchPlayerViewImmediately, mTextureView is null!!", null);
                return;
            }
            videoView.setOpaque(false);
            this.f436874m.setTransform(new Matrix());
            this.f436874m.setScaleX(1.0f);
            this.f436874m.setScaleY(1.0f);
            this.f436874m.setRotation(0.0f);
            TextureView textureView = this.f436874m;
            if (textureView != null && this.f436885x == null) {
                textureView.setSurfaceTextureListener(null);
            }
            TextureView textureView2 = this.f436874m;
            if (textureView2 != null && this.N != 1) {
                this.f436880s = textureView2.getWidth();
                this.f436881t = this.f436874m.getHeight();
                m mVar = new m(this.f436874m);
                this.f436875n = mVar;
                mVar.f(this.f436882u, this.f436883v);
                this.f436875n.g(this.f436880s, this.f436881t);
                this.f436875n.b(this.D);
                this.f436875n.d(this.E % v2helper.VOIP_ENC_HEIGHT_LV1);
            }
            this.f436874m.setSurfaceTextureListener(new e(this));
        }
        SurfaceTexture surfaceTexture = this.f436874m.getSurfaceTexture();
        SurfaceTexture surfaceTexture2 = this.f436885x;
        if (surfaceTexture2 == null || surfaceTexture == surfaceTexture2) {
            this.f436876o = surfaceTexture;
        } else {
            try {
                this.f436874m.setSurfaceTexture(surfaceTexture2);
                this.f436876o = this.f436885x;
                this.f436885x = null;
            } catch (Exception e16) {
                m2.j(this.f436868d, "setSurfaceTexture error onSurfacetextureAvailable " + e16, null);
                this.f436876o = surfaceTexture;
            }
        }
        this.f436877p = null;
        this.f436878q = null;
        this.K = true;
        l(i16, i17);
    }

    @Override // yh0.o
    public void r7(RectF rectF) {
    }

    @Override // yh0.o
    public void s(boolean z16) {
        this.f436887z = z16;
    }

    @Override // yh0.o
    public void s0(boolean z16) {
        b bVar = this.A;
        if (bVar != null) {
            bVar.v(z16);
        }
    }

    @Override // yh0.o
    public SurfaceTexture s5() {
        return this.f436885x;
    }

    @Override // yh0.o
    public void setPlayListener(ITXLivePlayListener iTXLivePlayListener) {
        m2.j(this.f436868d, "set listener " + iTXLivePlayListener, null);
        this.I = iTXLivePlayListener;
    }

    @Override // yh0.o
    public void setRenderMode(int i16) {
        this.D = i16;
        m mVar = this.f436875n;
        if (mVar == null || this.N == 1) {
            return;
        }
        mVar.b(i16);
    }

    @Override // yh0.o
    public void setRenderRotation(int i16) {
        this.E = i16;
        m mVar = this.f436875n;
        if (mVar == null || this.N == 1) {
            return;
        }
        mVar.d(i16 % v2helper.VOIP_ENC_HEIGHT_LV1);
    }

    @Override // yh0.o
    public void startPlay() {
        c();
        this.G = false;
        d();
    }

    @Override // yh0.o
    public void stopPlay(boolean z16) {
        e(z16);
        b bVar = this.A;
        synchronized (this.C) {
            if (this.f436872h != null) {
                this.B = this.f436870f.getId();
            }
            if (bVar != null) {
                this.A = null;
            }
            this.G = false;
        }
        synchronized (this) {
            if (bVar != null) {
                g gVar = this.f436872h;
                if (gVar != null) {
                    gVar.obtainMessage(3, bVar).sendToTarget();
                }
            }
        }
        i();
    }

    @Override // yh0.o
    public void w7(SurfaceTexture surfaceTexture, int i16, int i17) {
        this.f436877p = surfaceTexture;
        l(i16, i17);
    }
}
