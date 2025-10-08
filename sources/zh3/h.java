package zh3;

/* loaded from: classes13.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k f444898d;

    public h(k kVar) {
        this.f444898d = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar = this.f444898d;
        di5.p pVar = kVar.B;
        if (pVar != null) {
            pVar.invoke(kVar, Boolean.TRUE);
        }
    }
}
