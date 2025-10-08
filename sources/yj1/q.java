package yj1;

import android.view.MenuItem;
import com.tencent.mm.plugin.brandservice.conversation.ui.BizFansBlackListUI;
import tw4.t4;
import wq4.zp3;

/* loaded from: classes3.dex */
public final class q implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zp3 f437240d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BizFansBlackListUI f437241e;

    public q(zp3 zp3Var, BizFansBlackListUI bizFansBlackListUI) {
        this.f437240d = zp3Var;
        this.f437241e = bizFansBlackListUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1001) {
            zj1.k kVar = zj1.k.f445220a;
            zp3 zp3Var = this.f437240d;
            String identity_name = zp3Var.f416310d.f395003h;
            kotlin.jvm.internal.o.f(identity_name, "identity_name");
            kVar.a(identity_name, zp3Var.f416310d.f395002g, true, new p(zp3Var, this.f437241e));
        }
    }
}
