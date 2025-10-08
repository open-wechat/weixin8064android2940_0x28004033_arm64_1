package yf3;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes7.dex */
public class o8 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a9 f435803d;

    public o8(a9 a9Var) {
        this.f435803d = a9Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f435803d.f435374e.C1, 1, false);
        i1Var.f198469q = new e8(this);
        i1Var.f198461i = new f8(this);
        i1Var.u();
        return true;
    }
}
