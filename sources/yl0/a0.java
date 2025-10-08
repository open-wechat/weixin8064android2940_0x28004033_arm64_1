package yl0;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.camera.core.ImageProxy;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes11.dex */
public abstract class a0 {
    public static final Bitmap a(ImageProxy imageProxy) {
        kotlin.jvm.internal.o.g(imageProxy, "<this>");
        ByteBuffer buffer = imageProxy.getPlanes()[0].getBuffer();
        kotlin.jvm.internal.o.f(buffer, "getBuffer(...)");
        buffer.rewind();
        int iCapacity = buffer.capacity();
        byte[] bArr = new byte[iCapacity];
        buffer.get(bArr);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iCapacity));
        arrayList.add(0);
        arrayList.add(bArr);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/media/camera/instance/camerax/CameraXImplKt", "toBitmap", "(Landroidx/camera/core/ImageProxy;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue());
        ie0.a.e(obj, bitmapDecodeByteArray, "com/tencent/mm/media/camera/instance/camerax/CameraXImplKt", "toBitmap", "(Landroidx/camera/core/ImageProxy;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapDecodeByteArray, "decodeByteArray(...)");
        return bitmapDecodeByteArray;
    }
}
