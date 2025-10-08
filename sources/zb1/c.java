package zb1;

import android.graphics.Bitmap;

/* loaded from: classes14.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f443346d;

    /* renamed from: e */
    public final /* synthetic */ d f443347e;

    public c(d dVar, Bitmap bitmap) {
        this.f443347e = dVar;
        this.f443346d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        d dVar = this.f443347e;
        boolean z16 = dVar.f443348a;
        Bitmap bitmap = this.f443346d;
        if (z16) {
            dVar.f443349b.f83663n.setImageBitmap(bitmap);
            dVar.f443349b.f83658f.setImageBitmap(bitmap);
        } else {
            dVar.f443349b.f83663n.setImageBitmap(bitmap);
            dVar.f443349b.f83658f.setImageBitmap(bitmap);
        }
    }
}
