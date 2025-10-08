package zm2;

import android.opengl.GLES20;
import android.opengl.GLException;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class g {

    /* renamed from: b */
    public static final FloatBuffer f446316b;

    /* renamed from: c */
    public static final FloatBuffer f446317c;

    /* renamed from: a */
    public int f446318a;

    static {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(32);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        floatBufferAsFloatBuffer.put(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        floatBufferAsFloatBuffer.position(0);
        f446316b = floatBufferAsFloatBuffer;
        ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(32);
        byteBufferAllocateDirect2.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer2 = byteBufferAllocateDirect2.asFloatBuffer();
        floatBufferAsFloatBuffer2.put(new float[]{0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        floatBufferAsFloatBuffer2.position(0);
        f446317c = floatBufferAsFloatBuffer2;
    }

    public g() {
        int iA = a(35633, "attribute vec4 vPosition;\nattribute vec2 vTexCoord;\nvarying vec2 texCoord;\nvoid main() {\n    gl_Position = vPosition;\n    texCoord = vTexCoord;\n}");
        int iA2 = a(35632, "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 texCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, texCoord);\n}");
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.f446318a = iGlCreateProgram;
        if (iGlCreateProgram == 0) {
            throw new RuntimeException("glCreateProgram() failed. GLES20 error: " + GLES20.glGetError());
        }
        GLES20.glAttachShader(iGlCreateProgram, iA);
        GLES20.glAttachShader(this.f446318a, iA2);
        GLES20.glLinkProgram(this.f446318a);
        int[] iArr = {0};
        GLES20.glGetProgramiv(this.f446318a, 35714, iArr, 0);
        if (iArr[0] != 1) {
            m2.e("FinderGLShader", "Could not link program: " + GLES20.glGetProgramInfoLog(this.f446318a), null);
            throw new RuntimeException(GLES20.glGetProgramInfoLog(this.f446318a));
        }
        GLES20.glDeleteShader(iA);
        GLES20.glDeleteShader(iA2);
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            if (iGlGetError == 1285) {
                throw new a(iGlGetError, "Creating GlShader");
            }
            throw new GLException(iGlGetError, "Creating GlShader: GLES20 error: " + iGlGetError);
        }
    }

    public final int a(int i16, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i16);
        if (iGlCreateShader == 0) {
            throw new RuntimeException("glCreateShader() failed. GLES20 error: " + GLES20.glGetError());
        }
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 1) {
            m2.e("FinderGLShader", "Compile error " + GLES20.glGetShaderInfoLog(iGlCreateShader) + " in shader:" + str, null);
            throw new RuntimeException(GLES20.glGetShaderInfoLog(iGlCreateShader));
        }
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return iGlCreateShader;
        }
        if (iGlGetError == 1285) {
            throw new a(iGlGetError, "compileShader");
        }
        throw new GLException(iGlGetError, "compileShader: GLES20 error: " + iGlGetError);
    }

    public final int b(String label) {
        o.g(label, "label");
        int i16 = this.f446318a;
        if (i16 == -1) {
            throw new RuntimeException("The program has been released");
        }
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(i16, label);
        if (iGlGetAttribLocation >= 0) {
            return iGlGetAttribLocation;
        }
        throw new RuntimeException("Could not locate '" + label + "' in program");
    }

    public final void c() {
        int i16 = this.f446318a;
        if (i16 == -1) {
            throw new RuntimeException("The program has been released");
        }
        GLES20.glUseProgram(i16);
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            if (iGlGetError == 1285) {
                throw new a(iGlGetError, "glUseProgram");
            }
            throw new GLException(iGlGetError, "glUseProgram: GLES20 error: " + iGlGetError);
        }
    }
}
