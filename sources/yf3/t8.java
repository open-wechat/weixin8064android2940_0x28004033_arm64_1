package yf3;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes7.dex */
public class t8 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f435964d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f435965e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a9 f435966f;

    public t8(a9 a9Var, boolean z16, boolean z17) {
        this.f435966f = a9Var;
        this.f435964d = z16;
        this.f435965e = z17;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f435966f.f435374e.C1, 1, false);
        i1Var.f198469q = new r8(this);
        i1Var.f198461i = new s8(this);
        i1Var.u();
        return true;
    }
}
