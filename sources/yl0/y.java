package yl0;

import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ImageProxy;
import com.tencent.mm.autogen.mmdata.rpt.CameraReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class y extends ImageCapture.OnImageCapturedCallback {

    /* renamed from: a */
    public final /* synthetic */ z f437620a;

    /* renamed from: b */
    public final /* synthetic */ long f437621b;

    /* renamed from: c */
    public final /* synthetic */ int f437622c;

    /* renamed from: d */
    public final /* synthetic */ int f437623d;

    /* renamed from: e */
    public final /* synthetic */ int f437624e;

    /* renamed from: f */
    public final /* synthetic */ Continuation f437625f;

    public y(z zVar, long j16, int i16, int i17, int i18, Continuation continuation) {
        this.f437620a = zVar;
        this.f437621b = j16;
        this.f437622c = i16;
        this.f437623d = i17;
        this.f437624e = i18;
        this.f437625f = continuation;
    }

    @Override // androidx.camera.core.ImageCapture.OnImageCapturedCallback
    public void onCaptureSuccess(ImageProxy image) {
        kotlin.jvm.internal.o.g(image, "image");
        dm0.a aVar = dm0.a.f214982a;
        z zVar = this.f437620a;
        int i16 = zVar.f384190d;
        int width = image.getWidth();
        int height = image.getHeight();
        CameraReportStruct cameraReportStructA = aVar.a(i16);
        if (cameraReportStructA != null) {
            cameraReportStructA.f52859y = width;
            cameraReportStructA.f52860z = height;
        }
        Rect cropRect = image.getCropRect();
        kotlin.jvm.internal.o.f(cropRect, "getCropRect(...)");
        Bitmap bitmapA = !(zVar.f384201r != 0) ? com.tencent.mm.sdk.platformtools.x.A(a0.a(image), cropRect.left, cropRect.top, cropRect.width(), cropRect.height(), false) : a0.a(image);
        int rotationDegrees = image.getImageInfo().getRotationDegrees();
        StringBuilder sb6 = new StringBuilder("takePictureAsync from imageCapture cost:");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = this.f437621b;
        sb6.append(jCurrentTimeMillis - j16);
        sb6.append(" size:[");
        sb6.append(bitmapA.getWidth());
        sb6.append(' ');
        sb6.append(bitmapA.getHeight());
        sb6.append("] screen rotation:");
        int i17 = this.f437622c;
        sb6.append(i17);
        sb6.append(" imageDegree:");
        sb6.append(rotationDegrees);
        m2.j("MicroMsg.Camera.CameraXImpl", sb6.toString(), null);
        int i18 = this.f437623d;
        int i19 = this.f437624e;
        int i26 = rotationDegrees + i17;
        boolean z16 = zVar.f384197n.f4300c;
        zVar.getClass();
        Bitmap bitmapY = zVar.y(i18, i19, i26, bitmapA, !z16);
        image.close();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - j16;
        StringBuilder sb7 = new StringBuilder("takePictureAsync total cost:");
        sb7.append(jCurrentTimeMillis2);
        sb7.append(" size:[");
        sb7.append(bitmapY != null ? Integer.valueOf(bitmapY.getWidth()) : null);
        sb7.append(' ');
        sb7.append(bitmapY != null ? Integer.valueOf(bitmapY.getHeight()) : null);
        sb7.append(']');
        m2.j("MicroMsg.Camera.CameraXImpl", sb7.toString(), null);
        int i27 = zVar.f384190d;
        CameraReportStruct cameraReportStructA2 = aVar.a(i27);
        if (cameraReportStructA2 != null) {
            cameraReportStructA2.f52855u = jCurrentTimeMillis2;
        }
        CameraReportStruct cameraReportStructA3 = aVar.a(i27);
        if (cameraReportStructA3 != null) {
            cameraReportStructA3.X = 1;
        }
        this.f437625f.resumeWith(Result.m311constructorimpl(bitmapY));
    }

    @Override // androidx.camera.core.ImageCapture.OnImageCapturedCallback
    public void onError(ImageCaptureException exception) {
        kotlin.jvm.internal.o.g(exception, "exception");
        super.onError(exception);
        m2.e("MicroMsg.Camera.CameraXImpl", "takePictureAsync from imageCapture happen error:" + exception + " cost:" + (System.currentTimeMillis() - this.f437621b), null);
        CameraReportStruct cameraReportStructA = dm0.a.f214982a.a(this.f437620a.f384190d);
        if (cameraReportStructA != null) {
            cameraReportStructA.X = 1;
        }
        this.f437625f.resumeWith(Result.m311constructorimpl(null));
    }
}
