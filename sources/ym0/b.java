package ym0;

import android.graphics.Matrix;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Matrix f437745a;

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public b(android.hardware.camera2.CameraCharacteristics r6, android.graphics.Rect r7) {
        /*
            r5 = this;
            java.lang.String r0 = "mCameraCharacteristics"
            kotlin.jvm.internal.o.g(r6, r0)
            java.lang.String r0 = "previewRect"
            kotlin.jvm.internal.o.g(r7, r0)
            r5.<init>()
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>(r7)
            float r1 = r0.width()
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L1f
            r1 = r3
            goto L20
        L1f:
            r1 = r4
        L20:
            if (r1 != 0) goto L2f
            float r1 = r0.height()
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L2c
            r1 = r3
            goto L2d
        L2c:
            r1 = r4
        L2d:
            if (r1 == 0) goto L48
        L2f:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "IllegalArgumentException("
            r1.<init>(r2)
            r1.append(r7)
            r7 = 41
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            r1 = 0
            java.lang.String r2 = "MicroMsg.CameraFocusCoordinateTrans"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r7, r1)
        L48:
            android.hardware.camera2.CameraCharacteristics$Key r7 = android.hardware.camera2.CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE
            java.lang.Object r7 = r6.get(r7)
            android.graphics.Rect r7 = (android.graphics.Rect) r7
            android.hardware.camera2.CameraCharacteristics$Key r1 = android.hardware.camera2.CameraCharacteristics.SENSOR_ORIENTATION
            java.lang.Object r1 = r6.get(r1)
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L5f
            int r1 = r1.intValue()
            goto L61
        L5f:
            r1 = 90
        L61:
            android.graphics.RectF r2 = new android.graphics.RectF
            r2.<init>(r7)
            android.hardware.camera2.CameraCharacteristics$Key r7 = android.hardware.camera2.CameraCharacteristics.LENS_FACING
            java.lang.Object r6 = r6.get(r7)
            java.lang.Integer r6 = (java.lang.Integer) r6
            if (r6 == 0) goto L77
            int r6 = r6.intValue()
            if (r6 != 0) goto L77
            goto L78
        L77:
            r3 = r4
        L78:
            android.graphics.Matrix r6 = new android.graphics.Matrix
            r6.<init>()
            r7 = 1065353216(0x3f800000, float:1.0)
            if (r3 == 0) goto L84
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            goto L85
        L84:
            r3 = r7
        L85:
            r6.setScale(r3, r7)
            float r7 = (float) r1
            float r7 = -r7
            r6.postRotate(r7)
            r6.mapRect(r0)
            android.graphics.Matrix r7 = new android.graphics.Matrix
            r7.<init>()
            android.graphics.Matrix$ScaleToFit r1 = android.graphics.Matrix.ScaleToFit.FILL
            r7.setRectToRect(r0, r2, r1)
            r6.setConcat(r7, r6)
            r5.f437745a = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ym0.b.<init>(android.hardware.camera2.CameraCharacteristics, android.graphics.Rect):void");
    }
}
