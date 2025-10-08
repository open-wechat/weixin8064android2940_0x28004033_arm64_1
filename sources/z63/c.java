package z63;

import android.graphics.Point;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.SystemClock;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.google.android.gms.gcm.Task;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes13.dex */
public class c implements GLSurfaceView.Renderer {

    /* renamed from: x */
    public static final float[] f442063x = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};

    /* renamed from: y */
    public static float[] f442064y = {-1.0f, -0.5f, 1.0f, -0.5f, -1.0f, 0.5f, 1.0f, 0.5f};

    /* renamed from: z */
    public static final float[] f442065z = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};

    /* renamed from: h */
    public ByteBuffer f442073h;

    /* renamed from: i */
    public ByteBuffer f442074i;

    /* renamed from: j */
    public int f442075j;

    /* renamed from: k */
    public int f442076k;

    /* renamed from: l */
    public int f442077l;

    /* renamed from: m */
    public int f442078m;

    /* renamed from: n */
    public int f442079n;

    /* renamed from: o */
    public int f442080o;

    /* renamed from: p */
    public int f442081p;

    /* renamed from: q */
    public int f442082q;

    /* renamed from: r */
    public FloatBuffer f442083r;

    /* renamed from: s */
    public FloatBuffer f442084s;

    /* renamed from: a */
    public int f442066a = 0;

    /* renamed from: b */
    public int f442067b = 0;

    /* renamed from: c */
    public boolean f442068c = false;

    /* renamed from: d */
    public byte[] f442069d = null;

    /* renamed from: e */
    public int f442070e = 0;

    /* renamed from: f */
    public int f442071f = 0;

    /* renamed from: g */
    public int f442072g = 0;

    /* renamed from: t */
    public final float[] f442085t = new float[16];

    /* renamed from: u */
    public boolean f442086u = false;

    /* renamed from: v */
    public float[] f442087v = f442063x;

    /* renamed from: w */
    public boolean f442088w = false;

    public c() {
        Point pointJ = s63.d.j();
        float f16 = (pointJ.x / pointJ.y) / 2.0f;
        float f17 = -f16;
        f442064y = new float[]{-1.0f, f17, 1.0f, f17, -1.0f, f16, 1.0f, f16};
    }

    public void a(byte[] bArr, int i16, int i17, int i18, boolean z16) {
        try {
            boolean z17 = (this.f442071f == i17 && this.f442070e == i16 && this.f442072g == i18 && this.f442088w == z16) ? false : true;
            this.f442069d = bArr;
            this.f442070e = i16;
            this.f442071f = i17;
            this.f442072g = i18;
            this.f442088w = z16;
            if (z17) {
                int i19 = i17 * i16;
                this.f442073h = ByteBuffer.allocateDirect(i19);
                this.f442074i = ByteBuffer.allocateDirect(i19 / 2);
                this.f442073h.order(ByteOrder.nativeOrder());
                this.f442074i.order(ByteOrder.nativeOrder());
                if (z16) {
                    this.f442087v = f442064y;
                } else {
                    this.f442087v = f442063x;
                }
                float[] fArr = this.f442087v;
                if (fArr != null) {
                    this.f442083r.put(fArr);
                    this.f442083r.position(0);
                }
            }
            ByteBuffer byteBuffer = this.f442073h;
            if (byteBuffer == null || this.f442074i == null) {
                return;
            }
            int i26 = i16 * i17;
            byteBuffer.put(bArr, 0, i26);
            this.f442073h.position(0);
            this.f442074i.put(bArr, i26, i26 / 2);
            this.f442074i.position(0);
        } catch (Exception e16) {
            m2.e("MicroMsg.MMSightCameraGLRenderer", "setDrawFrame error: %s", e16.getMessage());
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        boolean z16 = x8.f182599a;
        SystemClock.elapsedRealtime();
        this.f442068c = true;
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16640);
        if (this.f442086u) {
            m2.j("MicroMsg.MMSightCameraGLRenderer", "clearFrameRequest", null);
            this.f442086u = false;
            this.f442068c = false;
            this.f442069d = null;
            this.f442070e = -1;
            this.f442071f = -1;
            return;
        }
        int i16 = this.f442077l;
        if (i16 != 0 && this.f442075j != -1 && this.f442076k != -1 && this.f442070e > 0 && this.f442071f > 0 && this.f442069d != null) {
            GLES20.glUseProgram(i16);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, this.f442075j);
            GLES20.glTexImage2D(3553, 0, 6409, this.f442070e, this.f442071f, 0, 6409, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, this.f442073h);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
            GLES20.glUniform1i(this.f442080o, 0);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, this.f442076k);
            GLES20.glTexImage2D(3553, 0, 6410, this.f442070e / 2, this.f442071f / 2, 0, 6410, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, this.f442074i);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
            GLES20.glUniform1i(this.f442081p, 1);
            float[] fArr = this.f442085t;
            Matrix.setIdentityM(fArr, 0);
            Matrix.setRotateM(this.f442085t, 0, this.f442072g, 0.0f, 0.0f, -1.0f);
            GLES20.glUniformMatrix4fv(this.f442082q, 1, false, fArr, 0);
            this.f442083r.position(0);
            GLES20.glVertexAttribPointer(this.f442079n, 2, 5126, false, 0, (Buffer) this.f442083r);
            GLES20.glEnableVertexAttribArray(this.f442079n);
            this.f442084s.position(0);
            GLES20.glVertexAttribPointer(this.f442078m, 2, 5126, false, 0, (Buffer) this.f442084s);
            GLES20.glEnableVertexAttribArray(this.f442078m);
            GLES20.glDrawArrays(5, 0, 4);
            GLES20.glDisableVertexAttribArray(this.f442079n);
            GLES20.glDisableVertexAttribArray(this.f442078m);
            GLES20.glBindTexture(3553, 0);
        }
        this.f442068c = false;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i16, int i17) {
        m2.j("MicroMsg.MMSightCameraGLRenderer", "onSurfaceChanged, surfaceWidth: %s, height: %s this %s", Integer.valueOf(i16), Integer.valueOf(i17), this);
        if (i16 == this.f442066a && i17 == this.f442067b) {
            return;
        }
        m2.j("MicroMsg.MMSightCameraGLRenderer", "onSurfaceChanged change viewpoint", null);
        GLES20.glViewport(0, 0, i16, i17);
        this.f442066a = i16;
        this.f442067b = i17;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        m2.j("MicroMsg.MMSightCameraGLRenderer", "onSurfaceCreated this %s", this);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glDisable(2929);
        int iC = com.tencent.mm.plugin.api.recordView.e.c("attribute vec4 a_position;                         \nattribute vec2 a_texCoord;                         \nvarying vec2 v_texCoord;                           \nuniform mat4 uMatrix;                              \nvoid main() {                                      \n   gl_Position = uMatrix * a_position;             \n   v_texCoord = a_texCoord;                        \n}                                                  \n", "#ifdef GL_ES                                       \nprecision highp float;                             \n#endif                                             \nvarying vec2 v_texCoord;                           \nuniform sampler2D y_texture;                       \nuniform sampler2D uv_texture;                      \nvoid main (void) {                                 \n   float r, g, b, y, u, v;                         \n   y = texture2D(y_texture, v_texCoord).r;         \n   u = texture2D(uv_texture, v_texCoord).a;        \n   v = texture2D(uv_texture, v_texCoord).r;        \n   u = u - 0.5;                                    \n   v = v - 0.5;                                    \n   r = y + 1.370705 * v;                           \n   g = y - 0.337633 * u - 0.698001 * v;            \n   b = y + 1.732446 * u;                           \n   gl_FragColor = vec4(r, g, b, 1.0);              \n}                                                  \n");
        this.f442077l = iC;
        if (iC == 0) {
            m2.e("MicroMsg.MMSightCameraGLRenderer", "onSurfaceCreated, load program failed!", null);
        }
        this.f442079n = GLES20.glGetAttribLocation(this.f442077l, "a_position");
        this.f442078m = GLES20.glGetAttribLocation(this.f442077l, "a_texCoord");
        this.f442080o = GLES20.glGetUniformLocation(this.f442077l, "y_texture");
        this.f442081p = GLES20.glGetUniformLocation(this.f442077l, "uv_texture");
        this.f442082q = GLES20.glGetUniformLocation(this.f442077l, "uMatrix");
        this.f442075j = com.tencent.mm.plugin.api.recordView.e.a();
        this.f442076k = com.tencent.mm.plugin.api.recordView.e.a();
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(this.f442087v.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f442083r = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(this.f442087v);
        this.f442083r.position(0);
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f442084s = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.put(f442065z);
        this.f442084s.position(0);
        m2.j("MicroMsg.MMSightCameraGLRenderer", "onSurfaceCreated, yTextureId: %s, uvTextureId: %s this %s", Integer.valueOf(this.f442075j), Integer.valueOf(this.f442076k), this);
    }
}
