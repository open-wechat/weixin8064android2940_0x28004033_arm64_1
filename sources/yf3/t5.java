package yf3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.plugin.account.bind.ui.BindLinkedInUI;
import com.tencent.mm.plugin.profile.ui.HelperHeaderPreference;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import ht4.x0;
import java.util.ArrayList;
import java.util.Collections;
import vo4.a;

/* loaded from: classes7.dex */
public class t5 implements a, x0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f435957d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f435958e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.storage.d3 f435959f;

    /* renamed from: g, reason: collision with root package name */
    public final n7 f435960g;

    public t5(Context context) {
        this.f435958e = context;
        this.f435960g = new p7(context);
    }

    public static void a(Context context, boolean z16, com.tencent.mm.ui.r9 r9Var) {
        new com.tencent.mm.sdk.platformtools.e4(new s5(tw4.e1.P(context, context.getString(R.string.f46545yv), context.getString(z16 ? R.string.iwq : R.string.iww), true, true, null), z16, r9Var), false).c(1500L, 1500L);
    }

    @Override // vo4.a
    public boolean R(com.tencent.mm.ui.base.preference.r rVar, com.tencent.mm.storage.d3 d3Var, boolean z16, int i16) {
        boolean z17 = false;
        nh5.a.g(null, rVar != null);
        nh5.a.g(null, d3Var != null);
        String strH1 = d3Var.h1();
        if (strH1 != null && strH1.equalsIgnoreCase("linkedinplugin")) {
            z17 = true;
        }
        nh5.a.g(null, z17);
        nt0.n8.b().q().a(this);
        this.f435959f = d3Var;
        this.f435957d = rVar;
        d();
        return true;
    }

    @Override // vo4.a
    public boolean b(String str) {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if ((str == null ? "" : str).length() <= 0) {
            return false;
        }
        boolean zEquals = str.equals("contact_info_linkedin_install");
        Context context = this.f435958e;
        if (zEquals) {
            a(context, true, null);
            return true;
        }
        if (str.equals("contact_info_linkedin_uninstall")) {
            Context context2 = this.f435958e;
            tw4.e1.z(context2, context2.getString(R.string.iws), "", context.getString(R.string.f46324sl), context.getString(R.string.f46319sg), new r5(this), null);
            return true;
        }
        if (str.equals("contact_info_linkedin_account")) {
            Intent intent = new Intent(context, (Class<?>) BindLinkedInUI.class);
            Activity activity = (Activity) context;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(1);
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/ContactWidgetLinkedIn", "handleEvent", "(Ljava/lang/String;)Z", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactWidgetLinkedIn", "handleEvent : unExpected key = ".concat(str), null);
        return false;
    }

    public final void d() {
        boolean z16 = (nt0.w1.o() & TPMediaCodecProfileLevel.HEVCMainTierLevel62) == 0;
        ((com.tencent.mm.ui.base.preference.h0) this.f435957d).t();
        ((com.tencent.mm.ui.base.preference.h0) this.f435957d).g(R.xml.f50369t);
        ((HelperHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) this.f435957d).h("contact_info_header_helper")).V(this.f435959f, this.f435960g);
        if (z16) {
            ((com.tencent.mm.ui.base.preference.h0) this.f435957d).m("contact_info_linkedin_account", false);
            ((com.tencent.mm.ui.base.preference.h0) this.f435957d).w("contact_info_linkedin_install");
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f435957d).m("contact_info_linkedin_account", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f435957d).w("contact_info_linkedin_uninstall");
        }
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        if (!(obj instanceof Integer)) {
            boolean z16 = obj instanceof String;
            return;
        }
        int iIntValue = ((Integer) obj).intValue();
        if (iIntValue == 40 || iIntValue == 34) {
            d();
        }
    }

    @Override // vo4.a
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 1 && i17 == -1) {
            d();
        }
    }

    @Override // vo4.a
    public boolean onDetach() {
        n7 n7Var;
        nt0.n8.b().q().e(this);
        HelperHeaderPreference helperHeaderPreference = (HelperHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) this.f435957d).h("contact_info_header_helper");
        if (helperHeaderPreference != null && (n7Var = helperHeaderPreference.Q) != null) {
            n7Var.onDetach();
        }
        ((f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).Ca();
        return true;
    }
}
