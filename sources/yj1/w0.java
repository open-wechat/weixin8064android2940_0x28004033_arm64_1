package yj1;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes9.dex */
public final class w0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f437262d;

    public w0(z0 z0Var) {
        this.f437262d = z0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            zj1.k kVar = zj1.k.f445220a;
            z0 z0Var = this.f437262d;
            xj1.a aVar = z0Var.f437268J;
            kotlin.jvm.internal.o.d(aVar);
            String field_openid = aVar.field_openid;
            kotlin.jvm.internal.o.f(field_openid, "field_openid");
            xj1.a aVar2 = z0Var.f437268J;
            kotlin.jvm.internal.o.d(aVar2);
            kVar.a(field_openid, aVar2.field_identityType, false, new v0(z0Var));
        }
    }
}
