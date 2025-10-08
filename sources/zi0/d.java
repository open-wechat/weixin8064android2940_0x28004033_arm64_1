package zi0;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import di5.l;

/* loaded from: classes3.dex */
public final class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f444950d;

    /* renamed from: e */
    public final /* synthetic */ l f444951e;

    /* renamed from: f */
    public final /* synthetic */ float f444952f;

    /* renamed from: g */
    public final /* synthetic */ int f444953g;

    public d(Bitmap bitmap, l lVar, float f16, int i16) {
        this.f444950d = bitmap;
        this.f444951e = lVar;
        this.f444952f = f16;
        this.f444953g = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l lVar = this.f444951e;
        Bitmap bitmap = this.f444950d;
        if (bitmap == null) {
            if (lVar != null) {
                lVar.invoke(null);
                return;
            }
            return;
        }
        try {
            o65.d dVar = new o65.d();
            dVar.b(bitmap);
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            dVar.f316905b = width;
            dVar.f316906c = height;
            ra5.b bVarB = dVar.f316908e.f316957b.b();
            bVarB.d(this.f444952f);
            bVarB.e(5.0f);
            dVar.a(new b(this.f444953g, lVar));
        } catch (Exception e16) {
            m2.e("MicroMsg.LiveBitmapUtil", "fastblur failed: " + e16.getMessage(), null);
            x3.h(new c(lVar));
        }
    }
}
