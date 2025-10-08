package zh3;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import com.google.android.gms.gcm.Task;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public int f444817a;

    public int a(int i16, String str) {
        m2.j("MicroMsg.Story.AbsShader", "loadShader", null);
        int[] iArr = new int[1];
        int iGlCreateShader = GLES20.glCreateShader(i16);
        if (iGlCreateShader == 0) {
            return 0;
        }
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        m2.e("MicroMsg.Story.AbsShader", GLES20.glGetShaderInfoLog(iGlCreateShader), null);
        GLES20.glDeleteShader(iGlCreateShader);
        return 0;
    }

    public int b(Bitmap bitmap, int i16, boolean z16) {
        m2.j("MicroMsg.Story.AbsShader", "loadTexture", null);
        if (bitmap != null) {
            if (i16 > 0) {
                GLES20.glDeleteTextures(1, new int[]{i16}, 0);
            }
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            GLES20.glBindTexture(3553, iArr[0]);
            i16 = iArr[0];
            GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameteri(3553, 10242, 10497);
            GLES20.glTexParameteri(3553, 10243, 10497);
            GLUtils.texImage2D(3553, 0, bitmap, 0);
            if (z16) {
                bitmap.recycle();
            }
        } else {
            m2.j("MicroMsg.Story.AbsShader", "loadTexture bitmap null", null);
        }
        return i16;
    }
}
