package yd0;

import android.graphics.Bitmap;
import android.media.ImageReader;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Handler;
import android.os.HandlerThread;
import bv4.m;
import bv4.n0;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import lc0.a0;
import lc0.y;
import wd5.i;
import wm4.k4;

/* loaded from: classes13.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f434839d;

    public f(h hVar) {
        this.f434839d = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.f434839d;
        hVar.getClass();
        m2.j("MicroMsg.FilterRender", "initGL", null);
        int i16 = i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("FilterRenderCallbackHandlerThread", 5);
        hVar.f434844d = handlerThreadA;
        handlerThreadA.start();
        HandlerThread handlerThread = hVar.f434844d;
        if (handlerThread == null) {
            o.o("callbackThread");
            throw null;
        }
        hVar.f434843c = new Handler(handlerThread.getLooper());
        ImageReader imageReaderNewInstance = ImageReader.newInstance(hVar.f434851k, hVar.f434852l, 1, 3);
        o.f(imageReaderNewInstance, "newInstance(...)");
        hVar.f434845e = imageReaderNewInstance;
        e eVar = new e();
        Handler handler = hVar.f434843c;
        if (handler == null) {
            o.o("callbackHandler");
            throw null;
        }
        imageReaderNewInstance.setOnImageAvailableListener(eVar, handler);
        um0.g gVar = um0.i.f374260a;
        ImageReader imageReader = hVar.f434845e;
        if (imageReader == null) {
            o.o("imageReader");
            throw null;
        }
        hVar.f434846f = um0.g.l(gVar, imageReader.getSurface(), null, 0, 0, null, 16, null);
        y yVar = hVar.f434850j;
        if (yVar != null) {
            ((k4) yVar).o();
        }
        m mVarC = n0.c(a0.class);
        o.f(mVarC, "getService(...)");
        y yVarO4 = a0.O4((a0) mVarC, 1, null, null, false, 14, null);
        hVar.f434850j = yVarO4;
        ((k4) yVarO4).K(hVar.f434851k, hVar.f434852l);
        y yVar2 = hVar.f434850j;
        if (yVar2 != null) {
            ((k4) yVar2).I(false);
        }
        hVar.f434848h = gVar.p();
        hVar.f434849i = gVar.p();
        Bitmap bitmapA = hVar.a();
        GLES20.glBindTexture(3553, hVar.f434848h);
        GLUtils.texImage2D(3553, 0, bitmapA, 0);
        GLES20.glBindTexture(3553, 0);
        int i17 = hVar.f434849i;
        int i18 = hVar.f434851k;
        int i19 = hVar.f434852l;
        GLES20.glBindTexture(3553, i17);
        GLES20.glTexImage2D(3553, 0, NativeBitmapStruct.GLFormat.GL_RGBA, i18, i19, 0, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
        GLES20.glBindTexture(3553, 0);
    }
}
