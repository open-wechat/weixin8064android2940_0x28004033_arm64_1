package zh3;

import android.media.Image;
import android.media.ImageReader;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public final class g implements ImageReader.OnImageAvailableListener {

    /* renamed from: d */
    public final /* synthetic */ k f444897d;

    public g(k kVar) {
        this.f444897d = kVar;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public void onImageAvailable(ImageReader imageReader) {
        int i16;
        kotlin.jvm.internal.o.d(imageReader);
        Image imageAcquireNextImage = imageReader.acquireNextImage();
        Image.Plane[] planes = imageAcquireNextImage.getPlanes();
        int width = imageAcquireNextImage.getWidth();
        int height = imageAcquireNextImage.getHeight();
        int rowStride = planes[0].getRowStride() - (planes[0].getPixelStride() * width);
        ByteBuffer buffer = planes[0].getBuffer();
        kotlin.jvm.internal.o.f(buffer, "getBuffer(...)");
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        k kVar = this.f444897d;
        int i17 = kVar.f444903y;
        if (i17 > 0 && (i16 = kVar.f444904z) > 0 && kVar.f444901J == null) {
            kVar.f444901J = ByteBuffer.allocateDirect(i17 * i16 * 4);
        }
        ByteBuffer byteBuffer = kVar.f444901J;
        kotlin.jvm.internal.o.d(byteBuffer);
        byteBuffer.clear();
        ByteBuffer byteBuffer2 = kVar.f444901J;
        kotlin.jvm.internal.o.d(byteBuffer2);
        byteBuffer2.order(buffer.order());
        int i18 = 0;
        for (int i19 = 0; i19 < height; i19++) {
            int i26 = (i19 * rowStride) + i18;
            int i27 = width * 4;
            buffer.limit(i26 + i27);
            buffer.position(i26);
            ByteBuffer byteBuffer3 = kVar.f444901J;
            kotlin.jvm.internal.o.d(byteBuffer3);
            byteBuffer3.put(buffer);
            i18 += i27;
        }
        m2.j("MicroMsg.MediaCodecFakeDecoder", "copyToByteArray cost: " + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
        imageAcquireNextImage.close();
        di5.p pVar = kVar.I;
        if (pVar != null) {
            pVar.invoke(Boolean.TRUE, kVar.f444901J);
        }
    }
}
