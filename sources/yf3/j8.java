package yf3;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class j8 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a9 f435663d;

    public j8(a9 a9Var) {
        this.f435663d = a9Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        a9 a9Var = this.f435663d;
        if (itemId == 1) {
            a9Var.f435374e.T();
        } else {
            if (itemId != 2) {
                return;
            }
            a9Var.f435374e.V();
        }
    }
}
