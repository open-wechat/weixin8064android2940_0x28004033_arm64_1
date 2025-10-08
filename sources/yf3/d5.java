package yf3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.MultiButtonPreference;
import com.tencent.mm.plugin.profile.ui.NormalProfileHeaderPreference;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.preference.KeyValuePreference;
import vo4.a;

/* loaded from: classes7.dex */
public class d5 implements a {

    /* renamed from: d, reason: collision with root package name */
    public final Context f435480d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.storage.d3 f435481e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f435482f;

    /* renamed from: g, reason: collision with root package name */
    public tf3.a0 f435483g;

    public d5(Context context) {
        this.f435480d = context;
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
        this.f435481e = d3Var;
        Context context = this.f435480d;
        MMActivity mMActivity = (MMActivity) context;
        mMActivity.getIntent().putExtra("Contact_Scene", 25);
        if (this.f435483g == null) {
            this.f435483g = new tf3.a0(mMActivity, d3Var);
        }
        onDetach();
        this.f435482f = rVar;
        com.tencent.mm.ui.base.preference.h0 h0Var = (com.tencent.mm.ui.base.preference.h0) rVar;
        h0Var.t();
        h0Var.g(R.xml.f50363n);
        NormalProfileHeaderPreference normalProfileHeaderPreference = (NormalProfileHeaderPreference) h0Var.h("contact_info_header_normal");
        if (normalProfileHeaderPreference != null) {
            normalProfileHeaderPreference.Q = h0Var;
            normalProfileHeaderPreference.M = ((Activity) normalProfileHeaderPreference.P).getIntent().getStringExtra("Contact_RoomNickname");
            normalProfileHeaderPreference.L = d3Var;
            normalProfileHeaderPreference.N = 25;
            normalProfileHeaderPreference.K = true;
            normalProfileHeaderPreference.S = null;
        }
        KeyValuePreference keyValuePreference = (KeyValuePreference) h0Var.h("contact_info_signature");
        String str = d3Var.V;
        if (str == null || str.trim().equals("")) {
            h0Var.v(keyValuePreference);
        } else if (keyValuePreference != null) {
            keyValuePreference.N = false;
            keyValuePreference.S(context.getString(R.string.bhc));
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String str2 = d3Var.V;
            ((w90.e) xVar).getClass();
            keyValuePreference.P(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str2));
            keyValuePreference.W(false);
            keyValuePreference.M(8);
        }
        MultiButtonPreference multiButtonPreference = (MultiButtonPreference) h0Var.h("contact_profile_multi_button");
        String string = context.getString(R.string.ak6);
        c5 c5Var = new c5(this);
        multiButtonPreference.K = string;
        multiButtonPreference.M = c5Var;
        return true;
    }

    @Override // vo4.a
    public boolean b(String str) {
        if (!str.equals("contact_profile_say_hi")) {
            return true;
        }
        Intent intent = new Intent();
        intent.putExtra("Contact_User", this.f435481e.h1());
        intent.putExtra("Contact_Scene", 25);
        intent.putExtra("AntispamTicket", this.f435481e.f248426y1);
        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.w(intent, this.f435480d);
        return true;
    }

    @Override // vo4.a
    public void onActivityResult(int i16, int i17, Intent intent) {
    }

    @Override // vo4.a
    public boolean onDetach() {
        com.tencent.mm.ui.base.preference.r rVar = this.f435482f;
        if (rVar == null) {
            return true;
        }
        NormalProfileHeaderPreference normalProfileHeaderPreference = (NormalProfileHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) rVar).h("contact_info_header_normal");
        if (normalProfileHeaderPreference != null) {
            normalProfileHeaderPreference.Z();
        }
        tf3.a0 a0Var = this.f435483g;
        if (a0Var != null) {
            ((ti1.n) ((op4.g) rg0.j1.s(op4.g.class))).c(a0Var);
        }
        return true;
    }
}
