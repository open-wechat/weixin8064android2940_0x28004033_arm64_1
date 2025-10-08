package zi0;

import di5.l;

/* loaded from: classes3.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f444949d;

    public c(l lVar) {
        this.f444949d = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l lVar = this.f444949d;
        if (lVar != null) {
            lVar.invoke(null);
        }
    }
}
