package zu1;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import com.tencent.mm.sdk.platformtools.m2;
import hj3.v1;
import javax.microedition.khronos.opengles.GL10;
import oh5.f0;

/* loaded from: classes10.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f447535d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(z zVar) {
        super(0);
        this.f447535d = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        gk3.a aVarA;
        z zVar = this.f447535d;
        int i16 = zVar.f447550j + 1;
        zVar.f447550j = i16;
        hv1.j jVar = zVar.f447549i;
        if (jVar == null) {
            kotlin.jvm.internal.o.o("mixPixelBuffer");
            throw null;
        }
        v1 v1Var = zVar.f447551k;
        if (v1Var == null) {
            kotlin.jvm.internal.o.o("syncMgr");
            throw null;
        }
        String str = "after syncMixNextFrame, framePass " + i16 + ", videoPassFrame:" + v1Var.f262247f + ", targetPassFrame:" + v1Var.f262251j + ", emojiPassDuration: " + v1Var.f262249h;
        String str2 = v1Var.f262243b;
        m2.j(str2, str, null);
        int i17 = i16 - 1;
        if (i17 > 0 && v1Var.f262247f < i17) {
            v1Var.f262247f = i17;
        }
        v1Var.f262255n = v1Var.f262254m * v1Var.f262251j;
        while (v1Var.f262255n >= v1Var.f262249h && (aVarA = v1Var.f262242a.a()) != null) {
            long j16 = aVarA.f247902b;
            if (j16 <= 0) {
                break;
            }
            v1Var.f262249h += j16;
            v1Var.f262248g = aVarA.f247901a;
        }
        Bitmap bitmap = v1Var.f262248g;
        float f16 = v1Var.f262253l * v1Var.f262247f;
        float f17 = v1Var.f262254m;
        int i18 = v1Var.f262251j;
        boolean z16 = f16 < f17 * ((float) i18);
        if (z16) {
            m2.j(str2, "syncMixNextFrame, skip frame", null);
        } else {
            v1Var.f262251j = i18 + 1;
            m2.j(str2, "syncMixNextFrame pass frame: " + v1Var.f262251j, null);
        }
        v1Var.f262247f++;
        t tVar = new t(zVar);
        m2.j("MicroMsg.EmojiCaptureEGLPixelBuffer", "mixVideoAndEmojiFrame, skip: " + Boolean.valueOf(z16), null);
        Boolean boolValueOf = Boolean.valueOf(z16);
        Boolean bool = Boolean.FALSE;
        if (kotlin.jvm.internal.o.b(boolValueOf, bool)) {
            hv1.k kVar = jVar.f265279i;
            if (kVar == null) {
                kotlin.jvm.internal.o.o("renderer");
                throw null;
            }
            kVar.f265289e = bitmap;
            GL10 gl10 = jVar.f265278h;
            if (gl10 == null) {
                kotlin.jvm.internal.o.o("gl");
                throw null;
            }
            kVar.onDrawFrame(gl10);
            tVar.invoke(bool);
        } else {
            hv1.k kVar2 = jVar.f265279i;
            if (kVar2 == null) {
                kotlin.jvm.internal.o.o("renderer");
                throw null;
            }
            SurfaceTexture surfaceTexture = kVar2.f265291g;
            if (surfaceTexture == null) {
                kotlin.jvm.internal.o.o("videoDecodeSurfaceTexture");
                throw null;
            }
            surfaceTexture.updateTexImage();
            tVar.invoke(Boolean.TRUE);
        }
        return f0.f319900a;
    }
}
