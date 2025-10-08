package zb2;

import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public String f443353d;

    @Override // java.lang.Runnable
    public void run() {
        a aVar;
        WeakReference weakReference = h.f443361h;
        if (weakReference == null || (aVar = (a) weakReference.get()) == null) {
            return;
        }
        aVar.onApplyMicNewPkTimeout(this.f443353d);
    }
}
