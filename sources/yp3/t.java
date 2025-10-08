package yp3;

import android.content.Context;
import wq4.cj0;

/* loaded from: classes14.dex */
public class t implements lp3.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f438392a;

    public t(u uVar) {
        this.f438392a = uVar;
    }

    @Override // lp3.u
    public void a(Context context, boolean z16, cj0 cj0Var) {
        u uVar = this.f438392a;
        if (cj0Var != null && z16) {
            k0.m(uVar.f438393a);
            uVar.f438397e.onSuccess();
        } else {
            k0.l(uVar.f438393a);
            j0 j0Var = uVar.f438396d;
            j0Var.b(j0Var.a());
        }
    }
}
