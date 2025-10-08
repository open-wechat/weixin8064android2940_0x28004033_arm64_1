package y83;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.view.ViewParent;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c93.d f432898d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f432899e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f432900f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m f432901g;

    public j(c93.d dVar, Bitmap bitmap, int i16, m mVar) {
        this.f432898d = dVar;
        this.f432899e = bitmap;
        this.f432900f = i16;
        this.f432901g = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c93.d dVar = this.f432898d;
        if (dVar != null) {
            dVar.c(this.f432899e, this.f432900f);
        }
        m mVar = this.f432901g;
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
