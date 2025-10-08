package zj4;

import android.content.Context;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Build;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class w extends AsyncTask {

    /* renamed from: a */
    public final Context f445351a;

    /* renamed from: b */
    public final String f445352b;

    /* renamed from: c */
    public final v f445353c;

    public w(Context context, String str, v vVar) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f445351a = context;
        this.f445352b = str;
        this.f445353c = vVar;
    }

    public final Bitmap a(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        Rect bounds = drawable.getBounds();
        kotlin.jvm.internal.o.f(bounds, "getBounds(...)");
        int iWidth = !bounds.isEmpty() ? bounds.width() : drawable.getIntrinsicWidth();
        int iHeight = !bounds.isEmpty() ? bounds.height() : drawable.getIntrinsicHeight();
        if (iWidth <= 0) {
            iWidth = 1;
        }
        if (iHeight <= 0) {
            iHeight = 1;
        }
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iHeight));
        arrayList.add(Integer.valueOf(iWidth));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/browser/BrowserIconLoadTask", "convertDrawableToRoundedBitmap", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/webview/ui/tools/browser/BrowserIconLoadTask", "convertDrawableToRoundedBitmap", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        drawable.setBounds(bounds);
        return bitmapCreateBitmap;
    }

    public final BitmapDrawable b(Bitmap bitmap, boolean z16) {
        if (bitmap == null) {
            return null;
        }
        return new BitmapDrawable(this.f445351a.getResources(), com.tencent.mm.sdk.platformtools.x.o0(bitmap, z16, Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.16666667f));
    }

    @Override // android.os.AsyncTask
    public Object doInBackground(Object[] objArr) {
        Throwable th6;
        Drawable drawableD;
        BitmapDrawable bitmapDrawableB;
        ResolveInfo[] params = (ResolveInfo[]) objArr;
        kotlin.jvm.internal.o.g(params, "params");
        Drawable drawable = null;
        try {
            drawableD = r.d(this.f445351a, params[0]);
        } catch (Throwable th7) {
            th6 = th7;
        }
        try {
            if (drawableD instanceof BitmapDrawable) {
                bitmapDrawableB = b(((BitmapDrawable) drawableD).getBitmap(), false);
                if (bitmapDrawableB != null) {
                    drawableD = bitmapDrawableB;
                }
            } else if (Build.VERSION.SDK_INT >= 26 && (drawableD instanceof AdaptiveIconDrawable) && (bitmapDrawableB = b(a(drawableD), true)) != null) {
                drawableD = bitmapDrawableB;
            }
            m2.j("MicroMsg.BrowserIconLoadTask", "BrowserIconLoadTask doInBackground name: " + this.f445352b + ", iconDrawable " + drawableD, null);
            return drawableD;
        } catch (Throwable th8) {
            th6 = th8;
            drawable = drawableD;
            m2.n("MicroMsg.BrowserIconLoadTask", th6, "loadBrowserIcon exception", new Object[0]);
            return drawable;
        }
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        Drawable drawable = (Drawable) obj;
        if (drawable == null) {
            m2.e("MicroMsg.BrowserIconLoadTask", "loadBrowserIcon failed: %s", this.f445352b);
        }
        v vVar = this.f445353c;
        if (vVar != null) {
            vVar.a(drawable);
        }
    }
}
