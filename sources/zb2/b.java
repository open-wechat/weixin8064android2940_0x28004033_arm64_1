package zb2;

import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class b implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        a aVar;
        WeakReference weakReference = h.f443361h;
        if (weakReference == null || (aVar = (a) weakReference.get()) == null) {
            return;
        }
        aVar.onApplyBattleTimeout();
    }
}
