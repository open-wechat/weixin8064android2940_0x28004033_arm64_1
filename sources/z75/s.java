package z75;

import com.tencent.matrix.lifecycle.owners.ProcessUIResumedStateOwner;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.voipmp.ILinkVoIPFlutterFeature;
import com.tencent.tavkit.component.TAVExporter;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import u75.c4;
import u75.t2;

/* loaded from: classes13.dex */
public final class s implements pd4.d {

    /* renamed from: d */
    public final c4 f442645d;

    /* renamed from: e */
    public final kotlinx.coroutines.x0 f442646e;

    /* renamed from: f */
    public final kotlinx.coroutines.x0 f442647f;

    /* renamed from: g */
    public rd4.a f442648g;

    /* renamed from: h */
    public int f442649h;

    /* renamed from: i */
    public di5.p f442650i;

    /* renamed from: m */
    public ILinkVoIPFlutterFeature f442651m;

    /* renamed from: n */
    public volatile boolean f442652n;

    /* renamed from: o */
    public volatile boolean f442653o;

    /* renamed from: p */
    public w f442654p;

    /* renamed from: q */
    public int f442655q;

    public s(c4 renderLogic) {
        kotlin.jvm.internal.o.g(renderLogic, "renderLogic");
        this.f442645d = renderLogic;
        this.f442646e = kotlinx.coroutines.y0.a(p1.f293216c.plus(r3.a(null, 1, null)));
        this.f442647f = kotlinx.coroutines.y0.b();
        this.f442649h = -1;
    }

    public static /* synthetic */ boolean e(s sVar, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        return sVar.c(z16);
    }

    @Override // pd4.d
    public void Z(int i16, int i17) {
        m mVar = new m(i16, i17, this, null);
        if (this.f442649h >= 0) {
            kotlinx.coroutines.l.d(this.f442646e, null, null, new l(mVar, null), 3, null);
            return;
        }
        m2.e("MicroMsg.ILinkVoIPCameraHelper", "onCameraPreviewApply: cur mid id " + this.f442649h, null);
        this.f442650i = mVar;
    }

    public final void a(ILinkVoIPFlutterFeature iLinkVoIPFlutterFeature) {
        m2.j("MicroMsg.ILinkVoIPCameraHelper", "bindFlutterApi: " + iLinkVoIPFlutterFeature, null);
        this.f442651m = iLinkVoIPFlutterFeature;
        f();
    }

    public final boolean b() {
        rd4.a aVar = this.f442648g;
        boolean z16 = aVar != null ? aVar.f344468j : this.f442653o;
        m2.j("MicroMsg.ILinkVoIPCameraHelper", "cameraOn: " + z16 + ", switching " + this.f442652n, null);
        return z16 || this.f442652n;
    }

    public final boolean c(boolean z16) {
        m2.j("MicroMsg.ILinkVoIPCameraHelper", "startCamera: callFromResume " + z16, null);
        if (!z16 && !ProcessUIResumedStateOwner.INSTANCE.isForeground()) {
            m2.j("MicroMsg.ILinkVoIPCameraHelper", "startCamera: not in foreground, delay open cam", null);
            this.f442653o = true;
            return false;
        }
        if (this.f442648g != null) {
            m2.s("MicroMsg.ILinkVoIPCameraHelper", "startCamera: release capture first", null);
            rd4.a aVar = this.f442648g;
            if (aVar != null) {
                aVar.e();
            }
            this.f442648g = null;
        }
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        f0Var.f292775d = 1280;
        kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
        f0Var2.f292775d = TAVExporter.VIDEO_EXPORT_WIDTH;
        t2 t2Var = t2.f371180d;
        if (t2.f371190q) {
            f0Var.f292775d = 640;
            f0Var2.f292775d = 480;
        }
        kotlinx.coroutines.l.d(this.f442646e, null, null, new o(f0Var, f0Var2, this, null), 3, null);
        return true;
    }

    public final void f() {
        rd4.a aVar = this.f442648g;
        boolean z16 = aVar != null ? aVar.f344468j : false;
        boolean z17 = aVar != null ? aVar.f344459a : true;
        m2.j("MicroMsg.ILinkVoIPCameraHelper", "updateFlutterCameraState: camOn " + z16 + " faceCam " + z17 + ' ' + this.f442651m, null);
        kotlinx.coroutines.l.d(this.f442647f, null, null, new r(this, z16, z17, null), 3, null);
    }

    @Override // pd4.d
    public void r() {
        m2.e("MicroMsg.ILinkVoIPCameraHelper", "onCameraError: onCameraError", null);
    }
}
