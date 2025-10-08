package yf3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.preference.HelperHeaderPreference;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import java.util.ArrayList;
import vo4.a;

/* loaded from: classes7.dex */
public class h6 implements a {

    /* renamed from: d */
    public final Context f435613d;

    /* renamed from: f */
    public com.tencent.mm.ui.base.preference.r f435615f;

    /* renamed from: g */
    public CheckBoxPreference f435616g;

    /* renamed from: h */
    public CheckBoxPreference f435617h;

    /* renamed from: e */
    public com.tencent.mm.storage.d3 f435614e = null;

    /* renamed from: i */
    public g6 f435618i = null;

    public h6(Context context) {
        this.f435613d = context;
    }

    @Override // vo4.a
    public boolean R(com.tencent.mm.ui.base.preference.r rVar, com.tencent.mm.storage.d3 d3Var, boolean z16, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetMiniShopHelper", "onAttach", null);
        this.f435615f = rVar;
        this.f435614e = d3Var;
        com.tencent.mm.ui.base.preference.h0 h0Var = (com.tencent.mm.ui.base.preference.h0) rVar;
        h0Var.g(R.xml.w);
        this.f435616g = (CheckBoxPreference) h0Var.h("contact_info_mini_shop_helper_top");
        this.f435617h = (CheckBoxPreference) h0Var.h("contact_info_mini_shop_helper_not_disturb");
        d();
        return true;
    }

    public final g6 a() {
        if (this.f435618i == null) {
            this.f435618i = new g6(null);
        }
        return this.f435618i;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // vo4.a
    public boolean b(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetMiniShopHelper", "handleEvent, key: " + str, null);
        if (str == null) {
            return false;
        }
        str.getClass();
        char c16 = '\uffff';
        switch (str.hashCode()) {
            case -2027998924:
                if (str.equals("contact_info_mini_shop_helper_go_to")) {
                    c16 = 0;
                    break;
                }
                break;
            case -1521942243:
                if (str.equals("contact_info_mini_shop_helper_install")) {
                    c16 = 1;
                    break;
                }
                break;
            case -1450872065:
                if (str.equals("contact_info_mini_shop_helper_help")) {
                    c16 = 2;
                    break;
                }
                break;
            case 154744730:
                if (str.equals("contact_info_mini_shop_helper_clear_data")) {
                    c16 = 3;
                    break;
                }
                break;
            case 1338682839:
                if (str.equals("contact_info_mini_shop_helper_top")) {
                    c16 = 4;
                    break;
                }
                break;
            case 1342712804:
                if (str.equals("contact_info_mini_shop_helper_uninstall")) {
                    c16 = 5;
                    break;
                }
                break;
            case 1848846101:
                if (str.equals("contact_info_mini_shop_helper_not_disturb")) {
                    c16 = 6;
                    break;
                }
                break;
        }
        Context context = this.f435613d;
        switch (c16) {
            case 0:
                Intent intent = new Intent();
                intent.putExtra("Chat_User", this.f435614e.h1());
                intent.putExtra("finish_direct", true);
                oq4.l.u(context, ".ui.chatting.ChattingUI", intent, null);
                a().a(1, 1);
                break;
            case 1:
                com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(context, context.getString(R.string.yv), context.getString(R.string.iwq), true, true, null);
                r3VarP.show();
                rg0.j1.d().a(30, new e6(this, r3VarP));
                ArrayList arrayList = new ArrayList();
                arrayList.add("gh_579db1f2cf89");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(1);
                rg0.j1.d().g(new com.tencent.mm.pluginsdk.model.a3(1, arrayList, arrayList2, "", ""));
                break;
            case 2:
                Intent intent2 = new Intent();
                intent2.putExtra("rawUrl", ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_minishop_plugin_helpcenter, "https://developers.weixin.qq.com/community/minihome/article/doc/000000208c8018662cda04cf35b813", true));
                intent2.putExtra("showShare", true);
                intent2.putExtra("allow_mix_content_mode", false);
                oq4.l.j(context, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent2, null);
                a().a(5, 1);
                break;
            case 3:
                tw4.e1.z(context, context.getString(R.string.bcu), "", context.getString(R.string.sl), context.getString(R.string.sg), new d6(this), null);
                break;
            case 4:
                boolean zV = this.f435616g.V();
                g6 g6VarA = a();
                g6VarA.getClass();
                g6VarA.a(3, zV ? 2 : 3);
                if (!zV) {
                    nt0.b2.y0(this.f435614e.h1(), true, true);
                    break;
                } else {
                    nt0.b2.q0(this.f435614e.h1(), true, true);
                    break;
                }
            case 5:
                tw4.e1.z(context, context.getString(R.string.iws), "", context.getString(R.string.sl), context.getString(R.string.sg), new f6(this), null);
                break;
            case 6:
                boolean zV2 = this.f435617h.V();
                g6 g6VarA2 = a();
                g6VarA2.getClass();
                g6VarA2.a(4, zV2 ? 2 : 3);
                if (!zV2) {
                    nt0.b2.v0(this.f435614e, true);
                    break;
                } else {
                    nt0.b2.m0(this.f435614e, true);
                    break;
                }
        }
        return false;
    }

    public final void d() {
        HelperHeaderPreference helperHeaderPreference = (HelperHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) this.f435615f).h("contact_info_mini_shop_helper_header_helper");
        helperHeaderPreference.T(this.f435614e.h1(), this.f435614e.k2(), this.f435613d.getString(R.string.bf6));
        if (!this.f435614e.u2()) {
            helperHeaderPreference.V(0);
            ((com.tencent.mm.ui.base.preference.h0) this.f435615f).m("contact_info_mini_shop_helper_install", false);
            ((com.tencent.mm.ui.base.preference.h0) this.f435615f).m("contact_info_mini_shop_helper_uninstall", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f435615f).m("contact_info_mini_shop_helper_go_to", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f435615f).m("contact_info_mini_shop_helper_top", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f435615f).m("contact_info_mini_shop_helper_not_disturb", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f435615f).m("contact_info_mini_shop_helper_help", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f435615f).m("contact_info_mini_shop_helper_clear_data", true);
            return;
        }
        helperHeaderPreference.V(1);
        ((com.tencent.mm.ui.base.preference.h0) this.f435615f).m("contact_info_mini_shop_helper_install", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f435615f).m("contact_info_mini_shop_helper_uninstall", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f435615f).m("contact_info_mini_shop_helper_go_to", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f435615f).m("contact_info_mini_shop_helper_top", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f435615f).m("contact_info_mini_shop_helper_not_disturb", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f435615f).m("contact_info_mini_shop_helper_help", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f435615f).m("contact_info_mini_shop_helper_clear_data", false);
        this.f435616g.W(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().M(this.f435614e.h1()));
        this.f435617h.W(nt0.b2.N(this.f435614e));
    }

    @Override // vo4.a
    public void onActivityResult(int i16, int i17, Intent intent) {
    }

    @Override // vo4.a
    public boolean onDetach() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetMiniShopHelper", "onDetach", null);
        return true;
    }
}
