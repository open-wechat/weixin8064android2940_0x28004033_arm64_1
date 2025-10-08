package ya1;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x;
import java.util.ArrayList;
import java.util.Collections;
import wt0.u;

/* loaded from: classes8.dex */
public class d implements u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap[] f433372d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f433373e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f433374f;

    public d(Bitmap[] bitmapArr, int i16, l lVar) {
        this.f433372d = bitmapArr;
        this.f433373e = i16;
        this.f433374f = lVar;
    }

    @Override // wt0.u
    public void b() {
        Resources resources = a3.f181964e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(R.drawable.cbh));
        arrayList.add(resources);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/outerwidget/AppBrandOuterWidget$3", "onLoadFailed", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
        ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/appbrand/outerwidget/AppBrandOuterWidget$3", "onLoadFailed", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        this.f433372d[this.f433373e] = x.p0(bitmapDecodeResource, false, bitmapDecodeResource.getWidth() / 2, false, null);
        int i16 = this.f433373e;
        Bitmap[] bitmapArr = this.f433372d;
        if (i16 == bitmapArr.length - 1) {
            o.f433386c.f433388b = bitmapArr;
            this.f433374f.a();
        }
    }

    @Override // wt0.u
    public void d() {
    }

    @Override // wt0.i0
    public String key() {
        return null;
    }

    @Override // wt0.u
    public void onBitmapLoaded(Bitmap bitmap) {
        Bitmap[] bitmapArr = this.f433372d;
        int i16 = this.f433373e;
        bitmapArr[i16] = bitmap;
        if (i16 == bitmapArr.length - 1) {
            o.f433386c.f433388b = bitmapArr;
            this.f433374f.a();
        }
    }
}
