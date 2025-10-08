package y83;

import android.view.ViewGroup;
import android.view.ViewParent;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f432877d;

    public d(m mVar) {
        this.f432877d = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = this.f432877d;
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
