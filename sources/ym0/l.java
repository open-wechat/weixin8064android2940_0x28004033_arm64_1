package ym0;

import android.content.Context;
import android.graphics.Bitmap;
import android.renderscript.Allocation;
import android.renderscript.RenderScript;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import oh5.f0;
import yi.u;

/* loaded from: classes13.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final Context f437775a;

    /* renamed from: b, reason: collision with root package name */
    public final u f437776b;

    /* renamed from: c, reason: collision with root package name */
    public RenderScript f437777c;

    public l(Context mContext) {
        o.g(mContext, "mContext");
        this.f437775a = mContext;
        m2.j("MicroMsg.RenderScriptImageHelper", "rs create: " + this, null);
        String str = z.f182616a;
        this.f437777c = RenderScript.create(mContext);
        this.f437776b = new u(this.f437777c);
    }

    public final void a() {
        if (this.f437777c != null) {
            return;
        }
        throw new NullPointerException("RenderScript has been destroyed!!! " + this);
    }

    public final void b() {
        f0 f0Var;
        m2.j("MicroMsg.RenderScriptImageHelper", "release rs script " + this, null);
        u uVar = this.f437776b;
        if (uVar != null) {
            uVar.destroy();
        }
        RenderScript renderScript = this.f437777c;
        if (renderScript != null) {
            m2.j("MicroMsg.RenderScriptImageHelper", "rs destroy", null);
            renderScript.destroy();
            this.f437777c = null;
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("MicroMsg.RenderScriptImageHelper", "rs has already been destroyed!!! " + this, null);
        }
    }

    public final Bitmap c(Bitmap bitmap, int i16) {
        o.g(bitmap, "bitmap");
        a();
        if (i16 == 0) {
            return bitmap;
        }
        u uVar = this.f437776b;
        if (uVar != null) {
            int width = bitmap.getWidth();
            synchronized (uVar) {
                uVar.setVar(1, width);
            }
        }
        if (uVar != null) {
            int height = bitmap.getHeight();
            synchronized (uVar) {
                uVar.setVar(2, height);
            }
        }
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.f437777c, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
        bitmap.recycle();
        if (uVar != null) {
            synchronized (uVar) {
                uVar.setVar(0, allocationCreateFromBitmap);
            }
        }
        int width2 = (i16 == 90 || i16 == 270) ? bitmap.getWidth() : bitmap.getHeight();
        int height2 = (i16 == 90 || i16 == 270) ? bitmap.getHeight() : bitmap.getWidth();
        Bitmap.Config config = bitmap.getConfig();
        o.d(config);
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(width2));
        arrayList.add(Integer.valueOf(height2));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/media/widget/camera2/RenderScriptImageHelper", "rotateBitmap", "(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/media/widget/camera2/RenderScriptImageHelper", "rotateBitmap", "(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        o.f(bitmapCreateBitmap, "createBitmap(...)");
        Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(this.f437777c, bitmapCreateBitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
        if (i16 != 90) {
            if (i16 != 180) {
                if (i16 == 270 && uVar != null) {
                    uVar.d(allocationCreateFromBitmap2, allocationCreateFromBitmap2);
                }
            } else if (uVar != null) {
                uVar.c(allocationCreateFromBitmap2, allocationCreateFromBitmap2);
            }
        } else if (uVar != null) {
            uVar.e(allocationCreateFromBitmap2, allocationCreateFromBitmap2);
        }
        allocationCreateFromBitmap2.copyTo(bitmapCreateBitmap);
        allocationCreateFromBitmap2.destroy();
        allocationCreateFromBitmap.destroy();
        return bitmapCreateBitmap;
    }

    public final void finalize() {
        if (this.f437777c != null) {
            m2.e("MicroMsg.RenderScriptImageHelper", "RS leak warning: maybe you forget to call destroy!!! " + this, null);
        }
    }
}
