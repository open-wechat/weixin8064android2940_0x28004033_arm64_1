package y83;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f432894d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c93.d f432895e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f432896f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f432897g;

    public i(m mVar, c93.d dVar, Bitmap bitmap, int i16) {
        this.f432894d = mVar;
        this.f432895e = dVar;
        this.f432896f = bitmap;
        this.f432897g = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f432894d.e();
        c93.d dVar = this.f432895e;
        if (dVar != null) {
            dVar.e(this.f432896f, false, this.f432897g);
        }
    }
}
