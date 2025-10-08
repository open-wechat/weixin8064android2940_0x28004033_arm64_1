package ym0;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.ImageReader;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Range;
import android.util.Size;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.wxmm.v2helper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.o;
import ph5.b0;
import ph5.c0;
import ph5.v;
import ph5.z;
import v63.s;
import v63.t;
import vn.g1;
import vn.v1;
import w63.y;

/* loaded from: classes13.dex */
public class j extends wm0.b {
    public final float A;
    public final Semaphore B;
    public CameraManager C;
    public CameraDevice D;
    public CaptureRequest.Builder E;
    public CameraCaptureSession F;
    public CaptureRequest G;
    public CameraCharacteristics H;
    public b I;

    /* renamed from: J */
    public Rect f437770J;
    public boolean K;
    public boolean L;
    public Surface M;
    public Rect N;
    public float[] O;
    public ImageReader P;
    public final h Q;
    public final f R;
    public int S;
    public final CameraCaptureSession.CaptureCallback T;
    public int U;

    /* renamed from: w */
    public boolean f437771w;

    /* renamed from: x */
    public boolean f437772x;

    /* renamed from: y */
    public final String f437773y;

    /* renamed from: z */
    public final String f437774z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.append(0, 90);
        sparseIntArray.append(1, 0);
        sparseIntArray.append(2, 270);
        sparseIntArray.append(3, 180);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context) {
        int i16;
        super(context);
        o.g(context, "context");
        this.f437771w = true;
        this.f437773y = "MicroMsg.CommonCamera2";
        this.f437774z = "MicroMsg.CommonCamera2.FoucsTag";
        this.A = 0.1f;
        this.B = new Semaphore(1);
        g1 g1Var = v1.f384941i;
        if ((g1Var == null || (i16 = g1Var.f384819u) == -1 || i16 != 1) ? false : true) {
            zm0.g gVar = new zm0.g(context);
            new Thread(new zm0.e(gVar, new zm0.f(gVar, d.f437765d))).start();
            c cVar = c.f437746a;
            c.f437751f = true;
            c.f437752g = false;
            c.f437753h = true;
            c.f437755j = true;
            c.f437756k = null;
            c.f437757l = 40;
            c.f437758m = 40;
            c.f437759n = false;
            c.f437761p = null;
        }
        this.Q = new h(this);
        this.R = new f(this);
        this.T = new g(this);
    }

    @Override // wm0.o
    public float[] A() {
        CameraCharacteristics cameraCharacteristics;
        if (this.O == null && (cameraCharacteristics = this.H) != null) {
            Float fValueOf = (Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
            if (fValueOf == null) {
                fValueOf = Float.valueOf(0.0f);
            }
            float f16 = 10;
            int iFloatValue = (int) (((((int) (fValueOf.floatValue() * f16)) * 1.0f) / f16) * f16);
            this.O = new float[iFloatValue];
            for (int i16 = 0; i16 < iFloatValue; i16++) {
                float[] fArr = this.O;
                o.d(fArr);
                fArr[i16] = 1 + ((i16 * 1.0f) / f16);
            }
        }
        return this.O;
    }

    @Override // wm0.o
    public void B(int i16) {
        jn0.c cVar;
        HashMap map;
        jn0.b bVar;
        Boolean bool;
        HashMap map2;
        SightParams sightParams = y.f389387b.f389388a;
        Integer numValueOf = sightParams != null ? Integer.valueOf(sightParams.f140027t) : 0;
        Object[] objArr = new Object[6];
        objArr[0] = numValueOf;
        vn.e eVar = v1.f384934b;
        objArr[1] = eVar.f384790w == 1 ? "Range" : eVar.f384789v == 1 ? "Fix" : "Error";
        objArr[2] = Boolean.valueOf(eVar.f384791x == 1);
        objArr[3] = Boolean.valueOf(eVar.f384792y == 1);
        objArr[4] = Boolean.valueOf(eVar.f384793z == 1);
        objArr[5] = Boolean.valueOf(eVar.A == 1);
        m2.j(this.f437773y, "startPreview Texture:: sightTest %s, config list: setFPS[%s], setYUV420SP[%B], useMetering[%B], useContinueFocus[%B] mUseContinueVideoFocusMode[%B]", objArr);
        boolean zBooleanValue = !(eVar.f384790w == 1 && (numValueOf.intValue() == 0 || numValueOf.intValue() == 1)) && eVar.f384789v == 1 && (numValueOf.intValue() == 0 || numValueOf.intValue() == 5);
        jn0.c cVar2 = this.f393511m;
        if (cVar2 != null) {
            if ((cVar2 != null ? cVar2.f281386a : null) != null) {
                if (((cVar2 == null || (map2 = cVar2.f281386a) == null) ? null : (jn0.b) map2.get(Integer.valueOf(f()))) != null && (cVar = this.f393511m) != null && (map = cVar.f281386a) != null && (bVar = (jn0.b) map.get(Integer.valueOf(f()))) != null && (bool = bVar.f281385d) != null) {
                    zBooleanValue = bool.booleanValue();
                }
            }
        }
        CameraCharacteristics cameraCharacteristics = this.H;
        if (cameraCharacteristics != null) {
            String str = this.f393501c;
            try {
                if (zBooleanValue) {
                    b0(cameraCharacteristics, i16);
                } else {
                    a0(cameraCharacteristics, i16);
                }
                CaptureRequest.Builder builder = this.E;
                m2.j(str, "use fix mode %B, supported preview frame rates %s", Boolean.valueOf(zBooleanValue), builder != null ? (Range) builder.get(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE) : null);
                U();
            } catch (Exception e16) {
                m2.j(str, "setPreviewFrameRate Exception, %s, %s", Looper.myLooper(), e16.getMessage());
            }
        }
    }

    @Override // wm0.b
    public boolean D() {
        c cVar = c.f437746a;
        int i16 = c.f437749d;
        return i16 == 90 || i16 == 270;
    }

    @Override // wm0.b
    public Size[] F() throws CameraAccessException {
        CameraCharacteristics cameraCharacteristics;
        CameraCharacteristics cameraCharacteristics2;
        try {
            CameraManager cameraManager = this.C;
            if (cameraManager != null) {
                c cVar = c.f437746a;
                String str = c.f437748c;
                o.d(str);
                cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
            } else {
                cameraCharacteristics = null;
            }
            this.H = cameraCharacteristics;
            c cVar2 = c.f437746a;
            String strB = c.f437748c;
            if (strB == null) {
                strB = cVar2.b(1);
            }
            CameraManager cameraManager2 = c.f437747b;
            StreamConfigurationMap streamConfigurationMap = (cameraManager2 == null || (cameraCharacteristics2 = cameraManager2.getCameraCharacteristics(strB)) == null) ? null : (StreamConfigurationMap) cameraCharacteristics2.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
            outputSizes = streamConfigurationMap != null ? streamConfigurationMap.getOutputSizes(SurfaceTexture.class) : null;
            o.d(outputSizes);
            cVar2.d(outputSizes, "preview");
        } catch (Exception unused) {
        }
        return outputSizes;
    }

    @Override // wm0.b
    public boolean I(int i16) {
        String str = this.f437773y;
        try {
            super.I(i16);
            boolean zD = D();
            Point pointE = E();
            c cVar = c.f437746a;
            s sVarC = t.c(cVar.c(), pointE, i16, zD);
            if (sVarC.f379426a == null) {
                sVarC = t.h(cVar.c(), new Point(Math.min(E().x, E().y), Math.max(E().x, E().y)), this.f393502d, zD);
            }
            if (sVarC.f379426a == null) {
                m2.j("MicroMsg.Camera2ProcessIDKeyStat", "markErrorFindImage", null);
                g0.INSTANCE.B(1099L, 12L, 1L);
                m2.j(str, "checkMore start %s", sVarC.toString());
                sVarC.f379426a = sVarC.f379429d;
                sVarC.f379427b = sVarC.f379430e;
                sVarC.f379428c = sVarC.f379431f;
            }
            c.f437750e = pointE;
            Point point = sVarC.f379426a;
            Size size = new Size(point.x, point.y);
            ImageReader imageReaderNewInstance = ImageReader.newInstance(size.getWidth(), size.getHeight(), 35, 1);
            xm0.c cVar2 = this.f393503e;
            imageReaderNewInstance.setOnImageAvailableListener(cVar2.f424793n, cVar2.f424783d);
            this.P = imageReaderNewInstance;
            return true;
        } catch (CameraAccessException e16) {
            m2.n(str, e16, "selectNoCropPreviewSize Exception by camera access exception, %s, %s", Looper.myLooper(), e16.getMessage());
            return false;
        } catch (Exception e17) {
            m2.n(str, e17, "selectNoCropPreviewSize Exception, %s, %s", Looper.myLooper(), e17.getMessage());
            return false;
        }
    }

    @Override // wm0.b
    public boolean J(int i16, int i17) {
        try {
            SurfaceTexture surfaceTexture = this.f393512n;
            o.d(surfaceTexture);
            surfaceTexture.setDefaultBufferSize(i16, i17);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // wm0.b
    public void L(SurfaceHolder surfaceHolder, boolean z16, int i16) throws InterruptedException, CameraAccessException {
        Semaphore semaphore = this.B;
        semaphore.acquire();
        semaphore.release();
        this.f393513o = surfaceHolder;
        this.f393507i = z16;
        this.f393514p = i16;
        Z(null, surfaceHolder, i16);
    }

    public final void N() throws CameraAccessException {
        V(this.H);
        CaptureRequest.Builder builder = this.E;
        if (builder != null) {
            builder.set(CaptureRequest.CONTROL_AE_MODE, 1);
        }
        CaptureRequest.Builder builder2 = this.E;
        if (builder2 != null) {
            builder2.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
        }
        CaptureRequest.Builder builder3 = this.E;
        if (builder3 != null) {
            builder3.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 0);
        }
        CaptureRequest.Builder builder4 = this.E;
        CaptureRequest captureRequestBuild = builder4 != null ? builder4.build() : null;
        o.d(captureRequestBuild);
        this.G = captureRequestBuild;
        if (!this.K) {
            try {
                CameraCaptureSession cameraCaptureSession = this.F;
                if (cameraCaptureSession != null) {
                    cameraCaptureSession.setRepeatingRequest(captureRequestBuild, this.T, this.f393503e.f424783d);
                }
            } catch (CameraAccessException unused) {
                m2.e(this.f437773y, "setRepeatingRequest failed, errMsg: ", null);
            }
        }
        this.S = 0;
    }

    public final void O() throws CameraAccessException {
        String str = this.f437773y;
        try {
            if (this.S == 4) {
                m2.o(str, "capture still picture more than twice", new Object[0]);
                return;
            }
            this.S = 4;
            m2.j(str, "captureStillPicture", null);
            if (this.D == null) {
                return;
            }
            CaptureRequest.Builder builder = this.E;
            Rect rect = builder != null ? (Rect) builder.get(CaptureRequest.SCALER_CROP_REGION) : null;
            CameraDevice cameraDevice = this.D;
            if (cameraDevice != null && !this.K) {
                CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(2);
                if (builderCreateCaptureRequest != null) {
                    builderCreateCaptureRequest.set(CaptureRequest.SCALER_CROP_REGION, rect);
                    ImageReader imageReader = this.P;
                    Surface surface = imageReader != null ? imageReader.getSurface() : null;
                    o.d(surface);
                    builderCreateCaptureRequest.addTarget(surface);
                    ImageReader imageReader2 = this.P;
                    if (imageReader2 != null) {
                        xm0.c cVar = this.f393503e;
                        imageReader2.setOnImageAvailableListener(cVar.f424793n, cVar.f424783d);
                    }
                    S(builderCreateCaptureRequest);
                    builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AF_MODE, 4);
                    W(builderCreateCaptureRequest);
                } else {
                    builderCreateCaptureRequest = null;
                }
                this.E = builderCreateCaptureRequest;
                CameraCaptureSession cameraCaptureSession = this.F;
                if (cameraCaptureSession != null) {
                    cameraCaptureSession.stopRepeating();
                    m2.j(this.f437774z, "this time happened a cancel auto foucs while capture", null);
                    CaptureRequest.Builder builder2 = this.E;
                    if (builder2 != null) {
                        builder2.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
                    }
                    CaptureRequest.Builder builder3 = this.E;
                    CaptureRequest captureRequestBuild = builder3 != null ? builder3.build() : null;
                    o.d(captureRequestBuild);
                    cameraCaptureSession.capture(captureRequestBuild, new e(this), null);
                }
            }
        } catch (Exception e16) {
            if (!o.b(c.f437748c, c.f437746a.b(1))) {
                m2.j("MicroMsg.Camera2ProcessIDKeyStat", "markCamera2TakePhotoBackError", null);
                un.c.INSTANCE.b(1099L, 7L, 1L);
            }
            m2.e(str, e16.toString(), null);
        }
    }

    public final void P() {
        Semaphore semaphore = this.B;
        try {
            try {
                CaptureRequest.Builder builder = this.E;
                if (builder != null) {
                    c cVar = c.f437746a;
                    o.d(builder);
                    cVar.e(builder);
                }
                semaphore.acquire();
                CameraCaptureSession cameraCaptureSession = this.F;
                if (cameraCaptureSession != null) {
                    cameraCaptureSession.close();
                }
                this.F = null;
                CameraDevice cameraDevice = this.D;
                if (cameraDevice != null) {
                    cameraDevice.close();
                }
                this.D = null;
                ImageReader imageReader = this.P;
                if (imageReader != null) {
                    imageReader.setOnImageAvailableListener(null, this.f393503e.f424783d);
                }
                ImageReader imageReader2 = this.P;
                if (imageReader2 != null) {
                    imageReader2.close();
                }
                this.P = null;
            } catch (InterruptedException e16) {
                throw new RuntimeException("Interrupt while trying to lock camera closing", e16);
            }
        } finally {
            semaphore.release();
        }
    }

    public boolean Q(SurfaceTexture surfaceTexture, SurfaceHolder surfaceHolder) throws CameraAccessException {
        int iA;
        CaptureRequest.Builder builder = this.E;
        if (builder == null) {
            return false;
        }
        String str = this.f437773y;
        if (surfaceTexture == null && surfaceHolder == null) {
            m2.j(str, "doStartPreview error, surfaceTexture and surface is null", null);
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markCameraOpenFailed", null);
            g0.INSTANCE.B(985L, 5L, 1L);
            m2.j("MicroMsg.Camera2ProcessIDKeyStat", "markCamera2OpenFailed", null);
            g0.INSTANCE.B(1099L, 2L, 1L);
            return false;
        }
        if (surfaceTexture != null) {
            this.M = new Surface(surfaceTexture);
        } else if (surfaceHolder != null) {
            this.M = surfaceHolder.getSurface();
        }
        Surface surface = this.M;
        o.d(surface);
        builder.addTarget(surface);
        c cVar = c.f437746a;
        boolean z16 = c.f437764s != null ? !r13.isEmpty() : false;
        xm0.c cVar2 = this.f393503e;
        h hVar = this.Q;
        if (z16) {
            if (this.L) {
                CaptureRequest.Builder builder2 = this.E;
                o.d(builder2);
                iA = cVar.a(builder2, b0.c("cameraeffect.request.stabilization"));
                if (Build.VERSION.SDK_INT >= 28) {
                    Surface surface2 = this.M;
                    o.d(surface2);
                    SessionConfiguration sessionConfiguration = new SessionConfiguration(iA, b0.c(new OutputConfiguration(surface2)), AsyncTask.THREAD_POOL_EXECUTOR, hVar);
                    CameraDevice cameraDevice = this.D;
                    o.d(cameraDevice);
                    cameraDevice.createCaptureSession(sessionConfiguration);
                }
            } else {
                CaptureRequest.Builder builder3 = this.E;
                o.d(builder3);
                iA = cVar.a(builder3, c0.i("cameraeffect.request.hdr", "cameraeffect.request.denois", "cameraeffect.request.hdrchecker"));
                if (Build.VERSION.SDK_INT >= 28) {
                    OutputConfiguration[] outputConfigurationArr = new OutputConfiguration[2];
                    Surface surface3 = this.M;
                    o.d(surface3);
                    outputConfigurationArr[0] = new OutputConfiguration(surface3);
                    ImageReader imageReader = this.P;
                    Surface surface4 = imageReader != null ? imageReader.getSurface() : null;
                    o.d(surface4);
                    outputConfigurationArr[1] = new OutputConfiguration(surface4);
                    SessionConfiguration sessionConfiguration2 = new SessionConfiguration(iA, c0.i(outputConfigurationArr), AsyncTask.THREAD_POOL_EXECUTOR, hVar);
                    CameraDevice cameraDevice2 = this.D;
                    o.d(cameraDevice2);
                    cameraDevice2.createCaptureSession(sessionConfiguration2);
                }
            }
            if (iA == 0) {
                CameraDevice cameraDevice3 = this.D;
                o.d(cameraDevice3);
                Surface[] surfaceArr = new Surface[2];
                surfaceArr[0] = this.M;
                ImageReader imageReader2 = this.P;
                surfaceArr[1] = imageReader2 != null ? imageReader2.getSurface() : null;
                cameraDevice3.createCaptureSession(c0.i(surfaceArr), hVar, cVar2.f424783d);
            }
        } else {
            CameraDevice cameraDevice4 = this.D;
            o.d(cameraDevice4);
            Surface[] surfaceArr2 = new Surface[2];
            surfaceArr2[0] = this.M;
            ImageReader imageReader3 = this.P;
            surfaceArr2[1] = imageReader3 != null ? imageReader3.getSurface() : null;
            cameraDevice4.createCaptureSession(c0.i(surfaceArr2), hVar, cVar2.f424783d);
        }
        m2.j(str, "doStartPreview finish", null);
        return true;
    }

    public final boolean R(boolean z16) {
        Integer num;
        if (z16) {
            CameraCharacteristics cameraCharacteristics = this.H;
            o.d(cameraCharacteristics);
            Object obj = cameraCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
            o.d(obj);
            num = (Integer) obj;
        } else {
            CameraCharacteristics cameraCharacteristics2 = this.H;
            o.d(cameraCharacteristics2);
            Object obj2 = cameraCharacteristics2.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AE);
            o.d(obj2);
            num = (Integer) obj2;
        }
        return num.intValue() > 0;
    }

    public final void S(CaptureRequest.Builder builder) {
        builder.set(CaptureRequest.CONTROL_MODE, 1);
        CameraCharacteristics cameraCharacteristics = this.H;
        Float f16 = cameraCharacteristics != null ? (Float) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE) : null;
        if (!(f16 == null || o.a(f16, 0.0f))) {
            CameraCharacteristics cameraCharacteristics2 = this.H;
            if (xn.a.a(cameraCharacteristics2 != null ? (int[]) cameraCharacteristics2.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES) : null, 4)) {
                builder.set(CaptureRequest.CONTROL_AF_MODE, 4);
            } else {
                builder.set(CaptureRequest.CONTROL_AF_MODE, 1);
            }
        }
        builder.set(CaptureRequest.CONTROL_AE_MODE, 1);
        CameraCharacteristics cameraCharacteristics3 = this.H;
        if (xn.a.a(cameraCharacteristics3 != null ? (int[]) cameraCharacteristics3.get(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES) : null, 1)) {
            builder.set(CaptureRequest.CONTROL_AWB_MODE, 1);
        }
    }

    public final void T(String str) {
        Context context = this.f393499a;
        o.d(context);
        boolean z16 = x8.f182599a;
        nh5.a.d(null, context);
        if (!(context.getPackageManager().checkPermission("android.permission.CAMERA", context.getPackageName()) == 0)) {
            m2.e(this.f437773y, "it was lack of the camera permision to open camera", null);
            return;
        }
        try {
            if (!this.B.tryAcquire(2500L, TimeUnit.MILLISECONDS)) {
                throw new RuntimeException("Time out waiting to lock camera opening");
            }
            try {
                CameraManager cameraManager = this.C;
                o.d(cameraManager);
                f fVar = this.R;
                Handler handler = this.f393503e.f424783d;
                ArrayList arrayList = new ArrayList();
                arrayList.add(handler);
                arrayList.add(fVar);
                arrayList.add(str);
                Collections.reverse(arrayList);
                ie0.a.k(cameraManager, arrayList.toArray(), "com/tencent/mm/media/widget/camera2/CommonCamera2", "openCamera", "(Ljava/lang/String;)V", "android/hardware/camera2/CameraManager", "openCamera", "(Ljava/lang/String;Landroid/hardware/camera2/CameraDevice$StateCallback;Landroid/os/Handler;)V");
            } catch (CameraAccessException unused) {
            }
            c cVar = c.f437746a;
            c.f437748c = str;
            o.d(str);
            CameraManager cameraManager2 = c.f437747b;
            CameraCharacteristics cameraCharacteristics = cameraManager2 != null ? cameraManager2.getCameraCharacteristics(str) : null;
            o.d(cameraCharacteristics);
            Object obj = cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION);
            o.d(obj);
            c.f437749d = ((Number) obj).intValue();
        } catch (InterruptedException e16) {
            throw new RuntimeException("interrupt while  trying to lock camera opening", e16);
        }
    }

    public final void U() throws NoSuchMethodException, CameraAccessException, SecurityException {
        CaptureRequest.Builder builder = this.E;
        if (builder == null || this.D == null || this.K) {
            return;
        }
        if (builder != null) {
            builder.set(CaptureRequest.CONTROL_AF_MODE, 4);
        }
        CaptureRequest.Builder builder2 = this.E;
        o.d(builder2);
        W(builder2);
        CameraCaptureSession cameraCaptureSession = this.F;
        if (cameraCaptureSession != null) {
            CaptureRequest.Builder builder3 = this.E;
            CaptureRequest captureRequestBuild = builder3 != null ? builder3.build() : null;
            o.d(captureRequestBuild);
            cameraCaptureSession.setRepeatingRequest(captureRequestBuild, this.T, this.f393503e.f424783d);
        }
    }

    public boolean V(CameraCharacteristics cameraCharacteristics) {
        int[] iArr;
        if (this.D == null) {
            return false;
        }
        String str = this.f437773y;
        if (cameraCharacteristics != null) {
            try {
                iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
            } catch (Exception e16) {
                m2.j(str, "setFocusMode Exception, %s, %s", Looper.myLooper(), e16.getMessage());
                return false;
            }
        } else {
            iArr = null;
        }
        if (iArr != null && z.D(iArr, 4)) {
            m2.j(str, "support continuous picture", null);
            CaptureRequest.Builder builder = this.E;
            if (builder != null) {
                builder.set(CaptureRequest.CONTROL_AF_MODE, 4);
            }
        } else if (iArr != null && z.D(iArr, 3)) {
            m2.j(str, "support continuous video", null);
            CaptureRequest.Builder builder2 = this.E;
            if (builder2 != null) {
                builder2.set(CaptureRequest.CONTROL_AF_MODE, 3);
            }
        } else if (iArr == null || !z.D(iArr, 1)) {
            m2.j(str, "not support continuous video or auto focus", null);
        } else {
            m2.j(str, "support auto focus", null);
            CaptureRequest.Builder builder3 = this.E;
            if (builder3 != null) {
                builder3.set(CaptureRequest.CONTROL_AF_MODE, 1);
            }
        }
        return true;
    }

    public final void W(CaptureRequest.Builder builder) throws NoSuchMethodException, SecurityException {
        c cVar = c.f437746a;
        o.g(builder, "builder");
        String str = c.f437748c;
        o.d(str);
        if (new an0.b(builder, str, c.f437762q).a("cameraeffect.request.hdr", 2)) {
            String str2 = c.f437748c;
            o.d(str2);
            new an0.b(builder, str2, c.f437762q).b("cameraeffect.request.hdr", c.f437751f, 2);
        }
        String str3 = c.f437748c;
        o.d(str3);
        if (new an0.b(builder, str3, c.f437762q).a("cameraeffect.request.denois", 2)) {
            String str4 = c.f437748c;
            o.d(str4);
            new an0.b(builder, str4, c.f437762q).b("cameraeffect.request.denois", c.f437752g, 2);
        }
        String str5 = c.f437748c;
        o.d(str5);
        if (new an0.b(builder, str5, c.f437762q).a("cameraeffect.request.hdrchecker", 1)) {
            String str6 = c.f437748c;
            o.d(str6);
            new an0.b(builder, str6, c.f437762q).b("cameraeffect.request.hdrchecker", c.f437753h, 1);
        }
        if (c.f437759n) {
            String str7 = c.f437748c;
            o.d(str7);
            an0.b bVar = new an0.b(builder, str7, c.f437762q);
            boolean z16 = c.f437755j;
            String str8 = c.f437756k;
            o.d(str8);
            bVar.c("cameraeffect.request.facebeauty", oa.b.LEVEL, z16, str8, 1);
            String str9 = c.f437748c;
            o.d(str9);
            new an0.b(builder, str9, c.f437762q).c("cameraeffect.request.facebeauty", "slim", c.f437755j, Integer.valueOf(c.f437757l), 1);
            String str10 = c.f437748c;
            o.d(str10);
            new an0.b(builder, str10, c.f437762q).c("cameraeffect.request.facebeauty", "skin", c.f437755j, Integer.valueOf(c.f437758m), 1);
        } else {
            String str11 = c.f437748c;
            o.d(str11);
            if (new an0.b(builder, str11, c.f437762q).a("cameraeffect.request.facebeauty", 1)) {
                String str12 = c.f437748c;
                o.d(str12);
                new an0.b(builder, str12, c.f437762q).b("cameraeffect.request.facebeauty", c.f437755j, 1);
            }
        }
        String str13 = c.f437748c;
        o.d(str13);
        if (new an0.b(builder, str13, c.f437762q).a("cameraeffect.request.stabilization", 4)) {
            String str14 = c.f437748c;
            o.d(str14);
            new an0.b(builder, str14, c.f437762q).b("cameraeffect.request.stabilization", c.f437754i, 4);
        }
    }

    public final boolean X(float f16, int i16) {
        Size size;
        v63.g0 g0Var = this.f393509k;
        try {
            CameraCharacteristics cameraCharacteristics = this.H;
            o.d(cameraCharacteristics);
            StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
            if (streamConfigurationMap != null) {
                Size[] outputSizes = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
                o.f(outputSizes, "getOutputSizes(...)");
                if (outputSizes.length > 1) {
                    v.z(outputSizes, new i());
                }
                Size[] outputSizes2 = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
                o.f(outputSizes2, "getOutputSizes(...)");
                int length = outputSizes2.length;
                int i17 = 0;
                while (true) {
                    if (i17 >= length) {
                        size = null;
                        break;
                    }
                    size = outputSizes2[i17];
                    if (((double) Math.abs(((((float) size.getWidth()) * 1.0f) / ((float) size.getHeight())) - f16)) <= 0.1d && size.getWidth() <= i16) {
                        break;
                    }
                    i17++;
                }
                if (size == null) {
                    return false;
                }
                m2.j(this.f437773y, "selectRatioAndResolutionLimitPreviewSize final select target:" + size.getWidth() + 'x' + size.getHeight(), null);
                SurfaceTexture surfaceTexture = this.f393512n;
                if (surfaceTexture != null) {
                    surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                }
                g0Var.f379380c = size.getWidth();
                g0Var.f379379b = size.getHeight();
                Size size2 = new Size(g0Var.f379380c, g0Var.f379379b);
                int width = size2.getWidth();
                int height = size2.getHeight();
                c cVar = c.f437746a;
                ImageReader imageReaderNewInstance = ImageReader.newInstance(width, height, 35, 1);
                xm0.c cVar2 = this.f393503e;
                imageReaderNewInstance.setOnImageAvailableListener(cVar2.f424793n, cVar2.f424783d);
                this.P = imageReaderNewInstance;
                return true;
            }
        } catch (CameraAccessException unused) {
        }
        return false;
    }

    public void Y() throws NoSuchMethodException, SecurityException {
        boolean z16;
        String string;
        String string2;
        CameraCharacteristics cameraCharacteristics;
        jn0.c cVar;
        HashMap map;
        jn0.b bVar;
        HashMap map2;
        SightParams sightParams = y.f389387b.f389388a;
        Integer numValueOf = sightParams != null ? Integer.valueOf(sightParams.f140027t) : 0;
        Object[] objArr = new Object[6];
        objArr[0] = numValueOf;
        vn.e eVar = v1.f384934b;
        objArr[1] = eVar.f384790w == 1 ? "Range" : eVar.f384789v == 1 ? "Fix" : "Error";
        objArr[2] = Boolean.valueOf(eVar.f384791x == 1);
        objArr[3] = Boolean.valueOf(eVar.f384792y == 1);
        objArr[4] = Boolean.valueOf(eVar.f384793z == 1);
        objArr[5] = Boolean.valueOf(eVar.A == 1);
        String str = this.f437773y;
        m2.j(str, "startPreview Texture:: sightTest %s, config list: setFPS[%s], setYUV420SP[%B], useMetering[%B], useContinueFocus[%B] mUseContinueVideoFocusMode[%B]", objArr);
        boolean zBooleanValue = !(eVar.f384790w == 1 && (numValueOf.intValue() == 0 || numValueOf.intValue() == 1)) && eVar.f384789v == 1 && (numValueOf.intValue() == 0 || numValueOf.intValue() == 5);
        jn0.c cVar2 = this.f393511m;
        if (cVar2 != null) {
            if ((cVar2 != null ? cVar2.f281386a : null) != null) {
                if (((cVar2 == null || (map2 = cVar2.f281386a) == null) ? null : (jn0.b) map2.get(Integer.valueOf(f()))) != null && (cVar = this.f393511m) != null && (map = cVar.f281386a) != null && (bVar = (jn0.b) map.get(Integer.valueOf(f()))) != null) {
                    Integer num = bVar.f281384c;
                    if (num != null) {
                        this.U = num.intValue();
                    }
                    Boolean bool = bVar.f281385d;
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    }
                }
            }
        }
        CameraCharacteristics cameraCharacteristics2 = this.H;
        if (cameraCharacteristics2 != null) {
            String str2 = this.f393501c;
            try {
                if (zBooleanValue) {
                    b0(cameraCharacteristics2, this.U);
                } else {
                    a0(cameraCharacteristics2, this.U);
                }
                CaptureRequest.Builder builder = this.E;
                m2.j(str2, "use fix mode %B, supported preview frame rates %s", Boolean.valueOf(zBooleanValue), builder != null ? (Range) builder.get(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE) : null);
            } catch (Exception e16) {
                m2.j(str2, "setPreviewFrameRate Exception, %s, %s", Looper.myLooper(), e16.getMessage());
            }
        }
        if (v1.f384934b.f384791x == 1 && numValueOf.intValue() != 0) {
            numValueOf.intValue();
        }
        int i16 = v1.f384941i.f384807i;
        if (i16 != -1 && i16 == 1 && eo.h.b(14) && (cameraCharacteristics = this.H) != null) {
            try {
                m2.j(str, "safeSetMetering", null);
                Rect rect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
                MeteringRectangle[] meteringRectangleArr = new MeteringRectangle[1];
                o.d(rect != null ? Integer.valueOf(rect.right) : null);
                meteringRectangleArr[0] = new MeteringRectangle((r11.intValue() / 2) - 500, (rect.bottom / 2) - 500, 1000, 1000, 0);
                CaptureRequest.Builder builder2 = this.E;
                if (builder2 != null) {
                    builder2.set(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr);
                }
                CaptureRequest.Builder builder3 = this.E;
                if (builder3 != null) {
                    builder3.set(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr);
                }
                CaptureRequest.Builder builder4 = this.E;
                if (builder4 != null) {
                    builder4.set(CaptureRequest.CONTROL_AF_TRIGGER, 1);
                }
                CaptureRequest.Builder builder5 = this.E;
                if (builder5 != null) {
                    builder5.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
                }
            } catch (Exception e17) {
                m2.j(str, "safeSetMetering Exception, %s, %s", Looper.myLooper(), e17.getMessage());
            }
        }
        vn.e eVar2 = v1.f384934b;
        if (eVar2.f384793z == 1 && (numValueOf.intValue() == 0 || numValueOf.intValue() == 4)) {
            V(this.H);
        }
        if (eVar2.A == 1 && numValueOf.intValue() != 0) {
            numValueOf.intValue();
        }
        CameraCharacteristics cameraCharacteristics3 = this.H;
        Rect rect2 = cameraCharacteristics3 != null ? (Rect) cameraCharacteristics3.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE) : null;
        if (rect2 != null) {
            Rect rect3 = new Rect(rect2.left * 1, rect2.top * 1, rect2.right * 1, rect2.bottom * 1);
            CaptureRequest.Builder builder6 = this.E;
            if (builder6 != null) {
                builder6.set(CaptureRequest.SCALER_CROP_REGION, rect3);
            }
        }
        m2.j(str, "#safeSetStabilization isBackCamera=" + this.f393505g + " isEnableOisWhenSupport=" + this.f437771w + " isEnableEisWhenSupport=" + this.f437772x, null);
        if (this.f393505g) {
            CameraCharacteristics cameraCharacteristics4 = this.H;
            int[] iArr = cameraCharacteristics4 != null ? (int[]) cameraCharacteristics4.get(CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION) : null;
            CameraCharacteristics cameraCharacteristics5 = this.H;
            int[] iArr2 = cameraCharacteristics5 != null ? (int[]) cameraCharacteristics5.get(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES) : null;
            if (!this.f437771w || iArr == null) {
                z16 = false;
            } else {
                if ((!(iArr.length == 0)) && z.D(iArr, 1)) {
                    m2.j(str, "#safeSetStabilization isBackCamera=" + this.f393505g + " ois enable", null);
                    m2.j("MicroMsg.Camera2ProcessIDKeyStat", "markCamera2UseOISSystem", null);
                    g0.INSTANCE.B(1099L, 9L, 1L);
                    c.f437754i = false;
                    CaptureRequest.Builder builder7 = this.E;
                    if (builder7 != null) {
                        builder7.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 1);
                    }
                    z16 = true;
                } else {
                    z16 = false;
                }
                CaptureRequest.Builder builder8 = this.E;
                if (builder8 != null) {
                    builder8.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 0);
                }
            }
            if (this.f437772x && !z16) {
                if (iArr2 != null) {
                    if ((!(iArr2.length == 0)) && z.D(iArr2, 1)) {
                        m2.j(str, "#safeSetStabilization isBackCamera=" + this.f393505g + " esi enable", null);
                        m2.j("MicroMsg.Camera2ProcessIDKeyStat", "markCamera2UseEISSystem", null);
                        g0.INSTANCE.B(1099L, 10L, 1L);
                        CaptureRequest.Builder builder9 = this.E;
                        if (builder9 != null) {
                            builder9.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 1);
                        }
                    }
                }
                CaptureRequest.Builder builder10 = this.E;
                if (builder10 != null) {
                    builder10.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 0);
                }
            }
            StringBuilder sb6 = new StringBuilder("#safeSetStabilization isBackCamera=");
            sb6.append(this.f393505g);
            sb6.append(" is support ois:");
            if (iArr != null) {
                string = Arrays.toString(iArr);
                o.f(string, "toString(...)");
            } else {
                string = null;
            }
            sb6.append(string);
            m2.j(str, sb6.toString(), null);
            StringBuilder sb7 = new StringBuilder("#safeSetStabilization isBackCamera=");
            sb7.append(this.f393505g);
            sb7.append(" is support eis:");
            if (iArr2 != null) {
                string2 = Arrays.toString(iArr2);
                o.f(string2, "toString(...)");
            } else {
                string2 = null;
            }
            sb7.append(string2);
            m2.j(str, sb7.toString(), null);
        } else {
            m2.j(str, "#safeSetStabilization isBackCamera=" + this.f393505g + " do not use ois or eis in front camera", null);
            CaptureRequest.Builder builder11 = this.E;
            if (builder11 != null) {
                builder11.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 0);
            }
            CaptureRequest.Builder builder12 = this.E;
            if (builder12 != null) {
                builder12.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 0);
            }
        }
        CaptureRequest.Builder builder13 = this.E;
        o.d(builder13);
        W(builder13);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0063 A[Catch: Exception -> 0x006b, TRY_LEAVE, TryCatch #0 {Exception -> 0x006b, blocks: (B:31:0x003c, B:33:0x0040, B:35:0x0044, B:40:0x0055, B:42:0x0063, B:36:0x004a, B:38:0x004e), top: B:48:0x003c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Z(android.graphics.SurfaceTexture r13, android.view.SurfaceHolder r14, int r15) throws android.hardware.camera2.CameraAccessException {
        /*
            r12 = this;
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r0 = android.os.SystemClock.elapsedRealtime()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "start startPreviewWithGPU,Looper.myLooper(): "
            r2.<init>(r3)
            android.os.Looper r3 = android.os.Looper.myLooper()
            r2.append(r3)
            java.lang.String r3 = "  ,surfaceTexture:"
            r2.append(r3)
            r2.append(r13)
            java.lang.String r3 = ", surface:"
            r2.append(r3)
            r2.append(r14)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = r12.f437773y
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r3, r2, r4)
            boolean r2 = r12.G()
            if (r2 == 0) goto L3c
            java.lang.String r13 = "startPreviewWithGPU, camera previewing"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r13, r4)
            return
        L3c:
            boolean r2 = r12.L     // Catch: java.lang.Exception -> L6b
            if (r2 == 0) goto L4a
            android.hardware.camera2.CameraDevice r2 = r12.D     // Catch: java.lang.Exception -> L6b
            if (r2 == 0) goto L54
            r5 = 3
            android.hardware.camera2.CaptureRequest$Builder r2 = r2.createCaptureRequest(r5)     // Catch: java.lang.Exception -> L6b
            goto L55
        L4a:
            android.hardware.camera2.CameraDevice r2 = r12.D     // Catch: java.lang.Exception -> L6b
            if (r2 == 0) goto L54
            r5 = 1
            android.hardware.camera2.CaptureRequest$Builder r2 = r2.createCaptureRequest(r5)     // Catch: java.lang.Exception -> L6b
            goto L55
        L54:
            r2 = r4
        L55:
            r12.E = r2     // Catch: java.lang.Exception -> L6b
            r12.I(r15)     // Catch: java.lang.Exception -> L6b
            r12.Y()     // Catch: java.lang.Exception -> L6b
            boolean r13 = r12.Q(r13, r14)     // Catch: java.lang.Exception -> L6b
            if (r13 == 0) goto L90
            wm0.a r13 = wm0.a.f393496e     // Catch: java.lang.Exception -> L6b
            r12.f393506h = r13     // Catch: java.lang.Exception -> L6b
            r13 = 0
            r12.S = r13     // Catch: java.lang.Exception -> L6b
            goto L90
        L6b:
            r13 = move-exception
            android.os.Looper r14 = android.os.Looper.myLooper()
            java.lang.String r13 = r13.getMessage()
            java.lang.Object[] r13 = new java.lang.Object[]{r14, r13}
            java.lang.String r14 = "start preview FAILED, %s, %s"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r14, r13)
            java.lang.String r13 = "MicroMsg.MediaEditorIDKeyStat"
            java.lang.String r14 = "markCameraOpenFailed"
            com.tencent.mm.sdk.platformtools.m2.j(r13, r14, r4)
            com.tencent.mm.plugin.report.service.g0 r5 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r6 = 985(0x3d9, double:4.867E-321)
            r8 = 5
            r10 = 1
            r5.B(r6, r8, r10)
        L90:
            long r13 = android.os.SystemClock.elapsedRealtime()
            long r13 = r13 - r0
            java.lang.Long r13 = java.lang.Long.valueOf(r13)
            android.os.Looper r14 = android.os.Looper.myLooper()
            java.lang.Object[] r13 = new java.lang.Object[]{r13, r14}
            java.lang.String r14 = "start preview end, use %dms %s"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r14, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ym0.j.Z(android.graphics.SurfaceTexture, android.view.SurfaceHolder, int):void");
    }

    @Override // wm0.o
    public boolean a() {
        try {
            CaptureRequest.Builder builder = this.E;
            if (builder != null) {
                builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 1);
            }
            CaptureRequest.Builder builder2 = this.E;
            if (builder2 != null) {
                builder2.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
            }
            return true;
        } catch (Exception unused) {
            m2.j(this.f437773y, "triggerAutoFocus failed", null);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a0(android.hardware.camera2.CameraCharacteristics r17, int r18) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ym0.j.a0(android.hardware.camera2.CameraCharacteristics, int):void");
    }

    @Override // wm0.b, wm0.o
    public boolean b() {
        this.L = true;
        c cVar = c.f437746a;
        c.f437754i = true;
        m2.j("MicroMsg.Camera2ProcessIDKeyStat", "markCamera2UseRecordStream", null);
        g0.INSTANCE.B(1099L, 18L, 1L);
        return true;
    }

    public final void b0(CameraCharacteristics cameraCharacteristics, int i16) {
        int i17 = v1.f384934b.f384787t;
        String str = this.f393501c;
        if (i17 > 0) {
            m2.j(str, "set frame rate > 0, do not try set preview frame rate", null);
            return;
        }
        if (cameraCharacteristics == null) {
            m2.e(this.f437773y, "trySetPreviewFrameRateParameters error, p is null!", null);
            return;
        }
        try {
            Range[] rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
            int i18 = 0;
            if (rangeArr != null) {
                int length = rangeArr.length;
                int iIntValue = 0;
                while (i18 < length) {
                    Range range = rangeArr[i18];
                    Object upper = range.getUpper();
                    o.f(upper, "getUpper(...)");
                    if (iIntValue < ((Number) upper).intValue()) {
                        Object upper2 = range.getUpper();
                        o.f(upper2, "getUpper(...)");
                        iIntValue = ((Number) upper2).intValue();
                    }
                    i18++;
                }
                i18 = iIntValue;
            }
            int iMin = i16 == 0 ? Math.min(30, i18) : Math.min(i16, i18);
            Range range2 = new Range(Integer.valueOf(iMin), Integer.valueOf(iMin));
            CaptureRequest.Builder builder = this.E;
            if (builder != null) {
                builder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range2);
            }
        } catch (Exception e16) {
            m2.j(str, "trySetPreviewFrameRateParameters Exception, %s, %s", Looper.myLooper(), e16.getMessage());
        }
    }

    @Override // wm0.o
    public int c() {
        return 2;
    }

    @Override // wm0.o
    public int d() {
        c cVar = c.f437746a;
        return c.f437749d;
    }

    @Override // wm0.o
    public boolean e(Context context, boolean z16) {
        String str = this.f437773y;
        o.g(context, "context");
        try {
            Object systemService = a3.f181960a.getSystemService("camera");
            o.e(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
            CameraManager cameraManager = (CameraManager) systemService;
            this.C = cameraManager;
            c cVar = c.f437746a;
            c.f437747b = cameraManager;
            if (this.f393520v) {
                m2.j(str, "initCamera, already open", null);
                return true;
            }
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markCameraOpen", null);
            g0.INSTANCE.B(985L, 3L, 1L);
            this.f393505g = z16;
            release();
            P();
            String strB = z16 ? cVar.b(1) : cVar.b(0);
            m2.o(str, "use camera id %s, SrvDeviceInfo id %d", strB, Integer.valueOf(v1.f384934b.B));
            m2.j("MicroMsg.Camera2ProcessIDKeyStat", "markCamera2Open", null);
            g0.INSTANCE.B(1099L, 0L, 1L);
            T(strB);
            return true;
        } catch (Exception e16) {
            m2.n(str, e16, "init camera failed!", new Object[0]);
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markCameraOpenFailed", null);
            g0.INSTANCE.B(985L, 5L, 1L);
            return false;
        }
    }

    @Override // wm0.o
    public int f() {
        return !o.b(c.f437748c, c.f437746a.b(1)) ? 1 : 0;
    }

    @Override // wm0.o
    public void g(float f16, float f17, int i16, int i17, long j16) {
        if (eo.h.a(14) || this.D == null || this.F == null || !G()) {
            return;
        }
        Rect rect = new Rect(0, 0, i16, i17);
        this.f437770J = rect;
        CameraCharacteristics cameraCharacteristics = this.H;
        if (cameraCharacteristics != null) {
            this.I = new b(cameraCharacteristics, rect);
        }
        int i18 = xm0.c.f424779o;
        xm0.c cVar = this.f393503e;
        cVar.removeMessages(4354);
        cVar.f424787h = f16;
        cVar.f424788i = f17;
        cVar.f424789j = i16;
        cVar.f424790k = i17;
        cVar.sendMessageDelayed(cVar.obtainMessage(4354), j16);
    }

    @Override // wm0.o
    public int getFlashMode() {
        c cVar = c.f437746a;
        CaptureRequest.Builder builder = this.E;
        o.d(builder);
        Integer num = (Integer) builder.get(CaptureRequest.CONTROL_AE_MODE);
        int i16 = 2;
        if (num != null && num.intValue() == 2) {
            return 3;
        }
        Integer num2 = (Integer) builder.get(CaptureRequest.FLASH_MODE);
        if (num2 == null || num2.intValue() != 0) {
            if ((num2 != null && num2.intValue() == 2) || (num2 != null && num2.intValue() == 1)) {
                i16 = 1;
            }
        }
        return i16;
    }

    @Override // wm0.b, wm0.o
    public boolean h(di5.l dataCallback) throws CameraAccessException {
        CameraCaptureSession cameraCaptureSession;
        o.g(dataCallback, "dataCallback");
        String str = this.f437773y;
        m2.j(str, "takePhoto", null);
        this.f393506h = wm0.a.f393497f;
        boolean zB = o.b(c.f437748c, c.f437746a.b(1));
        xm0.c cVar = this.f393503e;
        if (zB) {
            m2.j("MicroMsg.Camera2ProcessIDKeyStat", "markCamera2TakePhotoBack", null);
            g0.INSTANCE.B(1099L, 5L, 1L);
            try {
                if (this.S != 0) {
                    N();
                }
                cVar.removeCallbacksAndMessages(null);
                CaptureRequest.Builder builder = this.E;
                if (builder != null) {
                    builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 1);
                }
                this.S = 1;
                if (!this.K) {
                    CaptureRequest.Builder builder2 = this.E;
                    if ((builder2 != null ? builder2.build() : null) != null && (cameraCaptureSession = this.F) != null) {
                        CaptureRequest.Builder builder3 = this.E;
                        CaptureRequest captureRequestBuild = builder3 != null ? builder3.build() : null;
                        o.d(captureRequestBuild);
                        cameraCaptureSession.capture(captureRequestBuild, this.T, cVar.f424783d);
                    }
                }
            } catch (Exception e16) {
                m2.j("MicroMsg.Camera2ProcessIDKeyStat", "markCamera2TakePhotoBackError", null);
                g0.INSTANCE.B(1099L, 6L, 1L);
                m2.o(str, "take photo in back camera error", e16);
            }
        } else {
            m2.j("MicroMsg.Camera2ProcessIDKeyStat", "markCamera2TakePhotoFront", null);
            g0.INSTANCE.B(1099L, 4L, 1L);
            O();
        }
        cVar.f424785f = dataCallback;
        return true;
    }

    @Override // wm0.o
    public void i(v63.o oVar) {
    }

    @Override // wm0.o
    public void j(String tag, boolean z16) throws NoSuchMethodException, CameraAccessException, SecurityException {
        o.g(tag, "tag");
        if (o.b(tag, "cameraeffect.request.facebeauty")) {
            c cVar = c.f437746a;
            c.f437755j = z16;
        } else if (o.b(tag, "cameraeffect.request.hdr")) {
            c cVar2 = c.f437746a;
            c.f437751f = z16;
        } else if (o.b(tag, "cameraeffect.request.denois")) {
            c cVar3 = c.f437746a;
            c.f437752g = z16;
        } else if (o.b(tag, "cameraeffect.request.hdrchecker")) {
            c cVar4 = c.f437746a;
            c.f437753h = z16;
        } else if (o.b(tag, "cameraeffect.request.stabilization")) {
            c cVar5 = c.f437746a;
            c.f437754i = z16;
        }
        U();
    }

    @Override // wm0.o
    public void k(di5.l lVar) {
        c cVar = c.f437746a;
        c.f437760o = lVar;
    }

    @Override // wm0.o
    public void l(String tag, int i16) throws NoSuchMethodException, CameraAccessException, SecurityException {
        Object next;
        o.g(tag, "tag");
        c cVar = c.f437746a;
        o.d(this.E);
        if (o.b(tag, oa.b.LEVEL)) {
            String str = c.f437748c;
            o.d(str);
            ArrayList arrayList = c.f437762q;
            int i17 = o.b(str, "0") ? 1 : 2;
            Object obj = null;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    an0.a aVar = (an0.a) next;
                    boolean z16 = false;
                    if (o.b(aVar.f4593a, "cameraeffect.request.facebeauty")) {
                        Integer num = aVar.f4594b;
                        if (!(num != null && (num.intValue() & i17) == 0)) {
                            Integer num2 = aVar.f4599g;
                            if (!(num2 != null && (num2.intValue() & 1) == 0) && o.b(aVar.f4596d, oa.b.LEVEL)) {
                                z16 = true;
                            }
                        }
                    }
                    if (z16) {
                        break;
                    }
                }
                an0.a aVar2 = (an0.a) next;
                if (aVar2 != null) {
                    Object obj2 = aVar2.f4597e;
                    if (obj2 instanceof ArrayList) {
                        o.e(obj2, "null cannot be cast to non-null type java.util.ArrayList<*>{ kotlin.collections.TypeAliasesKt.ArrayList<*> }");
                        obj = ((ArrayList) obj2).get(i16);
                    }
                }
            }
            o.e(obj, "null cannot be cast to non-null type kotlin.String");
            c.f437756k = (String) obj;
        } else if (o.b(tag, "slim")) {
            c.f437757l = i16;
        } else if (o.b(tag, "skin")) {
            c.f437758m = i16;
        }
        c.f437759n = true;
        U();
    }

    @Override // wm0.o
    public void m(float f16) {
        CameraCharacteristics cameraCharacteristics;
        if (this.f393519u || (cameraCharacteristics = this.H) == null || this.E == null) {
            return;
        }
        try {
            try {
                o.d(cameraCharacteristics);
                Rect rect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
                o.d(rect);
                int iWidth = rect.width() - fi5.d.b(rect.width() / f16);
                int iHeight = rect.height() - fi5.d.b(rect.height() / f16);
                this.N = new Rect(iWidth / 2, iHeight / 2, rect.width() - (iWidth / 2), rect.height() - (iHeight / 2));
                CaptureRequest.Builder builder = this.E;
                o.d(builder);
                builder.set(CaptureRequest.SCALER_CROP_REGION, this.N);
                if (!this.K) {
                    try {
                        CameraCaptureSession cameraCaptureSession = this.F;
                        if (cameraCaptureSession != null) {
                            CaptureRequest.Builder builder2 = this.E;
                            o.d(builder2);
                            cameraCaptureSession.setRepeatingRequest(builder2.build(), this.T, this.f393503e.f424783d);
                        }
                    } catch (CameraAccessException unused) {
                    }
                }
            } finally {
                this.f393519u = false;
            }
        } catch (Exception e16) {
            m2.e(this.f437773y, "setForceZoomTargetRatio error: %s", e16.getMessage());
        }
    }

    @Override // wm0.o
    public Rect n(float f16, float f17, float f18, int i16, int i17) {
        int i18 = (int) (f18 * 4);
        Rect rect = this.f437770J;
        o.d(rect);
        int iWidth = ((int) f16) - ((rect.width() / i18) / 2);
        Rect rect2 = this.f437770J;
        o.d(rect2);
        int i19 = rect2.left;
        Rect rect3 = this.f437770J;
        o.d(rect3);
        int i26 = rect3.right;
        Rect rect4 = this.f437770J;
        o.d(rect4);
        int iWidth2 = i26 - (rect4.width() / i18);
        if (iWidth <= iWidth2) {
            if (iWidth < i19) {
                iWidth = i19;
            }
            iWidth2 = iWidth;
        }
        int i27 = (int) f17;
        Rect rect5 = this.f437770J;
        o.d(rect5);
        int iWidth3 = i27 - ((rect5.width() / i18) / 2);
        Rect rect6 = this.f437770J;
        o.d(rect6);
        int i28 = rect6.top;
        Rect rect7 = this.f437770J;
        o.d(rect7);
        int i29 = rect7.bottom;
        Rect rect8 = this.f437770J;
        o.d(rect8);
        int iWidth4 = i29 - (rect8.width() / i18);
        if (iWidth3 <= iWidth4) {
            if (iWidth3 < i28) {
                iWidth3 = i28;
            }
            iWidth4 = iWidth3;
        }
        Rect rect9 = this.f437770J;
        o.d(rect9);
        float fWidth = iWidth2 + (rect9.width() / i18);
        o.d(this.f437770J);
        RectF rectF = new RectF(iWidth2, iWidth4, fWidth, iWidth4 + (r1.width() / i18));
        b bVar = this.I;
        o.d(bVar);
        RectF rectF2 = new RectF();
        Matrix matrix = bVar.f437745a;
        if (matrix != null) {
            matrix.mapRect(rectF2, rectF);
        }
        return new Rect(Math.round(rectF2.left), Math.round(rectF2.top), Math.round(rectF2.right), Math.round(rectF2.bottom));
    }

    @Override // wm0.o
    public String o() {
        CaptureRequest captureRequest = this.G;
        if (captureRequest == null) {
            o.o("previewRequest");
            throw null;
        }
        Integer num = (Integer) captureRequest.get(CaptureRequest.CONTROL_AF_MODE);
        if (num == null || num.intValue() != 1) {
            if (num != null && num.intValue() == 4) {
                return "continue-picture";
            }
            if (num != null && num.intValue() == 3) {
                return "continue-video";
            }
        }
        return "auto";
    }

    @Override // wm0.o
    public void p() {
        if (G()) {
            int i16 = xm0.c.f424779o;
            this.f393503e.removeMessages(4354);
        }
    }

    @Override // wm0.o
    public void q(SurfaceTexture surfaceTexture, boolean z16, int i16) throws InterruptedException, CameraAccessException {
        Semaphore semaphore = this.B;
        semaphore.acquire();
        semaphore.release();
        this.f393512n = surfaceTexture;
        this.f393507i = z16;
        this.f393514p = i16;
        Z(surfaceTexture, null, i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0096 A[Catch: Exception -> 0x009e, TRY_LEAVE, TryCatch #0 {Exception -> 0x009e, blocks: (B:51:0x005e, B:53:0x006d, B:54:0x0072, B:56:0x0076, B:58:0x007a, B:63:0x008b, B:65:0x0096, B:59:0x0080, B:61:0x0084), top: B:73:0x005e }] */
    @Override // wm0.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void r(android.graphics.SurfaceTexture r12, boolean r13, java.lang.Float r14, int r15) throws java.lang.InterruptedException, android.hardware.camera2.CameraAccessException {
        /*
            r11 = this;
            java.util.concurrent.Semaphore r0 = r11.B
            r0.acquire()
            r0.release()
            r11.f393512n = r12
            r11.f393507i = r13
            r11.f393514p = r15
            r11.f393516r = r14
            if (r14 == 0) goto Le2
            float r13 = r14.floatValue()
            boolean r14 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r0 = android.os.SystemClock.elapsedRealtime()
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r2 = "start startPreviewWithGPU,Looper.myLooper(): "
            r14.<init>(r2)
            android.os.Looper r2 = android.os.Looper.myLooper()
            r14.append(r2)
            java.lang.String r2 = "  ,surfaceTexture:"
            r14.append(r2)
            r14.append(r12)
            java.lang.String r2 = ", surface:null"
            r14.append(r2)
            java.lang.String r14 = r14.toString()
            java.lang.String r2 = r11.f437773y
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r14, r3)
            boolean r14 = r11.G()
            if (r14 == 0) goto L50
            java.lang.String r12 = "startPreviewWithGPU, camera previewing"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r12, r3)
            goto Le5
        L50:
            android.hardware.camera2.CameraManager r14 = r11.C
            java.lang.String r4 = ym0.c.f437748c
            if (r14 == 0) goto Ldb
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 == 0) goto L5e
            goto Ldb
        L5e:
            kotlin.jvm.internal.o.d(r4)     // Catch: java.lang.Exception -> L9e
            android.hardware.camera2.CameraCharacteristics r14 = r14.getCameraCharacteristics(r4)     // Catch: java.lang.Exception -> L9e
            r11.H = r14     // Catch: java.lang.Exception -> L9e
            boolean r13 = r11.X(r13, r15)     // Catch: java.lang.Exception -> L9e
            if (r13 != 0) goto L72
            r11.Z(r12, r3, r15)     // Catch: java.lang.Exception -> L9e
            goto Le5
        L72:
            boolean r13 = r11.L     // Catch: java.lang.Exception -> L9e
            if (r13 == 0) goto L80
            android.hardware.camera2.CameraDevice r13 = r11.D     // Catch: java.lang.Exception -> L9e
            if (r13 == 0) goto L8a
            r14 = 3
            android.hardware.camera2.CaptureRequest$Builder r13 = r13.createCaptureRequest(r14)     // Catch: java.lang.Exception -> L9e
            goto L8b
        L80:
            android.hardware.camera2.CameraDevice r13 = r11.D     // Catch: java.lang.Exception -> L9e
            if (r13 == 0) goto L8a
            r14 = 1
            android.hardware.camera2.CaptureRequest$Builder r13 = r13.createCaptureRequest(r14)     // Catch: java.lang.Exception -> L9e
            goto L8b
        L8a:
            r13 = r3
        L8b:
            r11.E = r13     // Catch: java.lang.Exception -> L9e
            r11.Y()     // Catch: java.lang.Exception -> L9e
            boolean r12 = r11.Q(r12, r3)     // Catch: java.lang.Exception -> L9e
            if (r12 == 0) goto Lc3
            wm0.a r12 = wm0.a.f393496e     // Catch: java.lang.Exception -> L9e
            r11.f393506h = r12     // Catch: java.lang.Exception -> L9e
            r12 = 0
            r11.S = r12     // Catch: java.lang.Exception -> L9e
            goto Lc3
        L9e:
            r12 = move-exception
            android.os.Looper r13 = android.os.Looper.myLooper()
            java.lang.String r12 = r12.getMessage()
            java.lang.Object[] r12 = new java.lang.Object[]{r13, r12}
            java.lang.String r13 = "start preview FAILED, %s, %s"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r13, r12)
            java.lang.String r12 = "MicroMsg.MediaEditorIDKeyStat"
            java.lang.String r13 = "markCameraOpenFailed"
            com.tencent.mm.sdk.platformtools.m2.j(r12, r13, r3)
            com.tencent.mm.plugin.report.service.g0 r4 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r5 = 985(0x3d9, double:4.867E-321)
            r7 = 5
            r9 = 1
            r4.B(r5, r7, r9)
        Lc3:
            long r12 = android.os.SystemClock.elapsedRealtime()
            long r12 = r12 - r0
            java.lang.Long r12 = java.lang.Long.valueOf(r12)
            android.os.Looper r13 = android.os.Looper.myLooper()
            java.lang.Object[] r12 = new java.lang.Object[]{r12, r13}
            java.lang.String r13 = "start preview end, use %dms %s"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r13, r12)
            goto Le5
        Ldb:
            java.lang.String r12 = "startPreviewWithGPURatio error"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r12, r3)
            goto Le5
        Le2:
            r11.q(r12, r13, r15)
        Le5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ym0.j.r(android.graphics.SurfaceTexture, boolean, java.lang.Float, int):void");
    }

    @Override // wm0.o
    public void release() {
        this.f393506h = wm0.a.f393495d;
        if (this.D != null) {
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Object[] objArr = {Looper.myLooper()};
            String str = this.f437773y;
            m2.j(str, "release camera beg, %s", objArr);
            this.f393503e.removeCallbacksAndMessages(null);
            P();
            Surface surface = this.M;
            if (surface != null) {
                surface.release();
            }
            m2.j(str, "release camera end, use %dms, %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Looper.myLooper());
        }
        this.f393517s = null;
        this.f393520v = false;
        m2.j("MicroMsg.Camera2ProcessIDKeyStat", "markCamera2Release", null);
        g0.INSTANCE.B(1099L, 3L, 1L);
    }

    @Override // wm0.o
    public void s(boolean z16) {
        c cVar = c.f437746a;
        CaptureRequest.Builder builder = this.E;
        o.d(builder);
        cVar.f(z16, builder);
    }

    @Override // wm0.o
    public void setFlashMode(int i16) {
        CameraCharacteristics cameraCharacteristics;
        CaptureRequest.Builder builder = this.E;
        if (builder != null) {
            c cVar = c.f437746a;
            if (i16 == 1) {
                cVar.f(true, builder);
                return;
            }
            if (i16 == 2) {
                cVar.f(false, builder);
            } else {
                if (i16 != 3) {
                    return;
                }
                CameraManager cameraManager = c.f437747b;
                if (xn.a.a((cameraManager == null || (cameraCharacteristics = cameraManager.getCameraCharacteristics(String.valueOf(c.f437748c))) == null) ? null : (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES), 2)) {
                    builder.set(CaptureRequest.CONTROL_AE_MODE, 2);
                }
            }
        }
    }

    @Override // wm0.o
    public void t(boolean z16, boolean z17, int i16) {
        if (this.D == null || !G()) {
            return;
        }
        try {
            try {
            } catch (Exception e16) {
                m2.e(this.f437773y, "triggerSmallZoom error: %s", e16.getMessage());
            }
            if (this.f393519u) {
                return;
            }
            this.f393519u = true;
            CaptureRequest.Builder builder = this.E;
            Rect rect = builder != null ? (Rect) builder.get(CaptureRequest.SCALER_CROP_REGION) : null;
            CameraCharacteristics cameraCharacteristics = this.H;
            Rect rect2 = cameraCharacteristics != null ? (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE) : null;
            o.d(rect2);
            float fWidth = rect2.width();
            o.d(rect);
            float fWidth2 = fWidth / rect.width();
            CameraCharacteristics cameraCharacteristics2 = this.H;
            o.d(cameraCharacteristics2);
            Float fValueOf = (Float) cameraCharacteristics2.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
            if (fValueOf == null) {
                fValueOf = Float.valueOf(0.0f);
            }
            float fFloatValue = fValueOf.floatValue();
            float f16 = this.A;
            if (!z16) {
                fFloatValue = 1.0f;
                if (fWidth2 == 1.0f) {
                    return;
                }
                float f17 = fWidth2 - f16;
                if (f17 > 1.0f) {
                    fFloatValue = f17;
                }
            } else {
                if (fWidth2 >= fFloatValue) {
                    return;
                }
                float f18 = fWidth2 + f16;
                if (f18 < fFloatValue) {
                    fFloatValue = f18;
                }
            }
            float fWidth3 = rect2.width() / fFloatValue;
            float fHeight = rect2.height() / fFloatValue;
            float f19 = 2;
            float fWidth4 = (rect2.width() - fWidth3) / f19;
            float fHeight2 = (rect2.height() - fHeight) / f19;
            Rect rect3 = new Rect((int) fWidth4, (int) fHeight2, (int) (fWidth4 + fWidth3), (int) (fHeight2 + fHeight));
            CaptureRequest.Builder builder2 = this.E;
            if (builder2 != null) {
                builder2.set(CaptureRequest.SCALER_CROP_REGION, rect3);
            }
            if (!this.K) {
                try {
                    CameraCaptureSession cameraCaptureSession = this.F;
                    if (cameraCaptureSession != null) {
                        CaptureRequest.Builder builder3 = this.E;
                        o.d(builder3);
                        cameraCaptureSession.setRepeatingRequest(builder3.build(), this.T, this.f393503e.f424783d);
                    }
                } catch (CameraAccessException unused) {
                }
            }
        } finally {
            this.f393519u = false;
        }
    }

    @Override // wm0.o
    public void u(int i16, int i17) {
        if (this.f393518t > 0) {
            return;
        }
        Point pointH = oj.h(a3.f181960a);
        int i18 = pointH.y;
        Object[] objArr = {Integer.valueOf(i16), pointH};
        String str = this.f437773y;
        m2.j(str, "calcScrollZoomStep, recordButtonTopLocation: %s, screenSize: %s", objArr);
        if (i18 / 2 >= i16) {
            return;
        }
        try {
            CameraCharacteristics cameraCharacteristics = this.H;
            o.d(cameraCharacteristics);
            Float fValueOf = (Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
            if (fValueOf == null) {
                fValueOf = Float.valueOf(0.0f);
            }
            float fFloatValue = fValueOf.floatValue();
            double d16 = fFloatValue / ((i16 / 3.0d) / i17);
            if (d16 > 0.0d) {
                this.f393518t = ((int) d16) + 1;
            }
            m2.j(str, "scrollSmallZoomStep: %s, maxZoom: %s", Integer.valueOf(this.f393518t), Float.valueOf(fFloatValue));
        } catch (Exception e16) {
            m2.e(str, "calcScrollZoomStep error: %s", e16.getMessage());
        }
    }

    @Override // wm0.o
    public void v(v63.o oVar) {
    }

    @Override // wm0.o
    public Point w(boolean z16) {
        Point point;
        v63.g0 g0Var = this.f393509k;
        if (z16 && (point = this.f393517s) != null) {
            o.d(point);
            return point;
        }
        return new Point(g0Var.f379380c, g0Var.f379379b);
    }

    @Override // wm0.o
    public int x(int i16, int i17) {
        int i18 = 0;
        if (i17 != 0) {
            if (i17 == 1) {
                i18 = 90;
            } else if (i17 == 2) {
                i18 = 180;
            } else if (i17 == 3) {
                i18 = 270;
            }
        }
        if (this.f393505g) {
            c cVar = c.f437746a;
            return ((c.f437749d - i18) + v2helper.VOIP_ENC_HEIGHT_LV1) % v2helper.VOIP_ENC_HEIGHT_LV1;
        }
        c cVar2 = c.f437746a;
        return (360 - ((c.f437749d + i18) % v2helper.VOIP_ENC_HEIGHT_LV1)) % v2helper.VOIP_ENC_HEIGHT_LV1;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00c8 A[Catch: CameraAccessException -> 0x00f2, TRY_ENTER, TryCatch #0 {CameraAccessException -> 0x00f2, blocks: (B:117:0x00c2, B:120:0x00c8, B:122:0x00d1, B:124:0x00e5), top: B:129:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00e5 A[Catch: CameraAccessException -> 0x00f2, TRY_ENTER, TRY_LEAVE, TryCatch #0 {CameraAccessException -> 0x00f2, blocks: (B:117:0x00c2, B:120:0x00c8, B:122:0x00d1, B:124:0x00e5), top: B:129:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0055  */
    @Override // wm0.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean y(android.graphics.Rect r12, android.graphics.Rect r13) throws android.hardware.camera2.CameraAccessException {
        /*
            Method dump skipped, instructions count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ym0.j.y(android.graphics.Rect, android.graphics.Rect):boolean");
    }

    @Override // wm0.o
    public wm0.c z() {
        int i16;
        Point point;
        int i17;
        Point point2;
        Integer num;
        Integer num2;
        boolean z16 = false;
        String str = this.f437773y;
        m2.o(str, "generateCameraConfig", new Object[0]);
        if (this.D == null) {
            m2.j(str, "generateCameraConfig, camera is null!!", null);
            return null;
        }
        if (!G()) {
            m2.j(str, "generateCameraConfig, camera not previewing", null);
            return null;
        }
        CameraDevice cameraDevice = this.D;
        v63.g0 g0Var = this.f393509k;
        if (cameraDevice == null || this.C == null) {
            i16 = 0;
        } else {
            try {
                i16 = (!this.f393507i || (point = this.f393517s) == null) ? g0Var.f379380c : point.x;
            } catch (Exception e16) {
                m2.e(str, "getPreviewWidth: %s", e16.getMessage());
            }
        }
        wm0.c.f393523c = i16;
        if (this.D == null) {
            i17 = 0;
        } else {
            try {
                i17 = (!this.f393507i || (point2 = this.f393517s) == null) ? g0Var.f379379b : point2.y;
            } catch (Exception e17) {
                m2.e(str, "getPreviewHeight: %s", e17.getMessage());
            }
        }
        wm0.c.f393522b = i17;
        CameraCharacteristics cameraCharacteristics = this.H;
        if (cameraCharacteristics != null && (((num = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION)) != null && num.intValue() == 90) || ((num2 = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION)) != null && num2.intValue() == 270))) {
            z16 = true;
        }
        int i18 = g0Var.f379380c;
        wm0.c.f393526f = i18;
        int i19 = g0Var.f379379b;
        wm0.c.f393527g = i19;
        if (z16) {
            wm0.c.f393526f = i19;
            wm0.c.f393527g = i18;
        }
        wm0.c.f393524d = G() ? c.f437749d : -1;
        wm0.c.f393528h = !this.f393505g;
        wm0.c.f393529i = this.f393507i;
        return this.f393510l;
    }
}
