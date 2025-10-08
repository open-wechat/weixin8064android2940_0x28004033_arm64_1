package zc;

import android.app.Activity;

/* loaded from: classes6.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f443439d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f443440e;

    public q(w wVar, k kVar) {
        this.f443440e = wVar;
        this.f443439d = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        w wVar = this.f443440e;
        if (((Activity) wVar.f443457b).isFinishing()) {
            return;
        }
        k kVar = wVar.f443459d.size() == 0 ? null : (k) wVar.f443459d.pop();
        if (kVar != null) {
            wVar.j(kVar);
        }
        v vVar = wVar.f443459d;
        k kVar2 = this.f443439d;
        vVar.push(kVar2);
        wVar.f443458c.addView(((u0) kVar2).f443450h);
        kVar2.h();
    }
}
