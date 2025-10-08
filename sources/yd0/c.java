package yd0;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import ph5.c0;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a */
    public static final c f434831a;

    /* renamed from: b */
    public static final List f434832b;

    /* renamed from: c */
    public static h f434833c;

    /* renamed from: d */
    public static boolean f434834d;

    static {
        c cVar = new c();
        f434831a = cVar;
        String str = vj0.b.h() + "photoedit";
        String string = a3.f181960a.getString(R.string.hif);
        o.f(string, "getString(...)");
        a aVar = new a(0, string, "");
        String string2 = a3.f181960a.getString(R.string.hi8);
        o.f(string2, "getString(...)");
        a aVar2 = new a(1, string2, str + "/filter_source_0.png");
        String string3 = a3.f181960a.getString(R.string.hi9);
        o.f(string3, "getString(...)");
        a aVar3 = new a(2, string3, str + "/filter_source_1.png");
        String string4 = a3.f181960a.getString(R.string.hi_);
        o.f(string4, "getString(...)");
        a aVar4 = new a(3, string4, str + "/filter_source_2.png");
        String string5 = a3.f181960a.getString(R.string.hia);
        o.f(string5, "getString(...)");
        a aVar5 = new a(4, string5, str + "/filter_source_3.png");
        String string6 = a3.f181960a.getString(R.string.hib);
        o.f(string6, "getString(...)");
        a aVar6 = new a(5, string6, str + "/filter_source_4.png");
        String string7 = a3.f181960a.getString(R.string.hic);
        o.f(string7, "getString(...)");
        a aVar7 = new a(6, string7, str + "/filter_source_5.png");
        String string8 = a3.f181960a.getString(R.string.hid);
        o.f(string8, "getString(...)");
        a aVar8 = new a(7, string8, str + "/filter_source_6.png");
        String string9 = a3.f181960a.getString(R.string.hie);
        o.f(string9, "getString(...)");
        f434832b = c0.i(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, new a(8, string9, str + "/filter_source_7.png"));
        AssetManager assets = a3.f181960a.getAssets();
        o.f(assets, "getAssets(...)");
        cVar.a(assets, "photofilters", str);
    }

    public final void a(AssetManager assets, String assetsPath, String localPath) throws IOException {
        o.g(assets, "assets");
        o.g(assetsPath, "assetsPath");
        o.g(localPath, "localPath");
        try {
            String[] list = assets.list(assetsPath);
            if (list == null) {
                return;
            }
            if (!(list.length == 0)) {
                w6.v(localPath);
                for (String str : list) {
                    f434831a.a(assets, assetsPath + '/' + str, localPath + '/' + str);
                }
                return;
            }
            InputStream inputStreamOpen = assets.open(assetsPath);
            try {
                OutputStream outputStreamL = w6.L(localPath, false);
                try {
                    o.d(inputStreamOpen);
                    o.d(outputStreamL);
                    ai5.a.b(inputStreamOpen, outputStreamL, 0, 2, null);
                    ai5.b.a(outputStreamL, null);
                    ai5.b.a(inputStreamOpen, null);
                } finally {
                }
            } finally {
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.BitmapFilter", e16, "copyAssets", new Object[0]);
        }
    }

    public final Bitmap b(Bitmap preBitmap, int i16, int i17, int i18, float f16) {
        Object next;
        o.g(preBitmap, "preBitmap");
        if (!f434834d) {
            d(preBitmap);
        }
        if (f434833c == null) {
            m2.s("MicroMsg.BitmapFilter", "filter render is null", null);
            Bitmap.Config config = preBitmap.getConfig();
            o.d(config);
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i18));
            arrayList.add(Integer.valueOf(i17));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/glrender/BitmapFilter", "filterBitmap", "(Landroid/graphics/Bitmap;IIIF)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/glrender/BitmapFilter", "filterBitmap", "(Landroid/graphics/Bitmap;IIIF)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            o.f(bitmapCreateBitmap, "createBitmap(...)");
            return bitmapCreateBitmap;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = f434832b.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((a) next).f434826a == i16) {
                break;
            }
        }
        a aVar = (a) next;
        String str = aVar != null ? aVar.f434828c : null;
        if (x8.K0(str)) {
            if (i16 != 0) {
                m2.e("MicroMsg.BitmapFilter", "lut file not exist:" + str, null);
            }
            h hVar = f434833c;
            o.d(hVar);
            return c(hVar.a(), i17, i18, i16);
        }
        Object obj2 = new Object();
        h0 h0Var = new h0();
        h hVar2 = f434833c;
        o.d(hVar2);
        o.d(str);
        hVar2.f434841a.post(new d(hVar2, new b(obj2, h0Var), str, f16));
        synchronized (obj2) {
            if (h0Var.f292782d == null) {
                obj2.wait();
            }
        }
        Object obj3 = h0Var.f292782d;
        o.d(obj3);
        Bitmap bitmap = (Bitmap) obj3;
        if (i17 == bitmap.getWidth() && i18 == bitmap.getHeight()) {
            StringBuilder sb6 = new StringBuilder("filterBitmap cost ");
            sb6.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb6.append("ms, bitmap width:");
            h hVar3 = f434833c;
            o.d(hVar3);
            sb6.append(Integer.valueOf(hVar3.a().getWidth()));
            sb6.append(", height:");
            h hVar4 = f434833c;
            o.d(hVar4);
            sb6.append(Integer.valueOf(hVar4.a().getHeight()));
            m2.j("MicroMsg.BitmapFilter", sb6.toString(), null);
            Object obj4 = h0Var.f292782d;
            o.d(obj4);
            return (Bitmap) obj4;
        }
        Bitmap bitmapC = f434831a.c(bitmap, i17, i18, 0);
        StringBuilder sb7 = new StringBuilder("filterBitmap cost ");
        sb7.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb7.append("ms, bitmap width:");
        h hVar5 = f434833c;
        o.d(hVar5);
        sb7.append(Integer.valueOf(hVar5.a().getWidth()));
        sb7.append(", height:");
        h hVar6 = f434833c;
        o.d(hVar6);
        sb7.append(Integer.valueOf(hVar6.a().getHeight()));
        sb7.append(", targetWidth:");
        sb7.append(i17);
        sb7.append(", targetHeight:");
        sb7.append(i18);
        m2.j("MicroMsg.BitmapFilter", sb7.toString(), null);
        return bitmapC;
    }

    public final Bitmap c(Bitmap bitmap, int i16, int i17, int i18) {
        Bitmap.Config config = bitmap.getConfig();
        o.d(config);
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i16));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/glrender/BitmapFilter", "filterToTargetSizeByMatrix", "(Landroid/graphics/Bitmap;III)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/glrender/BitmapFilter", "filterToTargetSizeByMatrix", "(Landroid/graphics/Bitmap;III)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        o.f(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.set(i18 != 0 ? i18 != 1 ? i18 != 2 ? i18 != 3 ? i18 != 4 ? i18 != 5 ? new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f} : new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 100.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f} : new float[]{1.0f, 0.0f, 0.0f, 0.0f, 100.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f} : new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 2.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f} : new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 2.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f} : new float[]{2.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f} : new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        Paint paint = new Paint();
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        canvas.drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), new Rect(0, 0, i16, i17), paint);
        return bitmapCreateBitmap;
    }

    public final void d(Bitmap bitmap) {
        o.g(bitmap, "bitmap");
        if (!f434834d) {
            h hVar = new h();
            o.f(a3.f181960a, "getContext(...)");
            hVar.f434847g = bitmap;
            hVar.f434851k = bitmap.getWidth();
            hVar.f434852l = bitmap.getHeight();
            hVar.f434841a.post(new f(hVar));
            f434833c = hVar;
        }
        f434834d = true;
    }
}
