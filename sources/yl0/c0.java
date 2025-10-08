package yl0;

import android.graphics.Matrix;
import android.graphics.PointF;
import androidx.camera.core.MeteringPointFactory;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class c0 extends MeteringPointFactory {

    /* renamed from: a, reason: collision with root package name */
    public final vl0.g f437548a = new vl0.g();

    /* renamed from: b, reason: collision with root package name */
    public final Matrix f437549b = new Matrix();

    @Override // androidx.camera.core.MeteringPointFactory
    public PointF convertPoint(float f16, float f17) {
        vl0.g gVar = this.f437548a;
        float fWidth = f16 / gVar.f384206d.width();
        float fHeight = f17 / gVar.f384206d.height();
        float[] fArr = new float[2];
        this.f437549b.mapPoints(fArr, new float[]{fWidth, fHeight});
        m2.j("MicroMsg.Camera.CameraKitFocusHelper", "convertPoint origin:[" + fWidth + ' ' + fHeight + "] dest:[" + fArr[0] + ' ' + fArr[1] + ']', null);
        return new PointF(fArr[0], fArr[1]);
    }
}
