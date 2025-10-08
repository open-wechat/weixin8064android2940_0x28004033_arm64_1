package zs1;

import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader_app.model.r0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.ui.preference.HelperHeaderPreference;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import nt0.b2;
import nt0.e2;
import nt0.w1;
import oq4.l;
import r53.i3;
import rg0.j1;
import ss1.q;
import ts1.s;
import tw4.e1;

/* loaded from: classes7.dex */
public class g implements vo4.a {

    /* renamed from: d, reason: collision with root package name */
    public final Context f447295d;

    /* renamed from: e, reason: collision with root package name */
    public d3 f447296e;

    /* renamed from: f, reason: collision with root package name */
    public r f447297f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f447298g;

    /* renamed from: h, reason: collision with root package name */
    public CheckBoxPreference f447299h;

    /* renamed from: i, reason: collision with root package name */
    public CheckBoxPreference f447300i;

    public g(Context context) {
        this.f447295d = context;
    }

    @Override // vo4.a
    public boolean R(r rVar, d3 d3Var, boolean z16, int i16) {
        this.f447297f = rVar;
        this.f447296e = d3Var;
        h0 h0Var = (h0) rVar;
        h0Var.g(R.xml.f50364o);
        this.f447299h = (CheckBoxPreference) h0Var.h("contact_info_top_downloader");
        this.f447300i = (CheckBoxPreference) h0Var.h("contact_info_not_disturb");
        d();
        return true;
    }

    public final void a(Context context, boolean z16) {
        j1.e().j(new f(this, z16, e1.P(context, context.getString(R.string.f46545yv), context.getString(z16 ? R.string.iwq : R.string.iww), true, true, null), context));
    }

    @Override // vo4.a
    public boolean b(String str) {
        boolean zEquals = "contact_info_go_to_downloader".equals(str);
        Context context = this.f447295d;
        if (zEquals) {
            Intent intent = new Intent();
            intent.putExtra("Chat_User", this.f447296e.h1());
            intent.putExtra("finish_direct", true);
            l.u(context, ".ui.chatting.ChattingUI", intent, null);
            return true;
        }
        if ("contact_info_downloader_manager".equals(str)) {
            ((q) ((s) n0.c(s.class))).sa(context, null, null);
            return true;
        }
        if ("contact_info_common_problem".equals(str)) {
            Intent intent2 = new Intent();
            intent2.putExtra("KPublisherId", "custom_menu");
            intent2.putExtra("pre_username", this.f447296e.h1());
            intent2.putExtra("prePublishId", "custom_menu");
            intent2.putExtra("preUsername", this.f447296e.h1());
            intent2.putExtra("preChatName", this.f447296e.h1());
            intent2.putExtra("preChatTYPE", e2.a(this.f447296e.h1(), this.f447296e.h1()));
            intent2.putExtra("rawUrl", "https://" + w9.a(R.string.fyn) + "/cgi-bin/mmsupport-bin/readtemplate?t=wechat_movement_faq/index");
            intent2.putExtra("geta8key_username", this.f447296e.h1());
            intent2.putExtra("from_scence", 1);
            l.j(context, "webview", ".ui.tools.WebViewUI", intent2, null);
            return true;
        }
        if ("contact_info_top_downloader".equals(str)) {
            if (this.f447299h.V()) {
                b2.q0(this.f447296e.h1(), true, true);
            } else {
                b2.y0(this.f447296e.h1(), true, true);
            }
            return true;
        }
        if ("contact_info_not_disturb".equals(str)) {
            if (this.f447300i.V()) {
                b2.m0(this.f447296e, true);
            } else {
                b2.v0(this.f447296e, true);
            }
            return true;
        }
        if ("contact_info_clear_data".equals(str)) {
            Context context2 = this.f447295d;
            e1.z(context2, context2.getString(R.string.bcu), "", context.getString(R.string.f46324sl), context.getString(R.string.f46319sg), new a(this), null);
            return true;
        }
        if ("contact_info_downloader_install".equals(str)) {
            a(context, true);
            return true;
        }
        if (!"contact_info_downloader_uninstall".equals(str)) {
            return false;
        }
        ((q) ((s) n0.c(s.class))).getClass();
        r0.d();
        if (r0.f91957a.size() > 0) {
            Context context3 = this.f447295d;
            e1.z(context3, context3.getString(R.string.bsr), context.getString(R.string.bss), context.getString(R.string.bsq), context.getString(R.string.bse), new b(this), new c(this));
        } else {
            Context context4 = this.f447295d;
            e1.z(context4, context4.getString(R.string.iws), "", context.getString(R.string.f46324sl), context.getString(R.string.f46319sg), new d(this), null);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean, int] */
    public final void d() {
        HelperHeaderPreference helperHeaderPreference = (HelperHeaderPreference) ((h0) this.f447297f).h("contact_info_header_helper");
        helperHeaderPreference.T(this.f447296e.h1(), this.f447296e.l2(), this.f447295d.getString(R.string.bsa));
        ?? r16 = (w1.o() & 134217728) == 0 ? 1 : 0;
        this.f447298g = r16;
        helperHeaderPreference.V(r16);
        ((h0) this.f447297f).m("contact_info_downloader_install", this.f447298g);
        ((h0) this.f447297f).m("contact_info_downloader_uninstall", !this.f447298g);
        ((h0) this.f447297f).m("contact_info_go_to_downloader", !this.f447298g);
        ((h0) this.f447297f).m("contact_info_downloader_manager", !this.f447298g);
        ((h0) this.f447297f).m("contact_info_common_problem", true);
        ((h0) this.f447297f).m("contact_info_top_downloader", !this.f447298g);
        ((h0) this.f447297f).m("contact_info_not_disturb", !this.f447298g);
        ((h0) this.f447297f).m("contact_info_clear_data", !this.f447298g);
        if (this.f447298g) {
            if (((u1) ((i3) j1.s(i3.class))).ga().M(this.f447296e.h1())) {
                this.f447299h.W(true);
            } else {
                this.f447299h.W(false);
            }
            if (b2.N(this.f447296e)) {
                this.f447300i.W(true);
            } else {
                this.f447300i.W(false);
            }
        }
    }

    @Override // vo4.a
    public void onActivityResult(int i16, int i17, Intent intent) {
    }

    @Override // vo4.a
    public boolean onDetach() {
        return true;
    }
}
