package y83;

import android.view.ViewGroup;
import android.view.ViewParent;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f432878d;

    public e(m mVar) {
        this.f432878d = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = this.f432878d;
        c93.d dVar = mVar.f432912e;
        if (dVar != null) {
            w83.e eVar = mVar.f432911d;
            dVar.c(eVar != null ? eVar.getContentBitmap() : null, 3);
        }
        w83.e eVar2 = mVar.f432911d;
        if (eVar2 != null) {
            if ((eVar2 != null ? eVar2.getParent() : null) != null) {
                w83.e eVar3 = mVar.f432911d;
                ViewParent parent = eVar3 != null ? eVar3.getParent() : null;
                o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent).removeView(mVar.f432911d);
            }
        }
    }
}
