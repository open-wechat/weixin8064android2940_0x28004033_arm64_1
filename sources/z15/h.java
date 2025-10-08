package z15;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class h implements rj.h {
    @Override // rj.h
    public void a(Object obj, Object obj2, Object obj3) {
        String str = (String) obj;
        Bitmap bitmap = (Bitmap) obj2;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        m2.j("ChatMultiTypeCacheManager", "recycle thumb bitmap: " + bitmap + " path: " + str, null);
        bitmap.recycle();
    }
}
