package yf3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.preference.HelperHeaderPreference;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import ht4.x0;
import java.util.ArrayList;
import java.util.Collections;
import vo4.a;

/* loaded from: classes.dex */
public class s6 implements a, x0 {

    /* renamed from: d */
    public final Context f435932d;

    /* renamed from: e */
    public com.tencent.mm.ui.base.preference.r f435933e;

    /* renamed from: f */
    public com.tencent.mm.storage.d3 f435934f;

    /* renamed from: g */
    public boolean f435935g;

    public s6(Context context) {
        this.f435932d = context;
    }

    @Override // vo4.a
    public boolean R(com.tencent.mm.ui.base.preference.r rVar, com.tencent.mm.storage.d3 d3Var, boolean z16, int i16) {
        nt0.n8.b().q().a(this);
        this.f435933e = rVar;
        this.f435934f = d3Var;
        ((com.tencent.mm.ui.base.preference.h0) rVar).g(R.xml.y);
        d();
        return true;
    }

    public final void a(Context context, boolean z16) {
        rg0.j1.e().j(new r6(this, z16, tw4.e1.P(context, context.getString(R.string.yv), context.getString(z16 ? R.string.iwq : R.string.iww), true, true, null)));
    }

    @Override // vo4.a
    public boolean b(String str) {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if ((str == null ? "" : str).length() <= 0) {
            return false;
        }
        boolean zEquals = "contact_info_go_to_sync".equals(str);
        Context context = this.f435932d;
        if (zEquals) {
            if (com.tencent.mm.pluginsdk.model.app.k1.f(context, "com.tencent.qqpim")) {
                Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.tencent.qqpim");
                launchIntentForPackage.addFlags(268435456);
                Context context2 = this.f435932d;
                ArrayList arrayList = new ArrayList();
                arrayList.add(launchIntentForPackage);
                Collections.reverse(arrayList);
                ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/ContactWidgetQQSync", "goToSync", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context2.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context2, "com/tencent/mm/plugin/profile/ui/ContactWidgetQQSync", "goToSync", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else {
                tw4.e1.j(this.f435932d, R.string.bg5, R.string.yv, R.string.t8, R.string.sg, new p6(this), null);
            }
            return true;
        }
        if ("contact_info_remind_me_syncing".equals(str)) {
            CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f435933e).h("contact_info_remind_me_syncing");
            nt0.n8.b().q().w(65792, Boolean.valueOf(checkBoxPreference.V()));
            nt0.ub.b(6, checkBoxPreference.V() ? "1" : "2");
            return true;
        }
        if (str.equals("contact_info_qqsync_install")) {
            a(context, true);
            return true;
        }
        if (!str.equals("contact_info_qqsync_uninstall")) {
            return false;
        }
        Context context3 = this.f435932d;
        tw4.e1.z(context3, context3.getString(R.string.iws), "", context.getString(R.string.sl), context.getString(R.string.sg), new o6(this), null);
        return true;
    }

    public final void d() {
        this.f435935g = (nt0.w1.o() & 128) == 0;
        HelperHeaderPreference helperHeaderPreference = (HelperHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) this.f435933e).h("contact_info_header_helper");
        helperHeaderPreference.T(this.f435934f.h1(), this.f435934f.l2(), this.f435932d.getString(R.string.bg6));
        helperHeaderPreference.V(this.f435935g ? 1 : 0);
        ((com.tencent.mm.ui.base.preference.h0) this.f435933e).m("contact_info_go_to_sync", !this.f435935g);
        ((com.tencent.mm.ui.base.preference.h0) this.f435933e).m("contact_info_remind_me_syncing_tip", !this.f435935g);
        ((com.tencent.mm.ui.base.preference.h0) this.f435933e).m("contact_info_qqsync_install", this.f435935g);
        ((com.tencent.mm.ui.base.preference.h0) this.f435933e).m("contact_info_qqsync_uninstall", true ^ this.f435935g);
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        if (this.f435935g != ((nt0.w1.o() & 128) == 0)) {
            d();
        }
    }

    @Override // vo4.a
    public void onActivityResult(int i16, int i17, Intent intent) {
    }

    @Override // vo4.a
    public boolean onDetach() {
        nt0.n8.b().q().e(this);
        return true;
    }
}
