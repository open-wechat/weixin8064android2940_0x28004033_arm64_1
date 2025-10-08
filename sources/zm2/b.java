package zm2;

import android.opengl.GLES20;
import android.opengl.GLException;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class b {
    public b(i iVar) {
    }

    public final void a(String msg) {
        o.g(msg, "msg");
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            if (iGlGetError == 1285) {
                throw new a(iGlGetError, msg);
            }
            throw new GLException(iGlGetError, msg + ": GLES20 error: " + iGlGetError);
        }
    }
}
