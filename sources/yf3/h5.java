package yf3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.plugin.profile.ui.HelperHeaderPreference;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import vo4.a;

/* loaded from: classes7.dex */
public class h5 implements a {

    /* renamed from: d, reason: collision with root package name */
    public final Context f435605d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f435606e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f435607f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.storage.d3 f435608g;

    /* renamed from: i, reason: collision with root package name */
    public final n7 f435610i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f435611m = null;

    /* renamed from: n, reason: collision with root package name */
    public boolean f435612n = false;

    /* renamed from: h, reason: collision with root package name */
    public int f435609h = -1;

    public h5(Context context) {
        this.f435605d = context;
        this.f435610i = new g7(context);
    }

    @Override // vo4.a
    public boolean R(com.tencent.mm.ui.base.preference.r rVar, com.tencent.mm.storage.d3 d3Var, boolean z16, int i16) {
        nh5.a.g(null, rVar != null);
        nh5.a.g(null, d3Var != null);
        nh5.a.g(null, com.tencent.mm.storage.d3.R3(d3Var.h1()));
        this.f435606e = rVar;
        this.f435607f = z16;
        this.f435608g = d3Var;
        if (this.f435609h == -1) {
            this.f435609h = nt0.w1.q();
        }
        com.tencent.mm.ui.base.preference.h0 h0Var = (com.tencent.mm.ui.base.preference.h0) rVar;
        h0Var.g(R.xml.f50367r);
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) h0Var.h("contact_info_recommend_qqfriends_to_me");
        CheckBoxPreference checkBoxPreference2 = (CheckBoxPreference) h0Var.h("contact_info_recommend_mobilefriends_to_me");
        CheckBoxPreference checkBoxPreference3 = (CheckBoxPreference) h0Var.h("contact_info_recommend_fbfriends_to_me");
        checkBoxPreference2.W(!((this.f435609h & 256) != 0));
        checkBoxPreference.W(!((this.f435609h & 128) != 0));
        checkBoxPreference3.W((nt0.w1.p() & 4) != 0);
        ((HelperHeaderPreference) h0Var.h("contact_info_header_helper")).V(d3Var, this.f435610i);
        if (com.tencent.mm.sdk.platformtools.x8.q1((Integer) nt0.n8.b().q().l(9, null)) != 0) {
            h0Var.v(h0Var.h("contact_info_bind_qq_entry"));
            h0Var.v(h0Var.h("contact_info_bind_qq_entry_tip"));
        } else {
            h0Var.v(checkBoxPreference);
            if (!cv0.c.d()) {
                h0Var.v(h0Var.h("contact_info_bind_qq_entry"));
                h0Var.v(h0Var.h("contact_info_bind_qq_entry_tip"));
            }
        }
        if (rz0.p0.b() == dr.h0.SUCC) {
            h0Var.v(h0Var.h("contact_info_bind_mobile_entry"));
            h0Var.v(h0Var.h("contact_info_bind_mobile_entry_tip"));
        } else {
            h0Var.v(checkBoxPreference2);
            h0Var.h("contact_info_bind_mobile_entry").O(R.string.ipy);
        }
        if ((nt0.w1.o() & 8192) == 0) {
            boolean zV = nt0.w1.v();
            h0Var.v(checkBoxPreference3);
            if (zV) {
                h0Var.h("contact_info_bind_fb_entry").O(R.string.bde);
            } else {
                h0Var.h("contact_info_bind_fb_entry").O(R.string.ipy);
            }
        } else {
            h0Var.v(h0Var.h("contact_info_bind_fb_entry"));
            h0Var.v(h0Var.h("contact_info_bind_fb_entry_tip"));
            h0Var.v(checkBoxPreference3);
        }
        return true;
    }

    public final void a(boolean z16, int i16, int i17) {
        if (z16) {
            this.f435609h = i16 | this.f435609h;
        } else {
            this.f435609h = (~i16) & this.f435609h;
        }
        nt0.n8.b().q().w(7, Integer.valueOf(this.f435609h));
        ((lv0.b0) nt0.n8.b().x()).f(new lv0.o(i17, z16 ? 1 : 2));
    }

    @Override // vo4.a
    public boolean b(String str) {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if ((str == null ? "" : str).length() <= 0) {
            return false;
        }
        if (str.equals("contact_info_recommend_qqfriends_to_me")) {
            a(!((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f435606e).h("contact_info_recommend_qqfriends_to_me")).V(), 128, 6);
            return true;
        }
        if (str.equals("contact_info_recommend_mobilefriends_to_me")) {
            a(!((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f435606e).h("contact_info_recommend_mobilefriends_to_me")).V(), 256, 7);
            return true;
        }
        if (str.equals("contact_info_recommend_fbfriends_to_me")) {
            boolean zV = ((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f435606e).h("contact_info_recommend_fbfriends_to_me")).V();
            int iP = nt0.w1.p();
            nt0.n8.b().q().w(40, Integer.valueOf(zV ? iP | 4 : iP & (-5)));
            ((lv0.b0) nt0.n8.b().x()).f(new lv0.o(18, zV ? 1 : 2));
            return true;
        }
        boolean zEquals = str.equals("contact_info_view_message");
        Context context = this.f435605d;
        if (zEquals) {
            Intent intent = new Intent();
            if (this.f435607f) {
                intent.putExtra("Chat_User", this.f435608g.h1());
                intent.putExtra("Chat_Mode", 1);
                intent.addFlags(67108864);
                Activity activity = (Activity) context;
                activity.setResult(-1, intent);
                activity.finish();
            } else {
                intent.putExtra("Chat_User", this.f435608g.h1());
                intent.putExtra("Chat_Mode", 1);
                intent.addFlags(67108864);
                ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.h(intent, context);
                ((Activity) context).finish();
            }
            return true;
        }
        if (str.equals("contact_info_bind_mobile_entry")) {
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.f(new Intent(), context, -1);
            return true;
        }
        if (str.equals("contact_info_bind_qq_entry")) {
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.g(new Intent(), context);
            return true;
        }
        if (str.equals("contact_info_bind_fb_entry")) {
            oq4.l.j(context, "account", ".ui.FacebookAuthUI", new Intent(), null);
            return true;
        }
        if (!str.equals("contact_info_fmessage_clear_data")) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactWidgetFMessage", "handleEvent : unExpected key = ".concat(str), null);
            return false;
        }
        Context context2 = this.f435605d;
        tw4.e1.z(context2, context2.getString(R.string.bcu), "", context.getString(R.string.f46324sl), context.getString(R.string.f46319sg), new e5(this), null);
        return true;
    }

    @Override // vo4.a
    public void onActivityResult(int i16, int i17, Intent intent) {
    }

    @Override // vo4.a
    public boolean onDetach() {
        n7 n7Var;
        ((f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).Ca();
        HelperHeaderPreference helperHeaderPreference = (HelperHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) this.f435606e).h("contact_info_header_helper");
        if (helperHeaderPreference == null || (n7Var = helperHeaderPreference.Q) == null) {
            return true;
        }
        n7Var.onDetach();
        return true;
    }
}
