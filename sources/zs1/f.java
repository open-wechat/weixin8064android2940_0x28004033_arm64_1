package zs1;

import android.app.ProgressDialog;
import android.content.Context;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.x3;
import lv0.b0;
import nt0.g9;
import nt0.w1;
import r53.i3;
import rg0.j1;
import s53.h0;
import wq4.rw4;

/* loaded from: classes7.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f447291d;

    /* renamed from: e */
    public final /* synthetic */ ProgressDialog f447292e;

    /* renamed from: f */
    public final /* synthetic */ Context f447293f;

    /* renamed from: g */
    public final /* synthetic */ g f447294g;

    public f(g gVar, boolean z16, ProgressDialog progressDialog, Context context) {
        this.f447294g = gVar;
        this.f447291d = z16;
        this.f447292e = progressDialog;
        this.f447293f = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f447294g.getClass();
        int iO = w1.o();
        boolean z16 = this.f447291d;
        j1.u().d().w(34, Integer.valueOf(z16 ? iO & (-134217729) : iO | 134217728));
        rw4 rw4Var = new rw4();
        rw4Var.f409365d = 134217728;
        rw4Var.f409366e = !z16 ? 1 : 0;
        ((b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new h0(39, rw4Var));
        if (!z16) {
            g9.k("downloaderapp");
            ((u1) ((i3) j1.s(i3.class))).ga().k("downloaderapp");
        }
        x3.i(new e(this), 1000L);
    }
}
