package y83;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.view.ViewParent;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f432873d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f432874e;

    public b(m mVar, Bitmap bitmap) {
        this.f432873d = mVar;
        this.f432874e = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = this.f432873d;
        c93.d dVar = mVar.f432912e;
        if (dVar != null) {
            dVar.c(this.f432874e, 3);
        }
        w83.e eVar = mVar.f432911d;
        if (eVar != null) {
            if ((eVar != null ? eVar.getParent() : null) != null) {
                w83.e eVar2 = mVar.f432911d;
                ViewParent parent = eVar2 != null ? eVar2.getParent() : null;
                o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent).removeView(mVar.f432911d);
            }
        }
    }
}
