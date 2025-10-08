package zu1;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import hj3.o0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class a implements gk3.b {

    /* renamed from: a, reason: collision with root package name */
    public final List f447464a;

    /* renamed from: b, reason: collision with root package name */
    public long f447465b;

    /* renamed from: c, reason: collision with root package name */
    public final Matrix f447466c;

    /* renamed from: d, reason: collision with root package name */
    public final Paint f447467d;

    /* renamed from: e, reason: collision with root package name */
    public final Canvas f447468e;

    /* renamed from: f, reason: collision with root package name */
    public final Bitmap f447469f;

    /* renamed from: g, reason: collision with root package name */
    public final o0 f447470g;

    public a(RectF preViewRect) {
        kotlin.jvm.internal.o.g(preViewRect, "preViewRect");
        int i16 = xu1.o.f427660d;
        ArrayList arrayList = new ArrayList();
        this.f447464a = arrayList;
        Matrix matrix = new Matrix();
        this.f447466c = matrix;
        Paint paint = new Paint();
        this.f447467d = paint;
        this.f447470g = new o0(arrayList);
        float f16 = i16;
        matrix.setPolyToPoly(new float[]{preViewRect.left, preViewRect.top, preViewRect.right, preViewRect.bottom}, 0, new float[]{0.0f, 0.0f, f16, f16}, 0, 2);
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i16));
        arrayList2.add(Integer.valueOf(i16));
        Object obj = new Object();
        Collections.reverse(arrayList2);
        ie0.a.d(obj, arrayList2.toArray(), "com/tencent/mm/plugin/emojicapture/model/mix/EmojiFrameRetriever", "<init>", "(Landroid/graphics/RectF;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue(), (Bitmap.Config) arrayList2.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/emojicapture/model/mix/EmojiFrameRetriever", "<init>", "(Landroid/graphics/RectF;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        this.f447469f = bitmapCreateBitmap;
        this.f447468e = new Canvas(bitmapCreateBitmap);
    }

    @Override // gk3.b
    public gk3.a a() {
        if (((ArrayList) this.f447464a).size() <= 0) {
            return null;
        }
        Canvas canvas = this.f447468e;
        int iSave = canvas.save();
        canvas.drawColor(0, PorterDuff.Mode.MULTIPLY);
        canvas.concat(this.f447466c);
        this.f447465b = this.f447470g.a(canvas, this.f447467d);
        canvas.restoreToCount(iSave);
        return new gk3.a(this.f447469f, this.f447465b);
    }
}
