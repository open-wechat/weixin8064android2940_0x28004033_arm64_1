package y92;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes3.dex */
public final class n1 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ r1 f433121d;

    public n1(r1 r1Var) {
        this.f433121d = r1Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        int itemId = menuItem.getItemId();
        r1 r1Var = this.f433121d;
        if (itemId == 1) {
            ((f1) ((oh5.n) r1Var.f433177g).getValue()).y(r1Var.f433174d, r1Var.f433175e);
        } else {
            if (itemId != 2) {
                return;
            }
            ((ya2.b) ((oh5.n) r1Var.f433178h).getValue()).u();
        }
    }
}
