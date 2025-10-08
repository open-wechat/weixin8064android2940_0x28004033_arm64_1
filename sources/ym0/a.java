package ym0;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageFormat;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.media.Image;
import android.os.SystemClock;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.FieldPacker;
import android.renderscript.RenderScript;
import android.renderscript.Type;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import vn.g1;
import vn.v1;
import yi.u;

/* loaded from: classes13.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final l f437740d;

    /* renamed from: e */
    public final Point f437741e;

    /* renamed from: f */
    public final boolean f437742f;

    /* renamed from: g */
    public final Image f437743g;

    /* renamed from: h */
    public final di5.l f437744h;

    public a(l lVar, Point screenSize, boolean z16, Image image, di5.l imageReadyCallback) {
        o.g(screenSize, "screenSize");
        o.g(image, "image");
        o.g(imageReadyCallback, "imageReadyCallback");
        this.f437740d = lVar;
        this.f437741e = screenSize;
        this.f437742f = z16;
        this.f437743g = image;
        this.f437744h = imageReadyCallback;
    }

    public final Bitmap a(Image image, int i16, int i17) throws IOException {
        if (this.f437740d == null) {
            m2.e("MicroMsg.Camera2ImageSaver", "a error happened when use rs and does not init rs helper", null);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Bitmap bitmapB = b(image, i16, i17, byteArrayOutputStream);
            byteArrayOutputStream.close();
            return bitmapB;
        }
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int width = image.getWidth();
        int height = image.getHeight();
        Point point = this.f437741e;
        float fCeil = (float) Math.ceil((height - (width * (point.x / point.y))) / 2);
        Image.Plane[] planes = image.getPlanes();
        byte[][] bArr = new byte[3][];
        for (int i18 = 0; i18 < 3; i18++) {
            ByteBuffer buffer = planes[i18].getBuffer();
            byte[] bArr2 = new byte[buffer.capacity()];
            buffer.get(bArr2);
            bArr[i18] = bArr2;
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        l lVar = this.f437740d;
        Image.Plane[] planes2 = image.getPlanes();
        o.f(planes2, "getPlanes(...)");
        int i19 = (int) fCeil;
        lVar.getClass();
        lVar.a();
        int rowStride = planes2[0].getRowStride();
        int rowStride2 = planes2[1].getRowStride();
        int pixelStride = planes2[1].getPixelStride();
        RenderScript renderScript = lVar.f437777c;
        Type.Builder builder = new Type.Builder(renderScript, Element.U8(renderScript));
        builder.setX(rowStride).setY(bArr[0].length / rowStride);
        Allocation allocationCreateTyped = Allocation.createTyped(lVar.f437777c, builder.create());
        allocationCreateTyped.copyFrom(bArr[0]);
        u uVar = lVar.f437776b;
        if (uVar != null) {
            synchronized (uVar) {
                uVar.setVar(8, allocationCreateTyped);
            }
        }
        RenderScript renderScript2 = lVar.f437777c;
        Type.Builder builder2 = new Type.Builder(renderScript2, Element.U8(renderScript2));
        builder2.setX(bArr[1].length);
        Allocation allocationCreateTyped2 = Allocation.createTyped(lVar.f437777c, builder2.create());
        allocationCreateTyped2.copyFrom(bArr[1]);
        u uVar2 = lVar.f437776b;
        if (uVar2 != null) {
            synchronized (uVar2) {
                uVar2.setVar(9, allocationCreateTyped2);
            }
        }
        Allocation allocationCreateTyped3 = Allocation.createTyped(lVar.f437777c, builder2.create());
        allocationCreateTyped3.copyFrom(bArr[2]);
        u uVar3 = lVar.f437776b;
        if (uVar3 != null) {
            synchronized (uVar3) {
                uVar3.setVar(10, allocationCreateTyped3);
            }
        }
        u uVar4 = lVar.f437776b;
        if (uVar4 != null) {
            long j16 = 0;
            synchronized (uVar4) {
                FieldPacker fieldPacker = uVar4.f437024b;
                if (fieldPacker != null) {
                    fieldPacker.reset();
                } else {
                    uVar4.f437024b = new FieldPacker(4);
                }
                uVar4.f437024b.addU32(j16);
                uVar4.setVar(3, uVar4.f437024b);
            }
        }
        u uVar5 = lVar.f437776b;
        if (uVar5 != null) {
            uVar5.h(i19);
        }
        u uVar6 = lVar.f437776b;
        if (uVar6 != null) {
            uVar6.g(rowStride2);
        }
        u uVar7 = lVar.f437776b;
        if (uVar7 != null) {
            uVar7.f(pixelStride);
        }
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17 - (i19 * 2)));
        arrayList.add(Integer.valueOf(i16 - 0));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/media/widget/camera2/RenderScriptImageHelper", "yuv2RgbWithCrop", "([Landroid/media/Image$Plane;[[BIIII)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/media/widget/camera2/RenderScriptImageHelper", "yuv2RgbWithCrop", "([Landroid/media/Image$Plane;[[BIIII)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        o.f(bitmapCreateBitmap, "createBitmap(...)");
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(lVar.f437777c, bitmapCreateBitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
        u uVar8 = lVar.f437776b;
        if (uVar8 != null) {
            uVar8.a(allocationCreateFromBitmap);
        }
        allocationCreateFromBitmap.copyTo(bitmapCreateBitmap);
        allocationCreateTyped.destroy();
        allocationCreateTyped2.destroy();
        allocationCreateTyped3.destroy();
        allocationCreateFromBitmap.destroy();
        m2.j("MicroMsg.Camera2ImageSaver", "op1 cost " + (SystemClock.elapsedRealtime() - jElapsedRealtime2), null);
        if (!this.f437742f) {
            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
            Bitmap bitmapC = this.f437740d.c(bitmapCreateBitmap, 270);
            m2.j("MicroMsg.Camera2ImageSaver", "op4 cost " + (SystemClock.elapsedRealtime() - jElapsedRealtime3), null);
            m2.j("MicroMsg.Camera2ImageSaver", "newFunc cost " + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
            return bitmapC;
        }
        long jElapsedRealtime4 = SystemClock.elapsedRealtime();
        Bitmap bitmapC2 = this.f437740d.c(bitmapCreateBitmap, 90);
        m2.j("MicroMsg.Camera2ImageSaver", "op2 cost " + (SystemClock.elapsedRealtime() - jElapsedRealtime4), null);
        long jElapsedRealtime5 = SystemClock.elapsedRealtime();
        l lVar2 = this.f437740d;
        lVar2.getClass();
        lVar2.a();
        u uVar9 = lVar2.f437776b;
        if (uVar9 != null) {
            int width2 = bitmapC2.getWidth();
            synchronized (uVar9) {
                uVar9.setVar(1, width2);
            }
        }
        if (uVar9 != null) {
            int height2 = bitmapC2.getHeight();
            synchronized (uVar9) {
                uVar9.setVar(2, height2);
            }
        }
        Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(lVar2.f437777c, bitmapC2, Allocation.MipmapControl.MIPMAP_NONE, 1);
        bitmapC2.recycle();
        if (uVar9 != null) {
            synchronized (uVar9) {
                uVar9.setVar(0, allocationCreateFromBitmap2);
            }
        }
        int height3 = bitmapC2.getHeight();
        int width3 = bitmapC2.getWidth();
        Bitmap.Config config2 = bitmapC2.getConfig();
        o.d(config2);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(config2);
        arrayList2.add(Integer.valueOf(height3));
        arrayList2.add(Integer.valueOf(width3));
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/media/widget/camera2/RenderScriptImageHelper", "flipBitmap", "(Landroid/graphics/Bitmap;Z)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue(), (Bitmap.Config) arrayList2.get(2));
        ie0.a.e(obj2, bitmapCreateBitmap2, "com/tencent/mm/media/widget/camera2/RenderScriptImageHelper", "flipBitmap", "(Landroid/graphics/Bitmap;Z)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        o.f(bitmapCreateBitmap2, "createBitmap(...)");
        Allocation allocationCreateFromBitmap3 = Allocation.createFromBitmap(lVar2.f437777c, bitmapCreateBitmap2, Allocation.MipmapControl.MIPMAP_NONE, 1);
        if (uVar9 != null) {
            uVar9.b(allocationCreateFromBitmap3, allocationCreateFromBitmap3);
        }
        allocationCreateFromBitmap3.copyTo(bitmapCreateBitmap2);
        allocationCreateFromBitmap3.destroy();
        allocationCreateFromBitmap2.destroy();
        m2.j("MicroMsg.Camera2ImageSaver", "op3 cost " + (SystemClock.elapsedRealtime() - jElapsedRealtime5), null);
        m2.j("MicroMsg.Camera2ImageSaver", "newFunc cost " + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
        return bitmapCreateBitmap2;
    }

    public final Bitmap b(Image image, int i16, int i17, ByteArrayOutputStream byteArrayOutputStream) {
        Rect rect;
        int i18;
        Rect cropRect = image.getCropRect();
        int format = image.getFormat();
        int iWidth = cropRect.width();
        int iHeight = cropRect.height();
        Image.Plane[] planes = image.getPlanes();
        int i19 = iWidth * iHeight;
        byte[] bArr = new byte[(ImageFormat.getBitsPerPixel(format) * i19) / 8];
        byte[] bArr2 = new byte[planes[0].getRowStride()];
        int length = planes.length;
        int i26 = 1;
        int i27 = 0;
        int i28 = 0;
        int i29 = 1;
        while (i27 < length) {
            if (i27 != 0) {
                if (i27 == i26) {
                    i28 = i19 + 1;
                } else if (i27 == 2) {
                    i28 = i19;
                }
                i29 = 2;
            } else {
                i29 = i26;
                i28 = 0;
            }
            ByteBuffer buffer = planes[i27].getBuffer();
            int rowStride = planes[i27].getRowStride();
            int pixelStride = planes[i27].getPixelStride();
            Image.Plane[] planeArr = planes;
            int i36 = i27 == 0 ? 0 : 1;
            int i37 = iWidth >> i36;
            int i38 = iWidth;
            int i39 = iHeight >> i36;
            int i46 = iHeight;
            int i47 = i19;
            buffer.position(((cropRect.top >> i36) * rowStride) + ((cropRect.left >> i36) * pixelStride));
            int i48 = 0;
            while (i48 < i39) {
                if (pixelStride == 1 && i29 == 1) {
                    buffer.get(bArr, i28, i37);
                    i28 += i37;
                    rect = cropRect;
                    i18 = i37;
                } else {
                    rect = cropRect;
                    i18 = ((i37 - 1) * pixelStride) + 1;
                    buffer.get(bArr2, 0, i18);
                    for (int i49 = 0; i49 < i37; i49++) {
                        bArr[i28] = bArr2[i49 * pixelStride];
                        i28 += i29;
                    }
                }
                if (i48 < i39 - 1) {
                    buffer.position((buffer.position() + rowStride) - i18);
                }
                i48++;
                cropRect = rect;
            }
            i27++;
            planes = planeArr;
            iWidth = i38;
            iHeight = i46;
            i19 = i47;
            i26 = 1;
        }
        byte[] bArrW = s63.d.w(bArr, i16, i17, 90);
        o.f(bArrW, "rotateNv21(...)");
        if (this.f437742f) {
            SightVideoJNI.mirrorCameraData(bArrW, i17, i16, true);
        }
        Point point = this.f437741e;
        float f16 = i16 * (point.x / point.y);
        float f17 = (i17 - f16) / 2;
        new YuvImage(bArrW, 17, i17, i16, null).compressToJpeg(new Rect((int) f17, 0, (int) (f16 + f17), i16), 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        int size = byteArrayOutputStream.size();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(size));
        arrayList.add(0);
        arrayList.add(byteArray);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/media/widget/camera2/Camera2ImageSaver", "convertBitmapUseYuvImage", "(Landroid/media/Image;IILjava/io/ByteArrayOutputStream;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue());
        ie0.a.e(obj, bitmapDecodeByteArray, "com/tencent/mm/media/widget/camera2/Camera2ImageSaver", "convertBitmapUseYuvImage", "(Landroid/media/Image;IILjava/io/ByteArrayOutputStream;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
        o.f(bitmapDecodeByteArray, "decodeByteArray(...)");
        return bitmapDecodeByteArray;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmapA;
        int i16;
        Image image = this.f437743g;
        int[] iArr = ln0.c.f298815a;
        g1 g1Var = v1.f384941i;
        boolean z16 = (g1Var == null || (i16 = g1Var.f384821w) == -1 || i16 != 1) ? false : true;
        try {
            try {
                int width = image.getWidth();
                int height = image.getHeight();
                if (z16) {
                    bitmapA = a(image, width, height);
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    Bitmap bitmapB = b(image, width, height, byteArrayOutputStream);
                    byteArrayOutputStream.close();
                    bitmapA = bitmapB;
                }
                this.f437744h.invoke(bitmapA);
            } catch (Exception e16) {
                m2.e("MicroMsg.Camera2ImageSaver", "take photo use image stream error", e16.getLocalizedMessage());
            }
        } finally {
            image.close();
        }
    }
}
