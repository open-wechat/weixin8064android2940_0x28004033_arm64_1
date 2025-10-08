package zb2;

import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class d implements Runnable {

    /* renamed from: d */
    public static final d f443350d = new d();

    @Override // java.lang.Runnable
    public final void run() {
        a aVar;
        WeakReference weakReference = h.f443361h;
        if (weakReference == null || (aVar = (a) weakReference.get()) == null) {
            return;
        }
        aVar.onRandomMatchTimeout();
    }
}
