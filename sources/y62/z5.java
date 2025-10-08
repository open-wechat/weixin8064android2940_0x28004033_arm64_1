package y62;

import android.view.MenuItem;
import wq4.rx3;

/* loaded from: classes3.dex */
public final class z5 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j7 f432307d;

    public z5(j7 j7Var) {
        this.f432307d = j7Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        j7 j7Var = this.f432307d;
        if (itemId == j7Var.f430991x0) {
            StringBuilder sb6 = new StringBuilder("[cancelTaskManual] taskId:");
            rx3 rx3Var = j7Var.f430980s;
            sb6.append(rx3Var != null ? rx3Var.getString(5) : null);
            com.tencent.mm.sdk.platformtools.m2.j(j7Var.f430970m, sb6.toString(), null);
            if (md2.k4.f304092a.C1(j7Var.getStore().getLiveRoomData())) {
                ld2.u.p(j7Var, null, null, new d6(j7Var, null), 3, null);
            }
        }
    }
}
