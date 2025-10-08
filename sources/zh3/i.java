package zh3;

import android.graphics.Bitmap;
import android.opengl.EGLExt;
import android.opengl.GLES20;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Arrays;

/* loaded from: classes13.dex */
public final class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k f444899d;

    public i(k kVar) {
        this.f444899d = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        di5.p pVar;
        float f16;
        float f17;
        k kVar = this.f444899d;
        kVar.E += kVar.F;
        f0 f0Var = kVar.C;
        f0Var.b();
        di5.l lVar = kVar.H;
        Bitmap bitmap = lVar != null ? (Bitmap) lVar.invoke(Long.valueOf(kVar.E * 1000)) : null;
        if (bitmap != null) {
            f0Var.getClass();
            b0 b0Var = f0Var.f444895f;
            GLES20.glUseProgram(b0Var.f444817a);
            int i16 = f0Var.f444890a;
            int i17 = f0Var.f444891b;
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            System.currentTimeMillis();
            float f18 = i16;
            float f19 = width;
            float f26 = f18 / f19;
            float f27 = i17;
            float f28 = height;
            float f29 = f27 / f28;
            float[] fArr = b0Var.f444855c;
            float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
            float[] fArr2 = b0Var.f444854b;
            float[] fArrCopyOf2 = Arrays.copyOf(fArr2, fArr2.length);
            if (f26 < f29) {
                f17 = f28 * f26;
                f16 = f18;
            } else {
                f16 = f26 > f29 ? f19 * f29 : f18;
                f17 = f27;
            }
            float f36 = f16 / f18;
            float f37 = 0.0f - f36;
            float f38 = f17 / f27;
            float f39 = 0.0f - f38;
            fArrCopyOf[0] = 0.0f;
            fArrCopyOf[1] = 1.0f;
            fArrCopyOf[2] = 1.0f;
            fArrCopyOf[3] = 1.0f;
            fArrCopyOf[4] = 0.0f;
            fArrCopyOf[5] = 0.0f;
            fArrCopyOf[6] = 1.0f;
            fArrCopyOf[7] = 0.0f;
            fArrCopyOf2[0] = f37;
            fArrCopyOf2[1] = f39;
            fArrCopyOf2[3] = f36;
            fArrCopyOf2[4] = f39;
            fArrCopyOf2[6] = f37;
            fArrCopyOf2[7] = f38;
            fArrCopyOf2[9] = f36;
            fArrCopyOf2[10] = f38;
            FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(fArrCopyOf2.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            b0Var.f444856d = floatBufferAsFloatBuffer;
            floatBufferAsFloatBuffer.put(fArrCopyOf2).position(0);
            GLES20.glVertexAttribPointer(0, 3, 5126, false, 0, (Buffer) b0Var.f444856d);
            GLES20.glEnableVertexAttribArray(0);
            FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(fArrCopyOf.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            b0Var.f444857e = floatBufferAsFloatBuffer2;
            floatBufferAsFloatBuffer2.put(fArrCopyOf).position(0);
            GLES20.glVertexAttribPointer(1, 2, 5126, false, 0, (Buffer) b0Var.f444857e);
            GLES20.glEnableVertexAttribArray(1);
            System.currentTimeMillis();
            GLES20.glActiveTexture(33984);
            int iB = b0Var.b(bitmap, f0Var.f444896g, false);
            f0Var.f444896g = iB;
            GLES20.glBindTexture(3553, iB);
            GLES20.glUniform1f(b0Var.f444858f, 0);
            GLES20.glUniformMatrix4fv(b0Var.f444859g, 1, false, b0Var.f444860h, 0);
            GLES20.glDrawArrays(5, 0, 4);
        }
        long j16 = kVar.E * 1000000;
        f fVar = kVar.D;
        um0.h hVar = fVar.f444887d;
        if (hVar != null) {
            EGLExt.eglPresentationTimeANDROID(hVar.f374256a, hVar.f374257b, j16);
        }
        fVar.getClass();
        um0.g gVar = um0.i.f374260a;
        um0.h hVar2 = fVar.f444887d;
        gVar.v(hVar2.f374256a, hVar2.f374257b);
        di5.r rVar = kVar.f270881h;
        if (rVar != null) {
        }
        if (!kVar.A && (pVar = kVar.I) != null) {
            pVar.invoke(Boolean.TRUE, kVar.f444901J);
        }
        if (kVar.E >= 15000) {
            kVar.G = true;
            di5.a aVar = kVar.f270882i;
            if (aVar != null) {
                aVar.invoke();
            }
        }
    }
}
