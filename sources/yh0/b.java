package yh0;

import android.content.Context;
import android.graphics.RectF;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import android.util.SparseArray;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLivePlayer;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.webrtc.EglBase;
import ri0.a2;
import v52.f5;

/* loaded from: classes13.dex */
public class b implements a {
    public static final float[] R = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
    public static final float[] S = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
    public bi0.e H;
    public bi0.c I;

    /* renamed from: J */
    public final bi0.d f436834J;
    public rm0.e K;

    /* renamed from: b */
    public final FloatBuffer f436836b;

    /* renamed from: c */
    public final FloatBuffer f436837c;

    /* renamed from: h */
    public int f436842h;

    /* renamed from: i */
    public int f436843i;

    /* renamed from: j */
    public int f436844j;

    /* renamed from: k */
    public int f436845k;

    /* renamed from: l */
    public int f436846l;

    /* renamed from: m */
    public int f436847m;

    /* renamed from: n */
    public int f436848n;

    /* renamed from: o */
    public int f436849o;

    /* renamed from: w */
    public boolean f436857w;

    /* renamed from: x */
    public boolean f436858x;

    /* renamed from: y */
    public EGL10 f436859y;

    /* renamed from: a */
    public final String f436835a = "CustomGLRenderImp_" + hashCode();

    /* renamed from: d */
    public final int f436838d = 30;

    /* renamed from: e */
    public final SparseArray f436839e = new SparseArray();

    /* renamed from: f */
    public final SparseArray f436840f = new SparseArray();

    /* renamed from: g */
    public int f436841g = 0;

    /* renamed from: p */
    public boolean f436850p = false;

    /* renamed from: q */
    public int f436851q = 0;

    /* renamed from: r */
    public int f436852r = 0;

    /* renamed from: s */
    public int f436853s = 0;

    /* renamed from: t */
    public int f436854t = 0;

    /* renamed from: u */
    public int f436855u = -1;

    /* renamed from: v */
    public int f436856v = -1;

    /* renamed from: z */
    public EGLDisplay f436860z = null;
    public EGLContext A = null;
    public EGLSurface B = null;
    public EGLContext C = null;
    public android.opengl.EGLDisplay D = null;
    public android.opengl.EGLContext E = null;
    public android.opengl.EGLSurface F = null;
    public android.opengl.EGLContext G = null;
    public final float[] L = {-1.0f, -1.0f, -1.0f, -1.0f};
    public float[] M = null;
    public int N = 0;
    public final int[] O = {12339, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, EglBase.EGL_RECORDABLE_ANDROID, 1, 12344};
    public sm0.a P = null;
    public final float[] Q = {-1.0f, -1.0f, -1.0f, -1.0f};

    public b() {
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f436836b = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(R).position(0);
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f436837c = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.put(S).position(0);
        this.f436834J = new bi0.d();
    }

    public final void a() {
        if ((n(this.L) || this.f436846l == -1) && this.N <= 0 && (this.f436847m == -1 || n(this.Q))) {
            GLES20.glDisable(3042);
        } else {
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(770, 0);
        }
    }

    public final boolean b(String str) {
        boolean z16 = this.f436858x;
        String str2 = this.f436835a;
        boolean z17 = false;
        if (!z16 && this.f436859y != null) {
            while (true) {
                int iEglGetError = this.f436859y.eglGetError();
                if (iEglGetError == 12288) {
                    break;
                }
                m2.e(str2, str + ": EGL error: 0x" + Integer.toHexString(iEglGetError), null);
                z17 = true;
            }
        } else {
            while (true) {
                int iEglGetError2 = EGL14.eglGetError();
                if (iEglGetError2 == 12288) {
                    break;
                }
                m2.e(str2, str + ": EGL14 error: 0x" + Integer.toHexString(iEglGetError2), null);
                z17 = true;
            }
        }
        return z17;
    }

    public final int c(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return 0;
        }
        m2.e(this.f436835a, str + ": EGL error: 0x" + Integer.toHexString(iGlGetError), null);
        return iGlGetError;
    }

    public int d(String str, int i16) {
        int iGlCreateShader = GLES20.glCreateShader(i16);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        String str2 = "Could not compile shader " + i16 + ":";
        String str3 = this.f436835a;
        m2.e(str3, str2, null);
        m2.e(str3, " " + GLES20.glGetShaderInfoLog(iGlCreateShader), null);
        GLES20.glDeleteShader(iGlCreateShader);
        return 0;
    }

    public boolean e() {
        int iD;
        int iD2 = d("uniform mat4 u_MVPMatrix;\n                            attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = u_MVPMatrix * position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", 35633);
        if (iD2 == 0 || (iD = d("varying highp vec2 textureCoordinate;\n \nuniform sampler2D inputImageTexture;\nuniform highp float rect[4];\nuniform highp float rect2[4];\nuniform highp float revertAlphaRect[36];\nuniform int revertCount;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n     if (textureCoordinate.x>rect[0] && textureCoordinate.x<rect[1] && textureCoordinate.y>rect[2] && textureCoordinate.y<rect[3]) gl_FragColor.a = 0.0;\n     if ((rect2[0]>=0.0 && rect2[1]>=0.0 && rect2[2]>=0.0 && rect2[3]>=0.0) && (textureCoordinate.x<rect2[0] || textureCoordinate.x>rect2[1] || textureCoordinate.y<rect2[2] || textureCoordinate.y>rect2[3])) gl_FragColor.a = 0.0;\n     if (revertCount > 0 && revertCount <= 9) {\n         gl_FragColor.a = 0.0;\n         for (int i = 0; i < revertCount; i++) {\n             if (textureCoordinate.x >= revertAlphaRect[i*4] && textureCoordinate.x <= revertAlphaRect[i*4+1] && textureCoordinate.y >= revertAlphaRect[i*4+2] && textureCoordinate.y <= revertAlphaRect[i*4+3]) {\n                 gl_FragColor.a = 1.0;\n                 break;\n             }\n         }\n     }}", 35632)) == 0) {
            return false;
        }
        this.f436841g = GLES20.glCreateProgram();
        if (c("glCreateProgram") != 0) {
            return false;
        }
        GLES20.glAttachShader(this.f436841g, iD2);
        if (c("glAttachShader") != 0) {
            return false;
        }
        GLES20.glAttachShader(this.f436841g, iD);
        if (c("glAttachShader") != 0) {
            return false;
        }
        GLES20.glLinkProgram(this.f436841g);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(this.f436841g, 35714, iArr, 0);
        if (iArr[0] != 1) {
            String str = this.f436835a;
            m2.e(str, "Could not link program: ", null);
            m2.e(str, GLES20.glGetProgramInfoLog(this.f436841g), null);
            GLES20.glDeleteProgram(this.f436841g);
            this.f436841g = 0;
            return false;
        }
        GLES20.glUseProgram(this.f436841g);
        this.f436842h = GLES20.glGetAttribLocation(this.f436841g, "position");
        this.f436843i = GLES20.glGetUniformLocation(this.f436841g, "inputImageTexture");
        this.f436845k = GLES20.glGetAttribLocation(this.f436841g, "inputTextureCoordinate");
        this.f436844j = GLES20.glGetUniformLocation(this.f436841g, "u_MVPMatrix");
        this.f436846l = GLES20.glGetUniformLocation(this.f436841g, "rect");
        this.f436847m = GLES20.glGetUniformLocation(this.f436841g, "rect2");
        this.f436848n = GLES20.glGetUniformLocation(this.f436841g, "revertCount");
        this.f436849o = GLES20.glGetUniformLocation(this.f436841g, "revertAlphaRect");
        GLES20.glEnableVertexAttribArray(this.f436842h);
        GLES20.glEnableVertexAttribArray(this.f436845k);
        if (this.f436842h == -1 || this.f436843i == -1 || this.f436845k == -1 || c("AdjustResidueFilter") != 0) {
            throw new RuntimeException("Shaders create failed");
        }
        return true;
    }

    public boolean f() {
        int iD;
        int iD2 = d("uniform mat4 u_MVPMatrix;\n                            \n                                                     attribute vec4 position;\n                             attribute vec4 inputTextureCoordinate;\n               \n                                                     varying vec2 textureCoordinate;\n                      \n                                                     // The entry point for our vertex shader.\n            void main()\n                                          {\n                                                        textureCoordinate = inputTextureCoordinate.xy;\n       gl_Position = u_MVPMatrix * position;\n            }\n                                                    ", 35633);
        if (iD2 == 0 || (iD = d("varying highp vec2 textureCoordinate;\n \nuniform sampler2D inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}", 35632)) == 0) {
            return false;
        }
        this.f436841g = GLES20.glCreateProgram();
        if (c("glCreateProgram") != 0) {
            return false;
        }
        GLES20.glAttachShader(this.f436841g, iD2);
        if (c("glAttachShader") != 0) {
            return false;
        }
        GLES20.glAttachShader(this.f436841g, iD);
        if (c("glAttachShader") != 0) {
            return false;
        }
        GLES20.glLinkProgram(this.f436841g);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(this.f436841g, 35714, iArr, 0);
        if (iArr[0] != 1) {
            String str = this.f436835a;
            m2.e(str, "Could not link program: ", null);
            m2.e(str, GLES20.glGetProgramInfoLog(this.f436841g), null);
            GLES20.glDeleteProgram(this.f436841g);
            this.f436841g = 0;
            return false;
        }
        GLES20.glUseProgram(this.f436841g);
        this.f436842h = GLES20.glGetAttribLocation(this.f436841g, "position");
        this.f436843i = GLES20.glGetUniformLocation(this.f436841g, "inputImageTexture");
        this.f436845k = GLES20.glGetAttribLocation(this.f436841g, "inputTextureCoordinate");
        this.f436844j = GLES20.glGetUniformLocation(this.f436841g, "u_MVPMatrix");
        GLES20.glEnableVertexAttribArray(this.f436842h);
        GLES20.glEnableVertexAttribArray(this.f436845k);
        if (this.f436842h == -1 || this.f436843i == -1 || this.f436845k == -1 || this.f436844j == -1 || c("AdjustResidueFilter") != 0) {
            throw new RuntimeException("Shaders create failed");
        }
        return true;
    }

    public void g() {
        EGLDisplay eGLDisplay = this.f436860z;
        if (eGLDisplay != null) {
            EGL10 egl10 = this.f436859y;
            EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
            egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            EGLSurface eGLSurface2 = this.B;
            if (eGLSurface2 != null) {
                this.f436859y.eglDestroySurface(this.f436860z, eGLSurface2);
            }
            EGLContext eGLContext = this.A;
            if (eGLContext != null) {
                this.f436859y.eglDestroyContext(this.f436860z, eGLContext);
            }
            this.f436859y.eglTerminate(this.f436860z);
            this.B = null;
            this.f436860z = null;
        }
    }

    public void h() {
        android.opengl.EGLDisplay eGLDisplay = this.D;
        if (eGLDisplay != null) {
            android.opengl.EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            android.opengl.EGLSurface eGLSurface2 = this.F;
            if (eGLSurface2 != null) {
                EGL14.eglDestroySurface(this.D, eGLSurface2);
            }
            android.opengl.EGLContext eGLContext = this.E;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.D, eGLContext);
            }
            EGL14.eglTerminate(this.D);
            this.F = null;
            this.D = null;
        }
    }

    public void i(Surface surface) {
        m2.j(this.f436835a, "eglSetupSurface: egl14", null);
        if (surface == null) {
            throw new RuntimeException("eglSetupSurface: surface cannot be null");
        }
        if (this.D == null) {
            throw new RuntimeException("eglSetupSurface: mEGLDisplay14 cannot be null");
        }
        if (this.F != null) {
            p();
            EGL14.eglDestroySurface(this.D, this.F);
            this.F = null;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.D, this.O, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            throw new RuntimeException("eglSetupSurface: unable to find RGB888+recordable ES2 EGL config");
        }
        android.opengl.EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(this.D, eGLConfigArr[0], surface, new int[]{12344}, 0);
        this.F = eGLSurfaceEglCreateWindowSurface;
        if (eGLSurfaceEglCreateWindowSurface == null || b("eglSetupSurface14")) {
            h();
            throw new RuntimeException("eglSetupSurface: create failed");
        }
    }

    public Size j() {
        boolean zEglQuerySurface;
        boolean zEglQuerySurface2;
        int[] iArr = new int[1];
        int[] iArr2 = new int[1];
        if (this.f436858x) {
            zEglQuerySurface = EGL14.eglQuerySurface(this.D, this.F, 12375, iArr, 0);
            zEglQuerySurface2 = EGL14.eglQuerySurface(this.D, this.F, 12374, iArr2, 0);
        } else {
            zEglQuerySurface = this.f436859y.eglQuerySurface(this.f436860z, this.B, 12375, iArr);
            zEglQuerySurface2 = this.f436859y.eglQuerySurface(this.f436860z, this.B, 12374, iArr2);
        }
        return (zEglQuerySurface && zEglQuerySurface2) ? new Size(iArr[0], iArr2[0]) : new Size(0, 0);
    }

    public void k() {
        m2.j(this.f436835a, "initGLComponentWithoutSurface: egl14", null);
        android.opengl.EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.D = eGLDisplayEglGetDisplay;
        if (this.f436860z == EGL10.EGL_NO_DISPLAY) {
            throw new RuntimeException("initGLComponentWithoutSurface: unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            this.D = null;
            throw new RuntimeException("initGLComponentWithoutSurface: unable to initialize EGL14");
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.D, this.O, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            throw new RuntimeException("initGLComponentWithoutSurface: unable to find RGB888+recordable ES2 EGL config");
        }
        android.opengl.EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.D, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
        this.E = eGLContextEglCreateContext;
        if (eGLContextEglCreateContext == null || b("eglCreateContext14")) {
            h();
            throw new RuntimeException("initGLComponentWithoutSurface: eglcontext14 create failed");
        }
        this.f436857w = true;
        this.f436858x = true;
        p();
    }

    public void l(Object obj, Surface surface) {
        int i16;
        String str;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        SparseArray sparseArray = this.f436839e;
        Integer num = (Integer) sparseArray.get(iHashCode);
        int iIntValue = num != null ? num.intValue() : 0;
        int i17 = 0;
        while (true) {
            int size = sparseArray.size();
            i16 = this.f436838d;
            str = this.f436835a;
            if (i17 >= size) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i17);
            if (((Integer) sparseArray.valueAt(i17)).intValue() >= i16) {
                m2.j(str, "error report", null);
                SparseArray sparseArray2 = this.f436840f;
                if (sparseArray2.get(iKeyAt) == null || !((Boolean) sparseArray2.get(iKeyAt)).booleanValue()) {
                    qh0.g gVar = qh0.g.f336979a;
                    String msg = "over code: " + iKeyAt;
                    kotlin.jvm.internal.o.g(msg, "msg");
                    if (qh0.g.f336980b != null) {
                        ah0.z.a(np2.b.f313277b, "eglContextCreateFail", false, null, null, false, false, new f5(msg), 60, null);
                    }
                    sparseArray2.put(iKeyAt, Boolean.TRUE);
                }
            }
            i17++;
        }
        if (iIntValue >= i16) {
            m2.j(str, "initGlComponent fail, EGL_CONTEXT_CREATE_REMAINING_TIME: " + iIntValue, null);
            return;
        }
        int i18 = iIntValue + 1;
        sparseArray.put(iHashCode, Integer.valueOf(i18));
        if (obj instanceof android.opengl.EGLContext) {
            this.f436858x = true;
            m2.j(str, "init use android.opengl.EGLContext: " + obj + " remaining create time: " + i18, null);
            android.opengl.EGLContext eGLContext = (android.opengl.EGLContext) obj;
            m2.j(str, "init egl14", null);
            android.opengl.EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
            this.D = eGLDisplayEglGetDisplay;
            if (this.f436860z == EGL10.EGL_NO_DISPLAY) {
                throw new RuntimeException("unable to get EGL14 display");
            }
            int[] iArr = new int[2];
            if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
                this.D = null;
                throw new RuntimeException("unable to initialize EGL14");
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            if (!EGL14.eglChooseConfig(this.D, new int[]{12339, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, EglBase.EGL_RECORDABLE_ANDROID, 1, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
                throw new RuntimeException("unable to find RGB888+recordable ES2 EGL config");
            }
            android.opengl.EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.D, eGLConfigArr[0], eGLContext, new int[]{12440, 2, 12344}, 0);
            this.E = eGLContextEglCreateContext;
            if (eGLContextEglCreateContext == null || b("eglCreateContext14")) {
                h();
                throw new RuntimeException("eglcontext14 create failed");
            }
            android.opengl.EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(this.D, eGLConfigArr[0], surface, new int[]{12344}, 0);
            this.F = eGLSurfaceEglCreateWindowSurface;
            if (eGLSurfaceEglCreateWindowSurface == null || b("eglCreateWindowSurface14")) {
                h();
                throw new RuntimeException("eglsurface14 create failed");
            }
            this.G = eGLContext;
            this.f436857w = true;
            return;
        }
        if (!(obj instanceof EGLContext)) {
            m2.j(str, "not support eglContext", null);
            this.f436857w = false;
            return;
        }
        this.f436858x = false;
        m2.j(str, "init use javax.microedition.khronos.egl.EGLContext: " + obj + " remaining create time: " + i18, null);
        EGLContext eGLContext2 = (EGLContext) obj;
        m2.j(str, "init egl", null);
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.f436859y = egl10;
        EGLDisplay eGLDisplayEglGetDisplay2 = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.f436860z = eGLDisplayEglGetDisplay2;
        EGL10 egl102 = this.f436859y;
        if (eGLDisplayEglGetDisplay2 == EGL10.EGL_NO_DISPLAY) {
            throw new RuntimeException("unable to get EGL14 display");
        }
        if (!egl102.eglInitialize(eGLDisplayEglGetDisplay2, new int[2])) {
            this.f436860z = null;
            throw new RuntimeException("unable to initialize EGL14");
        }
        javax.microedition.khronos.egl.EGLConfig[] eGLConfigArr2 = new javax.microedition.khronos.egl.EGLConfig[1];
        if (!this.f436859y.eglChooseConfig(this.f436860z, new int[]{12339, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, EglBase.EGL_RECORDABLE_ANDROID, 1, 12344}, eGLConfigArr2, 1, new int[1])) {
            throw new RuntimeException("unable to find RGB888+recordable ES2 EGL config");
        }
        EGLContext eGLContextEglCreateContext2 = this.f436859y.eglCreateContext(this.f436860z, eGLConfigArr2[0], eGLContext2, new int[]{12440, 2, 12344});
        this.A = eGLContextEglCreateContext2;
        if (eGLContextEglCreateContext2 == null || b("eglCreateContext")) {
            g();
            throw new RuntimeException("eglcontext create failed");
        }
        EGLSurface eGLSurfaceEglCreateWindowSurface2 = this.f436859y.eglCreateWindowSurface(this.f436860z, eGLConfigArr2[0], surface, new int[]{12344});
        this.B = eGLSurfaceEglCreateWindowSurface2;
        if (eGLSurfaceEglCreateWindowSurface2 == null || b("eglCreateWindowSurface")) {
            g();
            throw new RuntimeException("eglsurface create failed");
        }
        this.C = eGLContext2;
        this.f436857w = true;
    }

    public void m(Context context) {
        if (this.H == null) {
            this.H = new bi0.e();
        }
        if (this.I == null) {
            this.I = new bi0.c(context);
        }
        bi0.e eVar = this.H;
        eVar.getClass();
        float[] fArr = new float[8103];
        float[] fArr2 = new float[5402];
        short[] sArr = new short[16206];
        float f16 = 72;
        double d16 = 6.283185307179586d / f16;
        float f17 = 36;
        double d17 = 3.141592653589793d / f17;
        double d18 = 1.0f / f16;
        double d19 = 1.0f / f17;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        for (int i19 = 36; i16 <= i19; i19 = 36) {
            int i26 = 0;
            for (int i27 = 72; i26 <= i27; i27 = 72) {
                double d26 = i26;
                double d27 = d16;
                fArr2[i17 + 0] = (float) (d26 * d18);
                double d28 = d18;
                double d29 = i16;
                fArr2[i17 + 1] = (float) (d29 * d19);
                double d36 = d29 * d17;
                double d37 = (d26 * d27) - 3.141592653589793d;
                fArr[i18 + 0] = ((float) (Math.sin(d36) * Math.cos(d37))) * 10.0f;
                fArr[i18 + 1] = ((float) Math.cos(d36)) * 10.0f;
                fArr[i18 + 2] = ((float) (Math.sin(d36) * Math.sin(d37))) * 10.0f;
                i17 += 2;
                i18 += 3;
                i26++;
                i16 = i16;
                eVar = eVar;
                d16 = d27;
                d18 = d28;
                d19 = d19;
            }
            i16++;
            d16 = d16;
        }
        bi0.e eVar2 = eVar;
        int i28 = 0;
        for (int i29 = 0; i29 < 36; i29++) {
            for (int i36 = 0; i36 < 72; i36++) {
                int i37 = (i29 * 73) + i36;
                short s16 = (short) i37;
                sArr[i28 + 0] = s16;
                int i38 = ((i29 + 1) * 73) + i36;
                sArr[i28 + 1] = (short) i38;
                short s17 = (short) (i38 + 1);
                sArr[i28 + 2] = s17;
                sArr[i28 + 3] = s17;
                sArr[i28 + 4] = (short) (i37 + 1);
                sArr[i28 + 5] = s16;
                i28 += 6;
            }
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(32412);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr);
        floatBufferAsFloatBuffer.position(0);
        ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(21608);
        byteBufferAllocateDirect2.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer2 = byteBufferAllocateDirect2.asFloatBuffer();
        floatBufferAsFloatBuffer2.put(fArr2);
        floatBufferAsFloatBuffer2.position(0);
        ByteBuffer byteBufferAllocateDirect3 = ByteBuffer.allocateDirect(32412);
        byteBufferAllocateDirect3.order(ByteOrder.nativeOrder());
        ShortBuffer shortBufferAsShortBuffer = byteBufferAllocateDirect3.asShortBuffer();
        shortBufferAsShortBuffer.put(sArr);
        shortBufferAsShortBuffer.position(0);
        SparseArray sparseArray = eVar2.f16228b;
        sparseArray.put(0, shortBufferAsShortBuffer);
        sparseArray.put(1, shortBufferAsShortBuffer);
        int[] iArr = eVar2.f16227a;
        iArr[0] = i28;
        iArr[1] = i28;
        SparseArray sparseArray2 = eVar2.f16229c;
        sparseArray2.put(0, floatBufferAsFloatBuffer2);
        sparseArray2.put(1, floatBufferAsFloatBuffer2);
        SparseArray sparseArray3 = eVar2.f16230d;
        sparseArray3.put(0, floatBufferAsFloatBuffer);
        sparseArray3.put(1, floatBufferAsFloatBuffer);
        bi0.c cVar = this.I;
        cVar.f16200m = 0.0f;
        cVar.f16201n = 0.0f;
        Matrix.setIdentityM(cVar.f16193f, 0);
        Matrix.setIdentityM(cVar.f16190c, 0);
        Matrix.setLookAtM(cVar.f16191d, 0, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
        cVar.f16206s = 0.0f;
        cVar.f16207t = 0.0f;
        bi0.c cVar2 = this.I;
        if (cVar2.f16198k) {
            return;
        }
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        Sensor defaultSensor = sensorManager.getDefaultSensor(4);
        if (defaultSensor == null) {
            m2.e("CustomVrRender.RotationControl", "registerSensor but sensorGravity is null!", null);
            return;
        }
        bi0.b bVar = new bi0.b(cVar2);
        cVar2.f16199l = bVar;
        m2.j("CustomVrRender.RotationControl", "registerSensor success:" + sensorManager.registerListener(bVar, defaultSensor, 1), null);
        cVar2.f16198k = true;
    }

    public final boolean n(float[] fArr) {
        return fArr[0] == -1.0f && fArr[1] == -1.0f && fArr[2] == -1.0f && fArr[3] == -1.0f;
    }

    public void o() {
        EGL10 egl10;
        EGLDisplay eGLDisplay;
        if (!this.f436858x && (egl10 = this.f436859y) != null && (eGLDisplay = this.f436860z) != null) {
            EGLSurface eGLSurface = this.B;
            if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.A)) {
                if (b("makeCurrent")) {
                    throw new RuntimeException("makeCurrent error");
                }
                return;
            }
        }
        android.opengl.EGLDisplay eGLDisplay2 = this.D;
        if (eGLDisplay2 != null) {
            android.opengl.EGLSurface eGLSurface2 = this.F;
            if (!EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface2, eGLSurface2, this.E) && b("makeCurrent14")) {
                throw new RuntimeException("makeCurrent14 error");
            }
        }
    }

    public void p() {
        EGL10 egl10;
        EGLDisplay eGLDisplay;
        if (!this.f436858x && (egl10 = this.f436859y) != null && (eGLDisplay = this.f436860z) != null) {
            EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
            if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.A)) {
                if (b("makeCurrentnoSurface")) {
                    throw new RuntimeException("makeCurrentnoSurface error");
                }
                return;
            }
        }
        android.opengl.EGLDisplay eGLDisplay2 = this.D;
        if (eGLDisplay2 != null) {
            android.opengl.EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
            if (!EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface2, eGLSurface2, this.E) && b("makeCurrentnoSurface14")) {
                throw new RuntimeException("makeCurrentnoSurface14 error");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:214:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0114 A[LOOP:1: B:238:0x010f->B:240:0x0114, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x025e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(boolean r26, com.tencent.rtmp.TXLivePlayer.TXLiteAVTexture r27, int r28, int r29, int r30, int r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 825
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yh0.b.q(boolean, com.tencent.rtmp.TXLivePlayer$TXLiteAVTexture, int, int, int, int, int, int):void");
    }

    public void r(TXLivePlayer.TXLiteAVTexture tXLiteAVTexture, int i16, int i17, int i18) {
        bi0.c cVar = this.I;
        if (cVar == null || this.H == null) {
            return;
        }
        if ((i16 == this.f436851q && i17 == this.f436852r && i18 == this.f436856v) ? false : true) {
            this.f436851q = i16;
            this.f436852r = i17;
            if (i16 > i17) {
                cVar.f16204q = i16;
                cVar.f16205r = i17;
                float fMin = Math.min(Math.max(35.0f, 20.0f), 65.0f);
                float fTan = (float) Math.tan((fMin / 180.0f) * 3.1415927f);
                float f16 = (i16 / i17) * fTan;
                Matrix.frustumM(cVar.f16192e, 0, -f16, f16, -fTan, fTan, 1.0f, 500.0f);
                cVar.f16196i = (((float) Math.atan(f16)) / 3.1415927f) * 180.0f;
                cVar.f16197j = fMin;
            } else {
                cVar.f16204q = i16;
                cVar.f16205r = i17;
                float fMin2 = Math.min(Math.max(35.0f, 20.0f), 65.0f);
                float fTan2 = (float) Math.tan((fMin2 / 180.0f) * 3.1415927f);
                float f17 = (i17 / i16) * fTan2;
                Matrix.frustumM(cVar.f16192e, 0, -fTan2, fTan2, -f17, f17, 1.0f, 500.0f);
                cVar.f16196i = fMin2;
                cVar.f16197j = (((float) Math.atan(f17)) / 3.1415927f) * 180.0f;
            }
        }
        Size sizeJ = j();
        GLES20.glViewport(0, 0, sizeJ.getWidth(), sizeJ.getHeight());
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16640);
        FloatBuffer floatBuffer = (FloatBuffer) this.H.f16230d.get(0);
        FloatBuffer floatBuffer2 = (FloatBuffer) this.H.f16229c.get(0);
        if (floatBuffer2 == null || floatBuffer == null) {
            return;
        }
        floatBuffer.position(0);
        floatBuffer2.position(0);
        bi0.c cVar2 = this.I;
        float fMin3 = Math.min(cVar2.f16201n, 90.0f - cVar2.f16206s);
        cVar2.f16201n = fMin3;
        float fMax = Math.max(fMin3, (-90.0f) - cVar2.f16206s);
        cVar2.f16201n = fMax;
        float f18 = (-cVar2.f16206s) + (-fMax);
        float f19 = (-cVar2.f16207t) + (-cVar2.f16200m);
        Matrix.setLookAtM(cVar2.f16191d, 0, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
        Matrix.rotateM(cVar2.f16191d, 0, f18, 0.0f, 0.0f, 1.0f);
        Matrix.rotateM(cVar2.f16191d, 0, f19, 0.0f, 1.0f, 0.0f);
        float fTan3 = (float) Math.tan((Math.min(Math.max(cVar2.f16197j * cVar2.f16202o, 20.0f), 65.0f) / 180.0f) * 3.1415927f);
        float f26 = (cVar2.f16204q / cVar2.f16205r) * fTan3;
        Matrix.frustumM(cVar2.f16192e, 0, -f26, f26, -fTan3, fTan3, 1.0f, 500.0f);
        Matrix.multiplyMM(cVar2.f16189b, 0, cVar2.f16191d, 0, cVar2.f16190c, 0);
        Matrix.multiplyMM(cVar2.f16188a, 0, cVar2.f16192e, 0, cVar2.f16189b, 0);
        float[] fArr = cVar2.f16188a;
        if (fArr == null) {
            return;
        }
        GLES20.glUseProgram(this.f436841g);
        GLES20.glEnableVertexAttribArray(this.f436842h);
        GLES20.glEnableVertexAttribArray(this.f436845k);
        GLES20.glVertexAttribPointer(this.f436842h, 3, 5126, false, 0, (Buffer) floatBuffer);
        GLES20.glVertexAttribPointer(this.f436845k, 2, 5126, false, 0, (Buffer) floatBuffer2);
        GLES20.glUniformMatrix4fv(this.f436844j, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, tXLiteAVTexture.textureId);
        GLES20.glUniform1i(this.f436843i, 0);
        if (((ShortBuffer) this.H.f16228b.get(0)) != null) {
            ((ShortBuffer) this.H.f16228b.get(0)).position(0);
            bi0.e eVar = this.H;
            eVar.getClass();
            GLES20.glDrawElements(4, eVar.f16227a[0], 5123, (ShortBuffer) this.H.f16228b.get(0));
        } else {
            bi0.e eVar2 = this.H;
            eVar2.getClass();
            GLES20.glDrawArrays(4, 0, eVar2.f16227a[0]);
        }
        GLES20.glDisableVertexAttribArray(this.f436842h);
        GLES20.glDisableVertexAttribArray(this.f436845k);
        GLES20.glBindTexture(3553, 0);
    }

    public void s(RectF rectF) {
        if (rectF != null) {
            float f16 = rectF.left;
            float[] fArr = this.L;
            fArr[0] = f16;
            fArr[1] = rectF.right;
            fArr[2] = rectF.top;
            fArr[3] = rectF.bottom;
        }
    }

    public void t(RectF rectF) {
        boolean zIsEmpty = rectF.isEmpty();
        float[] fArr = this.Q;
        if (zIsEmpty) {
            fArr[0] = -1.0f;
            fArr[1] = -1.0f;
            fArr[2] = -1.0f;
            fArr[3] = -1.0f;
            return;
        }
        fArr[0] = rectF.left;
        fArr[1] = rectF.right;
        fArr[2] = rectF.top;
        fArr[3] = rectF.bottom;
    }

    public void u(RectF[] rectFArr) {
        int i16;
        if (rectFArr == null || rectFArr.length == 0) {
            this.N = 0;
            this.M = null;
        } else {
            this.N = rectFArr.length;
            this.M = new float[36];
            for (int i17 = 0; i17 < rectFArr.length; i17++) {
                int i18 = i17 * 4;
                float[] fArr = this.M;
                if (i18 < fArr.length && (i16 = i18 + 3) < fArr.length) {
                    RectF rectF = rectFArr[i17];
                    fArr[i18] = rectF.left;
                    fArr[i18 + 1] = rectF.right;
                    fArr[i18 + 2] = rectF.top;
                    fArr[i16] = rectF.bottom;
                }
            }
        }
        m2.j(this.f436835a, "setRevertAlphaRect mRevertAlphaRect = " + this.M + " mRevertAlphaRectLength = " + this.N, null);
    }

    public void v(boolean z16) {
        bi0.c cVar = this.I;
        if (cVar != null) {
            cVar.f16194g = z16;
            return;
        }
        bi0.d dVar = this.f436834J;
        if (dVar != null) {
            dVar.f16208a = z16;
        }
    }

    public boolean w(Object obj) {
        EGLContext eGLContext;
        android.opengl.EGLContext eGLContext2;
        if ((obj instanceof android.opengl.EGLContext) && (eGLContext2 = this.G) != null) {
            return !eGLContext2.equals(obj);
        }
        if (!(obj instanceof EGLContext) || (eGLContext = this.C) == null) {
            return true;
        }
        return !eGLContext.equals(obj);
    }

    public boolean x() {
        android.opengl.EGLDisplay eGLDisplay;
        EGLDisplay eGLDisplay2;
        EGLSurface eGLSurface;
        if (this.f436858x) {
            android.opengl.EGLSurface eGLSurface2 = this.F;
            if (eGLSurface2 == null || (eGLDisplay = this.D) == null) {
                return false;
            }
            return EGL14.eglSwapBuffers(eGLDisplay, eGLSurface2);
        }
        EGL10 egl10 = this.f436859y;
        if (egl10 == null || (eGLDisplay2 = this.f436860z) == null || (eGLSurface = this.B) == null) {
            return false;
        }
        return egl10.eglSwapBuffers(eGLDisplay2, eGLSurface);
    }

    public void y() {
        String str = "uninitGlComponent mIsEGL14 = " + this.f436858x + " mEGL = " + this.f436859y;
        String str2 = this.f436835a;
        m2.j(str2, str, null);
        this.f436839e.clear();
        this.f436840f.clear();
        sm0.a aVar = this.P;
        if (aVar != null) {
            ((a2) aVar).b();
            this.P = null;
        }
        rm0.e eVar = this.K;
        if (eVar != null) {
            eVar.n();
            this.P = null;
        }
        if (this.f436858x || this.f436859y == null) {
            try {
                p();
                int i16 = this.f436841g;
                if (i16 != 0) {
                    GLES20.glDeleteProgram(i16);
                    this.f436841g = 0;
                }
                h();
            } catch (Exception unused) {
                m2.e(str2, "uninitGlComponent14 error", null);
            }
        } else {
            try {
                p();
                int i17 = this.f436841g;
                if (i17 != 0) {
                    GLES20.glDeleteProgram(i17);
                    this.f436841g = 0;
                }
                g();
                this.f436859y = null;
            } catch (Exception unused2) {
                m2.e(str2, "uninitGlComponent error", null);
            }
        }
        this.C = null;
        this.G = null;
        this.f436857w = false;
        m2.j(str2, "uninitGLComponet isEGL14:" + this.f436858x, null);
    }

    public void z(Context context) {
        bi0.c cVar = this.I;
        if (cVar == null || !cVar.f16198k) {
            return;
        }
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        SensorEventListener sensorEventListener = cVar.f16199l;
        if (sensorEventListener != null) {
            sensorManager.unregisterListener(sensorEventListener);
        }
        cVar.f16198k = false;
    }
}
