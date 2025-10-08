package yf3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.plugin.account.ui.MMFBFriendUI;
import com.tencent.mm.pluginsdk.ui.preference.HelperHeaderPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.PreferenceCategory;
import ht4.x0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import vo4.a;

/* loaded from: classes7.dex */
public class l5 implements a, x0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f435716d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f435717e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.storage.d3 f435718f;

    /* renamed from: g, reason: collision with root package name */
    public final Map f435719g = new HashMap();

    public l5(Context context) {
        this.f435717e = context;
        ((com.tencent.mm.storage.q3) nt0.n8.b().s()).d0("facebookapp");
    }

    public static void a(Context context, boolean z16, com.tencent.mm.ui.r9 r9Var) {
        ((rd5.t0) rd5.t0.f344539d).j(new k5(tw4.e1.P(context, context.getString(R.string.f46545yv), context.getString(z16 ? R.string.iwq : R.string.iww), true, true, null), new j5(z16, r9Var)), 1500L);
    }

    @Override // vo4.a
    public boolean R(com.tencent.mm.ui.base.preference.r rVar, com.tencent.mm.storage.d3 d3Var, boolean z16, int i16) {
        nh5.a.g(null, rVar != null);
        nh5.a.g(null, d3Var != null);
        nh5.a.g(null, com.tencent.mm.storage.d3.J3(d3Var.h1()));
        nt0.n8.b().q().a(this);
        this.f435718f = d3Var;
        this.f435716d = rVar;
        com.tencent.mm.ui.base.preference.h0 h0Var = (com.tencent.mm.ui.base.preference.h0) rVar;
        h0Var.g(R.xml.f50365p);
        Preference preferenceH = h0Var.h("contact_info_header_helper");
        Map map = this.f435719g;
        if (preferenceH != null) {
            ((HashMap) map).put("contact_info_header_helper", preferenceH);
        }
        Preference preferenceH2 = h0Var.h("contact_info_facebookapp_listfriend");
        if (preferenceH2 != null) {
            ((HashMap) map).put("contact_info_facebookapp_listfriend", preferenceH2);
        }
        Preference preferenceH3 = h0Var.h("contact_info_facebookapp_account");
        if (preferenceH3 != null) {
            ((HashMap) map).put("contact_info_facebookapp_account", preferenceH3);
        }
        PreferenceCategory preferenceCategory = (PreferenceCategory) h0Var.h("contact_info_facebookapp_cat");
        if (preferenceCategory != null) {
            ((HashMap) map).put("contact_info_facebookapp_cat", preferenceCategory);
        }
        Preference preferenceH4 = h0Var.h("contact_info_facebookapp_addr");
        if (preferenceH4 != null) {
            ((HashMap) map).put("contact_info_facebookapp_addr", preferenceH4);
        }
        PreferenceCategory preferenceCategory2 = (PreferenceCategory) h0Var.h("contact_info_facebookapp_cat2");
        if (preferenceCategory2 != null) {
            ((HashMap) map).put("contact_info_facebookapp_cat2", preferenceCategory2);
        }
        Preference preferenceH5 = h0Var.h("contact_info_facebookapp_install");
        if (preferenceH5 != null) {
            ((HashMap) map).put("contact_info_facebookapp_install", preferenceH5);
        }
        Preference preferenceH6 = h0Var.h("contact_info_facebookapp_uninstall");
        if (preferenceH6 != null) {
            ((HashMap) map).put("contact_info_facebookapp_uninstall", preferenceH6);
        }
        d();
        return true;
    }

    @Override // vo4.a
    public boolean b(String str) {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if ((str == null ? "" : str).length() <= 0) {
            return false;
        }
        boolean zEquals = str.equals("contact_info_facebookapp_install");
        Context context = this.f435717e;
        if (zEquals) {
            a(context, true, null);
            return true;
        }
        if (str.equals("contact_info_facebookapp_uninstall")) {
            Context context2 = this.f435717e;
            tw4.e1.z(context2, context2.getString(R.string.iws), "", context.getString(R.string.f46324sl), context.getString(R.string.f46319sg), new i5(this), null);
            return true;
        }
        if (!str.equals("contact_info_facebookapp_listfriend")) {
            if (str.equals("contact_info_facebookapp_account")) {
                oq4.l.j(context, "account", ".ui.FacebookAuthUI", new Intent(), null);
                return true;
            }
            if (str.equals("contact_info_facebookapp_addr")) {
                oq4.l.j(context, "account", ".ui.FacebookAuthUI", new Intent(), null);
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactWidgetFacebookapp", "handleEvent : unExpected key = ".concat(str), null);
            return false;
        }
        Intent intent = new Intent(context, (Class<?>) MMFBFriendUI.class);
        Context context3 = this.f435717e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context3, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/ContactWidgetFacebookapp", "handleEvent", "(Ljava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context3.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context3, "com/tencent/mm/plugin/profile/ui/ContactWidgetFacebookapp", "handleEvent", "(Ljava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return true;
    }

    public final void d() {
        ((com.tencent.mm.ui.base.preference.h0) this.f435716d).t();
        HashMap map = (HashMap) this.f435719g;
        if (map.containsKey("contact_info_header_helper")) {
            HelperHeaderPreference helperHeaderPreference = (HelperHeaderPreference) map.get("contact_info_header_helper");
            ((com.tencent.mm.ui.base.preference.h0) this.f435716d).d(helperHeaderPreference, -1);
            helperHeaderPreference.T(this.f435718f.h1(), this.f435718f.k2(), this.f435717e.getString(R.string.bdg));
            helperHeaderPreference.V((nt0.w1.o() & 8192) == 0 ? 1 : 0);
        }
        if (map.containsKey("contact_info_facebookapp_cat")) {
            ((com.tencent.mm.ui.base.preference.h0) this.f435716d).d((Preference) map.get("contact_info_facebookapp_cat"), -1);
        }
        if (!((nt0.w1.o() & 8192) == 0)) {
            if (map.containsKey("contact_info_facebookapp_install")) {
                ((com.tencent.mm.ui.base.preference.h0) this.f435716d).d((Preference) map.get("contact_info_facebookapp_install"), -1);
                return;
            }
            return;
        }
        if (map.containsKey("contact_info_facebookapp_account")) {
            Preference preference = (Preference) map.get("contact_info_facebookapp_account");
            ((com.tencent.mm.ui.base.preference.h0) this.f435716d).d(preference, -1);
            if (nt0.w1.v()) {
                preference.O(R.string.f48771ij3);
            } else {
                preference.O(R.string.inp);
            }
        }
        if (nt0.w1.v() && map.containsKey("contact_info_facebookapp_addr")) {
            Preference preference2 = (Preference) map.get("contact_info_facebookapp_addr");
            ((com.tencent.mm.ui.base.preference.h0) this.f435716d).d(preference2, -1);
            preference2.P((String) nt0.n8.b().q().l(65826, null));
        }
        if (map.containsKey("contact_info_facebookapp_cat2")) {
            ((com.tencent.mm.ui.base.preference.h0) this.f435716d).d((Preference) map.get("contact_info_facebookapp_cat2"), -1);
        }
        if (map.containsKey("contact_info_facebookapp_uninstall")) {
            ((com.tencent.mm.ui.base.preference.h0) this.f435716d).d((Preference) map.get("contact_info_facebookapp_uninstall"), -1);
        }
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        int iO1 = com.tencent.mm.sdk.platformtools.x8.o1(obj, 0);
        if (y0Var != nt0.n8.b().q() || iO1 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactWidgetFacebookapp", "onNotifyChange error obj:%d stg:%s", Integer.valueOf(iO1), y0Var);
        } else if (iO1 == 40 || iO1 == 34 || iO1 == 65825) {
            d();
        }
    }

    @Override // vo4.a
    public void onActivityResult(int i16, int i17, Intent intent) {
    }

    @Override // vo4.a
    public boolean onDetach() {
        nt0.n8.b().q().e(this);
        ((f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).Ca();
        return true;
    }
}
