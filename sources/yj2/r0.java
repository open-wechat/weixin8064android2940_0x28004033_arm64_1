package yj2;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import g32.i4;
import pp2.b5;
import tw4.t4;
import wq4.ku1;
import wq4.ou1;
import wq4.qh1;
import wq4.rh1;

/* loaded from: classes.dex */
public final class r0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ou1 f437356d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f437357e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ tb2.e f437358f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f437359g;

    public r0(ou1 ou1Var, di5.l lVar, tb2.e eVar, Context context) {
        this.f437356d = ou1Var;
        this.f437357e = lVar;
        this.f437358f = eVar;
        this.f437359g = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        ou1 ou1Var = this.f437356d;
        if (itemId != 1) {
            StringBuilder sb6 = new StringBuilder("select msg:");
            ku1 ku1Var = (ku1) ou1Var.getCustom(0);
            sb6.append(ku1Var != null ? ku1Var.getString(0) : null);
            sb6.append('-');
            ku1 ku1Var2 = (ku1) ou1Var.getCustom(0);
            sb6.append(ku1Var2 != null ? ku1Var2.getString(2) : null);
            sb6.append(",but do nothing!");
            m2.j("ReplayBulletPopupHelper", sb6.toString(), null);
            return;
        }
        StringBuilder sb7 = new StringBuilder("complain msg:");
        ku1 ku1Var3 = (ku1) ou1Var.getCustom(0);
        sb7.append(ku1Var3 != null ? ku1Var3.getString(0) : null);
        sb7.append('-');
        ku1 ku1Var4 = (ku1) ou1Var.getCustom(0);
        sb7.append(ku1Var4 != null ? ku1Var4.getString(2) : null);
        m2.j("ReplayBulletPopupHelper", sb7.toString(), null);
        qh1 qh1Var = new qh1();
        qh1Var.set(1, i4.f235504a.a(10297));
        tb2.e eVar = this.f437358f;
        qh1Var.set(2, Long.valueOf(((dk2.j) eVar.a(dk2.j.class)).D3()));
        qh1Var.set(3, Long.valueOf(((dk2.j) eVar.a(dk2.j.class)).B3()));
        qh1Var.set(4, ou1Var.getString(1));
        ku1 ku1Var5 = (ku1) ou1Var.getCustom(0);
        qh1Var.set(5, Long.valueOf(ku1Var5 != null ? ku1Var5.getLong(5) : 0L));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 10297;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivecomplainreplaymsg";
        lVar.f66574a = qh1Var;
        lVar.f66575b = new rh1();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVarAa = ((q42.e) ((b5) bv4.n0.c(b5.class))).aa();
        iVarAa.k(oVarA);
        qp2.j jVar = (qp2.j) iVarAa;
        qp2.j.r(jVar, this.f437359g, null, 0L, 6, null);
        ma5.g gVarJ = jVar.j();
        if (gVarJ != null) {
            Context context = this.f437359g;
            gVarJ.K(new q0(context));
            if (context instanceof MMActivity) {
                gVarJ.m((c65.b) context);
            }
        }
        this.f437357e.invoke(Integer.valueOf(menuItem.getItemId()));
    }
}
