package zc;

/* loaded from: classes6.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f443413d;

    public l(m mVar) {
        this.f443413d = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f443413d;
        v vVar = mVar.f443419g.f443459d;
        k kVar = mVar.f443418f;
        boolean zContains = vVar.contains(kVar);
        w wVar = mVar.f443419g;
        if (!zContains) {
            wVar.f443459d.push(kVar);
        }
        if (wVar.f443463h != null) {
            return;
        }
        wVar.f443458c.postDelayed(new s(wVar), 200L);
    }
}
