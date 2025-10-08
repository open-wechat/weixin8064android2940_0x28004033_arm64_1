package zh3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.opengl.Matrix;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public final class e0 {

    /* renamed from: e, reason: collision with root package name */
    public static final float[] f444876e = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};

    /* renamed from: f, reason: collision with root package name */
    public static final float[] f444877f = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};

    /* renamed from: g, reason: collision with root package name */
    public static final long f444878g = 1380 + (300 / 2);

    /* renamed from: h, reason: collision with root package name */
    public static final long f444879h = 1680;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f444880a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final b f444881b = new b();

    /* renamed from: c, reason: collision with root package name */
    public yw4.j f444882c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f444883d;

    public final c0 a(long j16) {
        float f16;
        long j17 = j16;
        c0 c0Var = new c0(this);
        ArrayList arrayList = this.f444880a;
        if (arrayList.size() == 0) {
            return null;
        }
        int size = arrayList.size();
        float[] fArr = f444877f;
        float[] fArr2 = f444876e;
        float[] fArr3 = c0Var.f444866e;
        float[] fArr4 = c0Var.f444865d;
        if (size == 1) {
            c0Var.f444862a = 0;
            c0Var.f444863b = 0.0f;
            c0Var.f444864c = 1.0f;
            float[] fArr5 = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
            float f17 = ((j17 / 15000) / 2) + 1.0f;
            fArr5[0] = f17;
            fArr5[5] = f17;
            Matrix.multiplyMM(c0Var.f444865d, 0, fArr2, 0, fArr, 0);
            Matrix.multiplyMM(c0Var.f444866e, 0, fArr5, 0, fArr, 0);
            if (this.f444883d) {
                Matrix.scaleM(fArr4, 0, 1.0f, -1.0f, 1.0f);
                Matrix.scaleM(fArr3, 0, 1.0f, -1.0f, 1.0f);
            }
            return c0Var;
        }
        Matrix.multiplyMM(c0Var.f444865d, 0, fArr2, 0, fArr, 0);
        Matrix.multiplyMM(c0Var.f444866e, 0, fArr2, 0, fArr, 0);
        long size2 = arrayList.size() - 1;
        long j18 = f444879h;
        long j19 = f444878g;
        boolean z16 = j17 < (size2 * j18) + j19;
        long size3 = j17 > j19 ? (((j17 - j19) / j18) + 1) % arrayList.size() : 0L;
        c0Var.f444862a = (int) size3;
        if (size3 == 0 && z16) {
            c0Var.f444863b = 0.0f;
            c0Var.f444864c = 1.0f;
            f16 = 1.0f;
        } else {
            if (j17 > j19) {
                j17 = (j17 - j19) % j18;
            }
            if (j17 < 300) {
                float f18 = j17 / 300;
                c0Var.f444864c = f18;
                f16 = 1.0f;
                c0Var.f444863b = 1.0f - f18;
            } else {
                f16 = 1.0f;
                c0Var.f444863b = 0.0f;
                c0Var.f444864c = 1.0f;
            }
        }
        if (this.f444883d) {
            Matrix.scaleM(fArr4, 0, f16, -1.0f, f16);
            Matrix.scaleM(fArr3, 0, f16, -1.0f, f16);
        }
        return c0Var;
    }

    public final void b(d0 d0Var) {
        int iA;
        if (d0Var.f444868a == null || d0Var.f444869b == null) {
            ah0.c cVar = new ah0.c("addImage");
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            String str = d0Var.f444874g;
            ArrayList arrayList = new ArrayList();
            arrayList.add(options);
            arrayList.add(str);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/background/image2video/StoryImagePlayer", "loadImage", "(Lcom/tencent/mm/plugin/recordvideo/background/image2video/StoryImagePlayer$PlayItem;)V", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
            ie0.a.e(obj, BitmapFactory.decodeFile((String) arrayList.get(0), (BitmapFactory.Options) arrayList.get(1)), "com/tencent/mm/plugin/recordvideo/background/image2video/StoryImagePlayer", "loadImage", "(Lcom/tencent/mm/plugin/recordvideo/background/image2video/StoryImagePlayer$PlayItem;)V", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
            int i16 = options.outWidth;
            int i17 = options.outHeight;
            ei3.o oVar = ei3.o.f221648a;
            options.inSampleSize = com.tencent.mm.sdk.platformtools.x.e(i16, i17, oVar.a(), oVar.a());
            options.inJustDecodeBounds = false;
            Bitmap bitmapC = c(com.tencent.mm.graphics.e.d(d0Var.f444874g, options));
            m2.j("MicroMsg.Story.StoryImagePlayer", "resizeBitmap first " + cVar, null);
            long jCurrentTimeMillis = System.currentTimeMillis();
            options.inSampleSize = com.tencent.mm.sdk.platformtools.x.e(i16, i17, oVar.a() / 2, oVar.a() / 2);
            Bitmap bitmapC2 = c(com.tencent.mm.graphics.e.d(d0Var.f444874g, options));
            try {
                if (this.f444882c == null) {
                    this.f444882c = new yw4.j(a3.f181960a);
                }
                yw4.j jVar = this.f444882c;
                kotlin.jvm.internal.o.d(jVar);
                jVar.b(bitmapC2, 4.0f);
            } catch (Exception e16) {
                m2.n("MicroMsg.Story.StoryImagePlayer", e16, "rsblur exception", new Object[0]);
                m2.j("MicroMsg.Story.StoryImagePlayer", "rsblur exception, path:%s", d0Var.f444874g);
                if (m2.g() >= 1) {
                    co.a.makeText(a3.f181960a, "RenderScript Exception", 0).show();
                }
                Point pointC = oVar.c();
                bitmapC2 = com.tencent.mm.sdk.platformtools.x.o(Color.parseColor("#ff000000"), pointC.x, pointC.y);
                kotlin.jvm.internal.o.f(bitmapC2, "createColorBitmap(...)");
            }
            Bitmap bitmap = bitmapC2;
            m2.j("MicroMsg.Story.StoryImagePlayer", "fastblur cost:%s, sampleSize:%s, width:%s, height:%s resizeBitmap second " + cVar, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(options.inSampleSize), Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()));
            if (bitmapC != null) {
                String path = d0Var.f444874g;
                kotlin.jvm.internal.o.g(path, "path");
                try {
                    iA = com.tencent.mm.sdk.platformtools.l.a(path);
                } catch (IOException e17) {
                    m2.n("MicroMsg.Story.StoryImagePlayer", e17, "readPictureDegree", new Object[0]);
                    iA = 0;
                }
                if (iA == 0) {
                    d0Var.f444868a = bitmapC;
                    d0Var.f444869b = bitmap;
                    d0Var.f444870c = bitmapC.getWidth();
                    Bitmap bitmap2 = d0Var.f444868a;
                    kotlin.jvm.internal.o.d(bitmap2);
                    d0Var.f444871d = bitmap2.getHeight();
                    return;
                }
                android.graphics.Matrix matrix = new android.graphics.Matrix();
                matrix.postRotate(iA);
                int width = bitmapC.getWidth();
                int height = bitmapC.getHeight();
                je0.a aVar = new je0.a();
                ThreadLocal threadLocal = je0.c.f279565a;
                Boolean bool = Boolean.TRUE;
                aVar.c(bool);
                aVar.c(matrix);
                aVar.c(Integer.valueOf(height));
                aVar.c(Integer.valueOf(width));
                aVar.c(0);
                aVar.c(0);
                aVar.c(bitmapC);
                Object obj2 = new Object();
                ie0.a.d(obj2, aVar.b(), "com/tencent/mm/plugin/recordvideo/background/image2video/StoryImagePlayer", "loadImage", "(Lcom/tencent/mm/plugin/recordvideo/background/image2video/StoryImagePlayer$PlayItem;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (android.graphics.Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
                ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/plugin/recordvideo/background/image2video/StoryImagePlayer", "loadImage", "(Lcom/tencent/mm/plugin/recordvideo/background/image2video/StoryImagePlayer$PlayItem;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
                int width2 = bitmap.getWidth();
                int height2 = bitmap.getHeight();
                je0.a aVar2 = new je0.a();
                aVar2.c(bool);
                aVar2.c(matrix);
                aVar2.c(Integer.valueOf(height2));
                aVar2.c(Integer.valueOf(width2));
                aVar2.c(0);
                aVar2.c(0);
                aVar2.c(bitmap);
                Object obj3 = new Object();
                ie0.a.d(obj3, aVar2.b(), "com/tencent/mm/plugin/recordvideo/background/image2video/StoryImagePlayer", "loadImage", "(Lcom/tencent/mm/plugin/recordvideo/background/image2video/StoryImagePlayer$PlayItem;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap((Bitmap) aVar2.a(0), ((Integer) aVar2.a(1)).intValue(), ((Integer) aVar2.a(2)).intValue(), ((Integer) aVar2.a(3)).intValue(), ((Integer) aVar2.a(4)).intValue(), (android.graphics.Matrix) aVar2.a(5), ((Boolean) aVar2.a(6)).booleanValue());
                ie0.a.e(obj3, bitmapCreateBitmap2, "com/tencent/mm/plugin/recordvideo/background/image2video/StoryImagePlayer", "loadImage", "(Lcom/tencent/mm/plugin/recordvideo/background/image2video/StoryImagePlayer$PlayItem;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                kotlin.jvm.internal.o.f(bitmapCreateBitmap2, "createBitmap(...)");
                d0Var.f444868a = bitmapCreateBitmap;
                d0Var.f444870c = bitmapCreateBitmap.getWidth();
                Bitmap bitmap3 = d0Var.f444868a;
                kotlin.jvm.internal.o.d(bitmap3);
                d0Var.f444871d = bitmap3.getHeight();
                d0Var.f444869b = bitmapCreateBitmap2;
            }
        }
    }

    public final Bitmap c(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        if (bitmap.getWidth() % 2 != 1) {
            return bitmap;
        }
        int width = bitmap.getWidth() + 1;
        int height = bitmap.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(height));
        arrayList.add(Integer.valueOf(width));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/background/image2video/StoryImagePlayer", "resizeBitmap", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/recordvideo/background/image2video/StoryImagePlayer", "resizeBitmap", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.d(bitmapCreateBitmap);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawARGB(0, 0, 0, 0);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return bitmapCreateBitmap;
    }
}
