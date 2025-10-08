package yf3;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.preference.HelperHeaderPreference;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;

/* loaded from: classes7.dex */
public final class n6 implements vo4.b {

    /* renamed from: d, reason: collision with root package name */
    public final Activity f435767d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.storage.d3 f435768e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f435769f;

    /* renamed from: g, reason: collision with root package name */
    public CheckBoxPreference f435770g;

    /* renamed from: h, reason: collision with root package name */
    public CheckBoxPreference f435771h;

    public n6(Activity context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f435767d = context;
    }

    @Override // vo4.a
    public boolean R(com.tencent.mm.ui.base.preference.r rVar, com.tencent.mm.storage.d3 d3Var, boolean z16, int i16) {
        vf3.c.f381390f.c();
        this.f435768e = d3Var;
        this.f435769f = rVar;
        StringBuilder sb6 = new StringBuilder("onAttach: contact=");
        Object obj = d3Var;
        if (d3Var == null) {
            obj = "?";
        }
        sb6.append(obj);
        sb6.append(", readonly=");
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetQQAssistant", sb6.toString(), null);
        if (rVar != null) {
            ((com.tencent.mm.ui.base.preference.h0) rVar).g(R.xml.f50373da);
        }
        this.f435770g = (CheckBoxPreference) (rVar != null ? ((com.tencent.mm.ui.base.preference.h0) rVar).h("contact_info_qqassistant_top") : null);
        this.f435771h = (CheckBoxPreference) (rVar != null ? ((com.tencent.mm.ui.base.preference.h0) rVar).h("contact_info_qqassistant_not_disturb") : null);
        a();
        return true;
    }

    public final void a() {
        com.tencent.mm.ui.base.preference.r rVar = this.f435769f;
        HelperHeaderPreference helperHeaderPreference = (HelperHeaderPreference) (rVar != null ? ((com.tencent.mm.ui.base.preference.h0) rVar).h("contact_info_header_helper") : null);
        if (helperHeaderPreference != null) {
            com.tencent.mm.storage.d3 d3Var = this.f435768e;
            String strH1 = d3Var != null ? d3Var.h1() : null;
            if (strH1 == null) {
                strH1 = "?";
            }
            com.tencent.mm.storage.d3 d3Var2 = this.f435768e;
            String strL2 = d3Var2 != null ? d3Var2.l2() : null;
            if (strL2 == null) {
                strL2 = "?";
            }
            helperHeaderPreference.T(strH1, strL2, this.f435767d.getString(R.string.n_e));
        }
        com.tencent.mm.storage.d3 d3Var3 = this.f435768e;
        boolean z16 = d3Var3 != null && d3Var3.u2();
        StringBuilder sb6 = new StringBuilder("updateProfile: username=");
        com.tencent.mm.storage.d3 d3Var4 = this.f435768e;
        String strH12 = d3Var4 != null ? d3Var4.h1() : null;
        if (strH12 == null) {
            strH12 = "?";
        }
        sb6.append(strH12);
        sb6.append(" Display=");
        com.tencent.mm.storage.d3 d3Var5 = this.f435768e;
        String strL22 = d3Var5 != null ? d3Var5.l2() : null;
        sb6.append(strL22 != null ? strL22 : "?");
        sb6.append(" enable=");
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetQQAssistant", sb6.toString(), null);
        if (!z16) {
            if (helperHeaderPreference != null) {
                helperHeaderPreference.V(0);
            }
            com.tencent.mm.ui.base.preference.r rVar2 = this.f435769f;
            if (rVar2 != null) {
                ((com.tencent.mm.ui.base.preference.h0) rVar2).m("contact_info_qqassistant_view_msg", true);
            }
            com.tencent.mm.ui.base.preference.r rVar3 = this.f435769f;
            if (rVar3 != null) {
                ((com.tencent.mm.ui.base.preference.h0) rVar3).m("contact_info_qqassistant_top", true);
            }
            com.tencent.mm.ui.base.preference.r rVar4 = this.f435769f;
            if (rVar4 != null) {
                ((com.tencent.mm.ui.base.preference.h0) rVar4).m("contact_info_qqassistant_not_disturb", true);
            }
            com.tencent.mm.ui.base.preference.r rVar5 = this.f435769f;
            if (rVar5 != null) {
                ((com.tencent.mm.ui.base.preference.h0) rVar5).m("contact_info_clear_data", true);
            }
            com.tencent.mm.ui.base.preference.r rVar6 = this.f435769f;
            if (rVar6 != null) {
                ((com.tencent.mm.ui.base.preference.h0) rVar6).m("contact_info_qqassistant_install", false);
            }
            com.tencent.mm.ui.base.preference.r rVar7 = this.f435769f;
            if (rVar7 != null) {
                ((com.tencent.mm.ui.base.preference.h0) rVar7).m("contact_info_qqassistant_uninstall", true);
                return;
            }
            return;
        }
        if (helperHeaderPreference != null) {
            helperHeaderPreference.V(1);
        }
        com.tencent.mm.ui.base.preference.r rVar8 = this.f435769f;
        if (rVar8 != null) {
            ((com.tencent.mm.ui.base.preference.h0) rVar8).m("contact_info_qqassistant_view_msg", false);
        }
        com.tencent.mm.ui.base.preference.r rVar9 = this.f435769f;
        if (rVar9 != null) {
            ((com.tencent.mm.ui.base.preference.h0) rVar9).m("contact_info_qqassistant_top", false);
        }
        com.tencent.mm.ui.base.preference.r rVar10 = this.f435769f;
        if (rVar10 != null) {
            ((com.tencent.mm.ui.base.preference.h0) rVar10).m("contact_info_qqassistant_not_disturb", false);
        }
        com.tencent.mm.ui.base.preference.r rVar11 = this.f435769f;
        if (rVar11 != null) {
            ((com.tencent.mm.ui.base.preference.h0) rVar11).m("contact_info_clear_data", false);
        }
        com.tencent.mm.ui.base.preference.r rVar12 = this.f435769f;
        if (rVar12 != null) {
            ((com.tencent.mm.ui.base.preference.h0) rVar12).m("contact_info_qqassistant_install", true);
        }
        com.tencent.mm.ui.base.preference.r rVar13 = this.f435769f;
        if (rVar13 != null) {
            ((com.tencent.mm.ui.base.preference.h0) rVar13).m("contact_info_qqassistant_uninstall", false);
        }
        com.tencent.mm.storage.o7 o7VarS = nt0.n8.b().s();
        com.tencent.mm.storage.d3 d3Var6 = this.f435768e;
        String strH13 = d3Var6 != null ? d3Var6.h1() : null;
        if (strH13 == null) {
            strH13 = "";
        }
        if (((com.tencent.mm.storage.q3) o7VarS).M(strH13)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetQQAssistant", "updateProfile: is placed top", null);
            CheckBoxPreference checkBoxPreference = this.f435770g;
            if (checkBoxPreference != null) {
                checkBoxPreference.W(true);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetQQAssistant", "updateProfile: is not placed top", null);
            CheckBoxPreference checkBoxPreference2 = this.f435770g;
            if (checkBoxPreference2 != null) {
                checkBoxPreference2.W(false);
            }
        }
        if (nt0.b2.N(this.f435768e)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetQQAssistant", "updateProfile: is muted", null);
            CheckBoxPreference checkBoxPreference3 = this.f435771h;
            if (checkBoxPreference3 == null) {
                return;
            }
            checkBoxPreference3.W(true);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetQQAssistant", "updateProfile: is not muted", null);
        CheckBoxPreference checkBoxPreference4 = this.f435771h;
        if (checkBoxPreference4 == null) {
            return;
        }
        checkBoxPreference4.W(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0180  */
    @Override // vo4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(java.lang.String r29) throws java.lang.IllegalAccessException, java.security.NoSuchAlgorithmException, java.lang.InstantiationException {
        /*
            Method dump skipped, instructions count: 428
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yf3.n6.b(java.lang.String):boolean");
    }

    @Override // vo4.a
    public void onActivityResult(int i16, int i17, Intent intent) {
    }

    @Override // vo4.b
    public boolean onBackPress() {
        Activity activity = this.f435767d;
        if (activity.getIntent().getBooleanExtra("Contact_NeedBackToLauncherUI", false)) {
            Intent intent = new Intent();
            intent.addFlags(268435456);
            oq4.l.u(activity, ".ui.transmit.TaskRedirectUI", intent, null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetQQAssistant", "back to LauncherUI", null);
        }
        return false;
    }

    @Override // vo4.b
    public boolean onCreate() {
        return false;
    }

    @Override // vo4.b
    public boolean onDestroy() {
        return false;
    }

    @Override // vo4.a
    public boolean onDetach() {
        return true;
    }

    @Override // vo4.b
    public void onPause() {
    }

    @Override // vo4.b
    public void onResume() {
    }
}
