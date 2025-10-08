package yp3;

import android.content.Context;
import wq4.cj0;

/* loaded from: classes14.dex */
public class v implements lp3.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f438399a;

    public v(w wVar) {
        this.f438399a = wVar;
    }

    @Override // lp3.u
    public void a(Context context, boolean z16, cj0 cj0Var) {
        w wVar = this.f438399a;
        if (cj0Var == null || !z16) {
            k0.l(wVar.f438400a);
            wVar.f438403d.a();
        } else {
            k0.m(wVar.f438400a);
            wVar.f438403d.onSuccess();
        }
    }
}
