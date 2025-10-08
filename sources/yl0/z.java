package yl0;

import android.graphics.Matrix;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;
import android.util.Size;
import android.util.SizeF;
import androidx.camera.camera2.interop.Camera2CameraInfo;
import androidx.camera.core.Camera;
import androidx.camera.core.CameraControl;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.CameraState;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.Preview;
import androidx.camera.core.ZoomState;
import androidx.camera.extensions.ExtensionsManager;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.lifecycle.g0;
import androidx.lifecycle.k0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import oh5.f0;

/* loaded from: classes13.dex */
public final class z extends vl0.f implements k0 {
    public static final Size F = new Size(5000, 5000);
    public volatile Camera A;
    public final c0 B;
    public final a C;
    public boolean D;
    public di5.l E;

    /* renamed from: t, reason: collision with root package name */
    public final i2 f437626t;

    /* renamed from: u, reason: collision with root package name */
    public ProcessCameraProvider f437627u;

    /* renamed from: v, reason: collision with root package name */
    public ExtensionsManager f437628v;

    /* renamed from: w, reason: collision with root package name */
    public ma.a f437629w;

    /* renamed from: x, reason: collision with root package name */
    public ma.a f437630x;

    /* renamed from: y, reason: collision with root package name */
    public ImageCapture f437631y;

    /* renamed from: z, reason: collision with root package name */
    public Preview f437632z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(i2 stateFlow, int i16) {
        super(i16);
        kotlin.jvm.internal.o.g(stateFlow, "stateFlow");
        this.f437626t = stateFlow;
        this.B = new c0();
        this.C = new a();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object I(yl0.z r11, androidx.camera.core.CameraSelector r12, kotlin.coroutines.Continuation r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yl0.z.I(yl0.z, androidx.camera.core.CameraSelector, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object J(z zVar, Continuation continuation) {
        ql0.x xVar;
        Preview preview;
        ql0.y yVar = zVar.f384193g;
        f0 f0Var = f0.f319900a;
        if (yVar != null && (xVar = zVar.f384194h) != null && (preview = zVar.f437632z) != null) {
            preview.setSurfaceProvider(yVar, new r(yVar, zVar, xVar));
        }
        return f0Var;
    }

    @Override // vl0.f
    public void F(int i16) {
        this.f384197n.f4302e = i16;
        ql0.x xVar = this.f384194h;
        kotlin.jvm.internal.o.d(xVar);
        am0.j jVar = xVar.f337972m.f4314a;
        c0 c0Var = this.B;
        boolean zW = w();
        c0Var.f437548a.a(zW, i16, B().f4312a, B().f4313b, jVar.f4312a, jVar.f4313b);
        Matrix matrix = c0Var.f437549b;
        matrix.reset();
        matrix.setScale(zW ? -1.0f : 1.0f, 1.0f);
        matrix.setRotate(-i16, 0.5f, 0.5f);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0089 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object K(kotlin.coroutines.Continuation r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof yl0.d
            if (r0 == 0) goto L13
            r0 = r8
            yl0.d r0 = (yl0.d) r0
            int r1 = r0.f437554h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f437554h = r1
            goto L18
        L13:
            yl0.d r0 = new yl0.d
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f437552f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f437554h
            r3 = 2
            r4 = 1
            java.lang.String r5 = "MicroMsg.Camera.CameraXImpl"
            r6 = 0
            if (r2 == 0) goto L41
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r8)
            goto L8a
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L35:
            java.lang.Object r2 = r0.f437551e
            yl0.z r2 = (yl0.z) r2
            java.lang.Object r4 = r0.f437550d
            yl0.z r4 = (yl0.z) r4
            kotlin.ResultKt.throwOnFailure(r8)
            goto L60
        L41:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.String r8 = "buildCameraUsage"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r8, r6)
            androidx.camera.lifecycle.ProcessCameraProvider r8 = r7.f437627u
            if (r8 != 0) goto L6e
            ma.a r8 = r7.f437629w
            if (r8 == 0) goto L63
            r0.f437550d = r7
            r0.f437551e = r7
            r0.f437554h = r4
            java.lang.Object r8 = m3.s.a(r8, r0)
            if (r8 != r1) goto L5e
            return r1
        L5e:
            r2 = r7
            r4 = r2
        L60:
            androidx.camera.lifecycle.ProcessCameraProvider r8 = (androidx.camera.lifecycle.ProcessCameraProvider) r8
            goto L66
        L63:
            r2 = r7
            r4 = r2
            r8 = r6
        L66:
            r2.f437627u = r8
            java.lang.String r8 = "buildCameraUsage await provider init"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r8, r6)
            goto L6f
        L6e:
            r4 = r7
        L6f:
            java.lang.String r8 = "buildCameraUsage switch context start"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r8, r6)
            kotlinx.coroutines.o0 r8 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r8 = kotlinx.coroutines.internal.b0.f293133a
            yl0.e r2 = new yl0.e
            r2.<init>(r4, r6)
            r0.f437550d = r6
            r0.f437551e = r6
            r0.f437554h = r3
            java.lang.Object r8 = kotlinx.coroutines.l.g(r8, r2, r0)
            if (r8 != r1) goto L8a
            return r1
        L8a:
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: yl0.z.K(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void L() {
        ql0.y yVar = this.f384193g;
        if (yVar != null) {
            ((sl0.m) yVar).l("emitOpenError", new f(this, null));
        }
    }

    public final int M(CameraSelector cameraSelector, int i16) {
        ExtensionsManager extensionsManager = this.f437628v;
        boolean z16 = false;
        if (extensionsManager != null && extensionsManager.isExtensionAvailable(cameraSelector, i16)) {
            z16 = true;
        }
        return z16 ? 1 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void N() {
        /*
            Method dump skipped, instructions count: 657
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yl0.z.N():void");
    }

    @Override // vl0.i
    public Float a() {
        CameraControl cameraControl;
        Camera camera;
        CameraInfo cameraInfo;
        g0 zoomState;
        ZoomState zoomState2;
        Camera camera2 = this.A;
        if (camera2 != null && (cameraControl = camera2.getCameraControl()) != null && (camera = this.A) != null && (cameraInfo = camera.getCameraInfo()) != null && (zoomState = cameraInfo.getZoomState()) != null && (zoomState2 = (ZoomState) zoomState.getValue()) != null) {
            float maxZoomRatio = zoomState2.getMaxZoomRatio();
            ZoomState zoomState3 = (ZoomState) zoomState.getValue();
            if (zoomState3 != null) {
                float fMin = Math.min(maxZoomRatio, zoomState3.getZoomRatio() + 0.15f);
                m2.j("MicroMsg.Camera.CameraXImpl", "onZoomOut current:" + fMin + " max:" + maxZoomRatio, null);
                cameraControl.setZoomRatio(fMin);
                return Float.valueOf(fMin);
            }
        }
        return null;
    }

    @Override // vl0.i
    public Float b() {
        CameraControl cameraControl;
        Camera camera;
        CameraInfo cameraInfo;
        g0 zoomState;
        ZoomState zoomState2;
        Camera camera2 = this.A;
        if (camera2 != null && (cameraControl = camera2.getCameraControl()) != null && (camera = this.A) != null && (cameraInfo = camera.getCameraInfo()) != null && (zoomState = cameraInfo.getZoomState()) != null && (zoomState2 = (ZoomState) zoomState.getValue()) != null) {
            float minZoomRatio = zoomState2.getMinZoomRatio();
            ZoomState zoomState3 = (ZoomState) zoomState.getValue();
            if (zoomState3 != null) {
                float fMax = Math.max(minZoomRatio, zoomState3.getZoomRatio() - 0.15f);
                m2.j("MicroMsg.Camera.CameraXImpl", "onZoomIn current:" + fMax + " min:" + minZoomRatio, null);
                cameraControl.setZoomRatio(fMax);
                return Float.valueOf(fMax);
            }
        }
        return null;
    }

    @Override // vl0.h
    public int c(int i16) {
        am0.d dVar = this.f384197n;
        if (i16 == 1) {
            ql0.a aVar = ql0.a.f337915a;
            return ql0.a.f337919e.n(dVar.f4300c ? "key_ext_night_enable_back" : "key_ext_night_enable_front", 3);
        }
        if (i16 == 2) {
            ql0.a aVar2 = ql0.a.f337915a;
            return ql0.a.f337919e.n(dVar.f4300c ? "key_ext_bokeh_enable_back" : "key_ext_bokeh_enable_front", 3);
        }
        if (i16 != 3) {
            return 2;
        }
        ql0.a aVar3 = ql0.a.f337915a;
        return ql0.a.f337919e.n(dVar.f4300c ? "key_ext_hdr_enable_back" : "key_ext_hdr_enable_front", 3);
    }

    @Override // vl0.i
    public int d() {
        CameraInfo cameraInfo;
        Camera camera = this.A;
        if (camera == null || (cameraInfo = camera.getCameraInfo()) == null) {
            return 0;
        }
        return cameraInfo.getSensorRotationDegrees();
    }

    @Override // vl0.i
    public void e(boolean z16) {
        am0.b bVar = this.f384196m;
        boolean z17 = false;
        if (bVar != null && bVar.f4290b) {
            z17 = true;
        }
        m2.j("MicroMsg.Camera.CameraXImpl", "switchFlash >> " + z16 + ", " + this.f384200q + ", " + w() + ", " + z17, null);
        if (z17) {
            this.f384200q = z16;
            if (w()) {
                m2.j("MicroMsg.Camera.CameraXImpl", "switchFlash >> " + z16, null);
                ImageCapture imageCapture = this.f437631y;
                if (imageCapture == null) {
                    return;
                }
                imageCapture.setFlashMode(z16 ? 1 : 2);
            }
        }
    }

    @Override // vl0.h
    public Object f(int i16, Continuation continuation) {
        o0 o0Var = p1.f293214a;
        return kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new m(this, i16, null), continuation);
    }

    @Override // vl0.i
    public boolean g(float f16) {
        CameraControl cameraControl;
        m2.j("MicroMsg.Camera.CameraXImpl", "setZoomValue >> " + f16, null);
        Camera camera = this.A;
        if (camera == null || (cameraControl = camera.getCameraControl()) == null) {
            return false;
        }
        cameraControl.setZoomRatio(f16);
        return true;
    }

    @Override // vl0.i
    public Float getHorizontalViewAngle() {
        CameraInfo cameraInfo;
        Camera camera = this.A;
        if (camera != null && (cameraInfo = camera.getCameraInfo()) != null) {
            Camera2CameraInfo camera2CameraInfoFrom = Camera2CameraInfo.from(cameraInfo);
            kotlin.jvm.internal.o.f(camera2CameraInfoFrom, "from(...)");
            float[] fArr = (float[]) camera2CameraInfoFrom.getCameraCharacteristic(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS);
            SizeF sizeF = (SizeF) camera2CameraInfoFrom.getCameraCharacteristic(CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE);
            if (fArr != null) {
                if (!(fArr.length == 0) && sizeF != null) {
                    return Float.valueOf((float) Math.toDegrees(Math.atan(sizeF.getWidth() / (ph5.z.H(fArr) * 2.0d)) * 2.0d));
                }
            }
        }
        return null;
    }

    @Override // vl0.i
    public void h(float f16, float f17) {
        CameraControl cameraControl;
        FocusMeteringAction focusMeteringActionBuild = new FocusMeteringAction.Builder(this.B.createPoint(f16, f17)).setAutoCancelDuration(3L, TimeUnit.SECONDS).build();
        kotlin.jvm.internal.o.f(focusMeteringActionBuild, "build(...)");
        Camera camera = this.A;
        ma.a aVarStartFocusAndMetering = (camera == null || (cameraControl = camera.getCameraControl()) == null) ? null : cameraControl.startFocusAndMetering(focusMeteringActionBuild);
        if (aVarStartFocusAndMetering != null) {
            i iVar = new i(aVarStartFocusAndMetering);
            ql0.y yVar = this.f384193g;
            kotlin.jvm.internal.o.d(yVar);
            aVarStartFocusAndMetering.addListener(iVar, yVar);
        }
        this.C.b();
    }

    @Override // vl0.i
    public oh5.l k() {
        a aVar = this.C;
        Range range = aVar.f437533c;
        int i16 = aVar.f437534d;
        m2.j("MicroMsg.Camera.CameraXImpl", "getExpoData >> " + range + ", " + i16, null);
        return new oh5.l(range, Integer.valueOf(i16));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // vl0.f, vl0.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object l(int r17, int r18, int r19, boolean r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yl0.z.l(int, int, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // vl0.i
    public int m() {
        return 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // vl0.f, vl0.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object n(android.content.Context r17, androidx.lifecycle.y r18, ql0.x r19, ql0.y r20, kotlin.coroutines.Continuation r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yl0.z.n(android.content.Context, androidx.lifecycle.y, ql0.x, ql0.y, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // vl0.f, vl0.i
    public boolean needMirror() {
        return w();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // vl0.f, vl0.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object o(em0.f r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof yl0.j
            if (r0 == 0) goto L13
            r0 = r8
            yl0.j r0 = (yl0.j) r0
            int r1 = r0.f437571g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f437571g = r1
            goto L18
        L13:
            yl0.j r0 = new yl0.j
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f437569e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f437571g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3c
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2c
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5f
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            java.lang.Object r7 = r0.f437568d
            yl0.z r7 = (yl0.z) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4a
        L3c:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.f437568d = r6
            r0.f437571g = r5
            super.o(r7, r0)
            if (r3 != r1) goto L49
            return r1
        L49:
            r7 = r6
        L4a:
            kotlinx.coroutines.o0 r8 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r8 = kotlinx.coroutines.internal.b0.f293133a
            yl0.l r2 = new yl0.l
            r5 = 0
            r2.<init>(r7, r5)
            r0.f437568d = r5
            r0.f437571g = r4
            java.lang.Object r7 = kotlinx.coroutines.l.g(r8, r2, r0)
            if (r7 != r1) goto L5f
            return r1
        L5f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: yl0.z.o(em0.f, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        CameraState cameraState = (CameraState) obj;
        kotlin.jvm.internal.o.g(cameraState, "cameraState");
        int i16 = b.f437537a[cameraState.getType().ordinal()];
        int i17 = this.f384190d;
        if (i16 == 1) {
            m2.j("MicroMsg.Camera.CameraXImpl", "CameraState: Pending Open", null);
        } else if (i16 == 2) {
            m2.j("MicroMsg.Camera.CameraXImpl", "CameraState: Opening", null);
        } else if (i16 == 3) {
            m2.j("MicroMsg.Camera.CameraXImpl", "CameraState: Open", null);
            dm0.a.f214982a.b(i17, true);
            ql0.y yVar = this.f384193g;
            if (yVar != null) {
                ((sl0.m) yVar).l("emitZoomData", new g(this, null));
            }
        } else if (i16 == 4) {
            m2.j("MicroMsg.Camera.CameraXImpl", "CameraState: Closing", null);
        } else if (i16 == 5) {
            m2.j("MicroMsg.Camera.CameraXImpl", "CameraState: Closed", null);
        }
        CameraState.StateError error = cameraState.getError();
        if (error != null) {
            switch (error.getCode()) {
                case 1:
                    m2.e("MicroMsg.Camera.CameraXImpl", "Max cameras in use", null);
                    dm0.a.f214982a.b(i17, false);
                    L();
                    break;
                case 2:
                    m2.e("MicroMsg.Camera.CameraXImpl", "Camera in use", null);
                    dm0.a.f214982a.b(i17, false);
                    L();
                    break;
                case 3:
                    m2.e("MicroMsg.Camera.CameraXImpl", "Other recoverable error", null);
                    dm0.a.f214982a.b(i17, false);
                    L();
                    break;
                case 4:
                    m2.e("MicroMsg.Camera.CameraXImpl", "Stream config error", null);
                    dm0.a.f214982a.b(i17, false);
                    L();
                    break;
                case 5:
                    m2.e("MicroMsg.Camera.CameraXImpl", "Camera disabled", null);
                    break;
                case 6:
                    m2.e("MicroMsg.Camera.CameraXImpl", "Fatal error", null);
                    break;
                case 7:
                    m2.e("MicroMsg.Camera.CameraXImpl", "Do not disturb mode enabled", null);
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // vl0.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object p(java.lang.Boolean r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof yl0.t
            if (r0 == 0) goto L13
            r0 = r12
            yl0.t r0 = (yl0.t) r0
            int r1 = r0.f437606h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f437606h = r1
            goto L18
        L13:
            yl0.t r0 = new yl0.t
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.f437604f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f437606h
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            r5 = 3
            r6 = 2
            java.lang.String r7 = "MicroMsg.Camera.CameraXImpl"
            r8 = 0
            if (r2 == 0) goto L53
            if (r2 == r4) goto L47
            if (r2 == r6) goto L3f
            if (r2 != r5) goto L37
            java.lang.Object r11 = r0.f437602d
            yl0.z r11 = (yl0.z) r11
            kotlin.ResultKt.throwOnFailure(r12)
            goto Lb7
        L37:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3f:
            java.lang.Object r11 = r0.f437602d
            yl0.z r11 = (yl0.z) r11
            kotlin.ResultKt.throwOnFailure(r12)
            goto La7
        L47:
            java.lang.Object r11 = r0.f437603e
            ql0.x r11 = (ql0.x) r11
            java.lang.Object r2 = r0.f437602d
            yl0.z r2 = (yl0.z) r2
            kotlin.ResultKt.throwOnFailure(r12)
            goto L99
        L53:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r2 = "startPreview backCamera:"
            r12.<init>(r2)
            r12.append(r11)
            java.lang.String r12 = r12.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r7, r12, r8)
            ql0.x r12 = r10.f384194h
            if (r12 != 0) goto L72
            java.lang.String r11 = "glEnvBuilder is null"
            com.tencent.mm.sdk.platformtools.m2.e(r7, r11, r8)
            return r3
        L72:
            am0.d r2 = r10.f384197n
            boolean r9 = r2.f4303f
            if (r9 == 0) goto L8c
            boolean r9 = r10.w()
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            boolean r11 = kotlin.jvm.internal.o.b(r11, r9)
            if (r11 == 0) goto L8c
            java.lang.String r11 = "camerax already started"
            com.tencent.mm.sdk.platformtools.m2.s(r7, r11, r8)
            return r3
        L8c:
            r0.f437602d = r10
            r0.f437603e = r12
            r0.f437606h = r4
            r2.f4303f = r4
            if (r3 != r1) goto L97
            return r1
        L97:
            r2 = r10
            r11 = r12
        L99:
            r0.f437602d = r2
            r0.f437603e = r8
            r0.f437606h = r6
            java.lang.Object r11 = r11.j(r0)
            if (r11 != r1) goto La6
            return r1
        La6:
            r11 = r2
        La7:
            java.lang.String r12 = "makeSureEnvSetup finish"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r12, r8)
            r0.f437602d = r11
            r0.f437606h = r5
            java.lang.Object r12 = r11.K(r0)
            if (r12 != r1) goto Lb7
            return r1
        Lb7:
            r12 = 0
            r11.D = r12
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: yl0.z.p(java.lang.Boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // vl0.f, vl0.i
    public boolean q() {
        ProcessCameraProvider processCameraProvider = this.f437627u;
        if (processCameraProvider != null) {
            return processCameraProvider.hasCamera(CameraSelector.DEFAULT_BACK_CAMERA);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // vl0.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object r(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof yl0.u
            if (r0 == 0) goto L13
            r0 = r6
            yl0.u r0 = (yl0.u) r0
            int r1 = r0.f437609f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f437609f = r1
            goto L18
        L13:
            yl0.u r0 = new yl0.u
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f437607d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f437609f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4c
        L27:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            am0.d r6 = r5.f384197n
            boolean r2 = r6.f4300c
            r2 = r2 ^ r3
            r6.f4300c = r2
            kotlinx.coroutines.o0 r6 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r6 = kotlinx.coroutines.internal.b0.f293133a
            yl0.w r2 = new yl0.w
            r4 = 0
            r2.<init>(r5, r4)
            r0.f437609f = r3
            java.lang.Object r6 = kotlinx.coroutines.l.g(r6, r2, r0)
            if (r6 != r1) goto L4c
            return r1
        L4c:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: yl0.z.r(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // vl0.i
    public void setLightTorch(boolean z16) {
        Camera camera;
        CameraControl cameraControl;
        am0.b bVar = this.f384196m;
        boolean z17 = false;
        if (bVar != null && bVar.f4290b) {
            z17 = true;
        }
        m2.j("MicroMsg.Camera.CameraXImpl", "setRecordStatus >> " + z17 + ' ' + this.f384200q + ' ' + w() + ' ' + z16, null);
        if (!z17 || !w() || (camera = this.A) == null || (cameraControl = camera.getCameraControl()) == null) {
            return;
        }
        cameraControl.enableTorch(z16);
    }

    @Override // vl0.f, vl0.i
    public boolean u() {
        ProcessCameraProvider processCameraProvider = this.f437627u;
        if (processCameraProvider != null) {
            return processCameraProvider.hasCamera(CameraSelector.DEFAULT_FRONT_CAMERA);
        }
        return false;
    }

    @Override // vl0.i
    public void v(int i16) {
        m2.j("MicroMsg.Camera.CameraXImpl", "onLargeExpo >> " + i16, null);
        a aVar = this.C;
        aVar.getClass();
        m2.j("MicroMsg.CameraXExpoHelper", "enlargeExpoDuration >> " + i16 + ", " + aVar.f437532b + ", " + aVar.f437533c, null);
        Range range = aVar.f437533c;
        if (range != null) {
            Integer numValueOf = range.contains((Range) Integer.valueOf(aVar.f437532b + i16)) ? Integer.valueOf(aVar.f437532b + i16) : (Integer) range.getUpper();
            int i17 = aVar.f437532b;
            if (numValueOf != null && numValueOf.intValue() == i17) {
                return;
            }
            kotlin.jvm.internal.o.d(numValueOf);
            aVar.f437532b = numValueOf.intValue();
            m2.j("MicroMsg.CameraXExpoHelper", "enlarge after >> " + aVar.f437532b, null);
            aVar.c(aVar.f437532b);
        }
    }

    @Override // vl0.i
    public void x(int i16) {
        m2.j("MicroMsg.Camera.CameraXImpl", "onReduceExpo >> " + i16, null);
        a aVar = this.C;
        aVar.getClass();
        m2.j("MicroMsg.CameraXExpoHelper", "reduceExpoDuration >> " + i16 + ", " + aVar.f437532b + ", " + aVar.f437533c, null);
        Range range = aVar.f437533c;
        if (range != null) {
            Integer numValueOf = range.contains((Range) Integer.valueOf(aVar.f437532b - i16)) ? Integer.valueOf(aVar.f437532b - i16) : (Integer) range.getLower();
            int i17 = aVar.f437532b;
            if (numValueOf != null && i17 == numValueOf.intValue()) {
                return;
            }
            kotlin.jvm.internal.o.d(numValueOf);
            aVar.f437532b = numValueOf.intValue();
            m2.j("MicroMsg.CameraXExpoHelper", "reduce after >> " + aVar.f437532b, null);
            aVar.c(aVar.f437532b);
        }
    }
}
