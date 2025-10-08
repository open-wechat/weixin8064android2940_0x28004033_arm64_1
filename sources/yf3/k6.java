package yf3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.HelperHeaderPreference;
import ht4.x0;
import vo4.a;

/* loaded from: classes7.dex */
public abstract class k6 implements a, x0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f435693d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.storage.d3 f435694e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f435695f;

    /* renamed from: g, reason: collision with root package name */
    public final n7 f435696g;

    public k6(Context context, n7 n7Var) {
        this.f435693d = context;
        this.f435696g = n7Var;
    }

    @Override // vo4.a
    public boolean R(com.tencent.mm.ui.base.preference.r rVar, com.tencent.mm.storage.d3 d3Var, boolean z16, int i16) {
        nh5.a.g(null, d3Var != null);
        String strH1 = d3Var.h1();
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (strH1 == null) {
            strH1 = "";
        }
        nh5.a.g(null, strH1.length() > 0);
        nh5.a.g(null, rVar != null);
        nt0.n8.b().q().a(this);
        this.f435694e = d3Var;
        this.f435695f = rVar;
        d();
        return true;
    }

    public abstract void a(boolean z16);

    public void d() {
        ((com.tencent.mm.ui.base.preference.h0) this.f435695f).t();
        ((com.tencent.mm.ui.base.preference.h0) this.f435695f).g(R.xml.f50366q);
        boolean z16 = (nt0.w1.o() & 32768) == 0;
        HelperHeaderPreference helperHeaderPreference = (HelperHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) this.f435695f).h("contact_info_header_helper");
        if (helperHeaderPreference != null) {
            helperHeaderPreference.V(this.f435694e, this.f435696g);
        }
        if (z16) {
            ((com.tencent.mm.ui.base.preference.h0) this.f435695f).w("contact_info_plugin_install");
            return;
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f435695f).w("contact_info_plugin_view");
        ((com.tencent.mm.ui.base.preference.h0) this.f435695f).w("contact_info_plugin_clear_data");
        ((com.tencent.mm.ui.base.preference.h0) this.f435695f).w("contact_info_plugin_uninstall");
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        int iO1 = com.tencent.mm.sdk.platformtools.x8.o1(obj, 0);
        if (y0Var != nt0.n8.b().q() || iO1 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactWidgetPlugin", "onNotifyChange error obj:%d stg:%s", Integer.valueOf(iO1), y0Var);
        } else if (iO1 == 40 || iO1 == 34 || iO1 == 7) {
            d();
        }
    }

    @Override // vo4.a
    public void onActivityResult(int i16, int i17, Intent intent) {
    }

    @Override // vo4.a
    public boolean onDetach() {
        n7 n7Var;
        nt0.n8.b().q().e(this);
        HelperHeaderPreference helperHeaderPreference = (HelperHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) this.f435695f).h("contact_info_header_helper");
        if (helperHeaderPreference == null || (n7Var = helperHeaderPreference.Q) == null) {
            return true;
        }
        n7Var.onDetach();
        return true;
    }
}
