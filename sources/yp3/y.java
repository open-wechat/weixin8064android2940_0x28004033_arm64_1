package yp3;

import android.content.Context;
import wq4.cj0;

/* loaded from: classes14.dex */
public class y implements lp3.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f438405a;

    public y(z zVar) {
        this.f438405a = zVar;
    }

    @Override // lp3.u
    public void a(Context context, boolean z16, cj0 cj0Var) {
        z zVar = this.f438405a;
        if (cj0Var == null || !z16) {
            k0.l(zVar.f438406a);
            zVar.f438408c.a();
        } else {
            k0.m(zVar.f438406a);
            zVar.f438408c.onSuccess();
        }
    }
}
