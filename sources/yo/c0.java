package yo;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Pair;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.tavkit.component.TAVPlayer;
import java.nio.ByteBuffer;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f437950d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f437951e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(String str, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f437950d = str;
        this.f437951e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f437950d, this.f437951e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Bitmap bitmapF;
        int i16;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.j("MicroMsg.ImageQuerySDKCore", Thread.currentThread().getName() + ", buffer start", null);
        String imgPath = this.f437950d;
        if ((imgPath.length() == 0) || !w6.k(imgPath)) {
            m2.e("MicroMsg.ImageQuerySDKCore", "getBufferFormPath >> " + imgPath + " is error", null);
            return new Pair(null, null);
        }
        if (this.f437951e) {
            kotlin.jvm.internal.o.g(imgPath, "imgPath");
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            Bitmap bitmapF2 = com.tencent.mm.sdk.platformtools.x.F(imgPath, options);
            m2.j("MicroMsg.ImageQueryUtil", "getSampleBitmapToIdentify >> outWidth: " + options.outWidth + ", outHeight:" + options.outHeight + ", targetWidth: 960, targetHeight: 960", null);
            int i17 = options.outWidth;
            int i18 = TAVPlayer.VIDEO_PLAYER_HEIGHT;
            if (i17 > 960 || (i16 = options.outHeight) > 960) {
                i16 = 960;
            } else {
                i18 = i17;
            }
            options.inSampleSize = com.tencent.mm.sdk.platformtools.x.e(i17, options.outHeight, i18, i16);
            m2.j("MicroMsg.ImageQueryUtil", "getSampleBitmapToIdentify >> " + options.inSampleSize, null);
            if (((options.outWidth * options.outHeight) * 4) / options.inSampleSize > 20971520) {
                m2.s("MicroMsg.ImageQueryUtil", "getSampleBitmapToIdentify >> sample size is to large", null);
                if (bitmapF2 != null) {
                    bitmapF2.recycle();
                }
                bitmapF = null;
            } else {
                options.inJustDecodeBounds = false;
                bitmapF = com.tencent.mm.sdk.platformtools.x.F(imgPath, options);
            }
        } else {
            kotlin.jvm.internal.o.g(imgPath, "imgPath");
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inJustDecodeBounds = true;
            Bitmap bitmapF3 = com.tencent.mm.sdk.platformtools.x.F(imgPath, options2);
            m2.j("MicroMsg.ImageQueryUtil", "getLocateBitmap >> outWidth: " + options2.outWidth + ", outHeight: " + options2.outHeight, null);
            if (options2.outWidth * options2.outHeight * 4 > 20971520) {
                m2.s("MicroMsg.ImageQueryUtil", "getLocateBitmap >> size is to large", null);
                if (bitmapF3 != null) {
                    bitmapF3.recycle();
                }
                bitmapF = null;
            } else {
                options2.inJustDecodeBounds = false;
                bitmapF = com.tencent.mm.sdk.platformtools.x.F(imgPath, options2);
            }
        }
        if (bitmapF == null) {
            m2.e("MicroMsg.ImageQuerySDKCore", "getBufferFormPath >> " + imgPath + " is decode error", null);
            return new Pair(null, null);
        }
        m2.j("MicroMsg.ImageQuerySDKCore", "getBufferFormPath >> " + bitmapF.getWidth() + ", " + bitmapF.getHeight(), null);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmapF.getByteCount());
        bitmapF.copyPixelsToBuffer(byteBufferAllocate);
        byte[] bArrArray = byteBufferAllocate.array();
        int length = bArrArray.length / 4;
        int i19 = length * 3;
        byte[] bArr = new byte[i19];
        Iterator it = ji5.p.l(0, length).iterator();
        while (it.hasNext()) {
            int iB = ((ph5.x0) it).b();
            int i26 = iB * 3;
            int i27 = iB * 4;
            bArr[i26] = bArrArray[i27];
            bArr[i26 + 1] = bArrArray[i27 + 1];
            bArr[i26 + 2] = bArrArray[i27 + 2];
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i19);
        byteBufferAllocateDirect.put(bArr);
        m2.j("MicroMsg.ImageQuerySDKCore", Thread.currentThread().getName() + ", buffer stop", null);
        return new Pair(byteBufferAllocateDirect, bitmapF);
    }
}
