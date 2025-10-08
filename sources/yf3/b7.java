package yf3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SendMsgEvent;
import com.tencent.mm.pluginsdk.ui.preference.HelperHeaderPreference;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import dl.mt;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import vo4.a;

/* loaded from: classes7.dex */
public class b7 implements a {

    /* renamed from: d */
    public final Context f435419d;

    /* renamed from: e */
    public com.tencent.mm.storage.d3 f435420e = null;

    /* renamed from: f */
    public com.tencent.mm.ui.base.preference.r f435421f;

    /* renamed from: g */
    public CheckBoxPreference f435422g;

    /* renamed from: h */
    public CheckBoxPreference f435423h;

    public b7(Context context) {
        this.f435419d = context;
    }

    @Override // vo4.a
    public boolean R(com.tencent.mm.ui.base.preference.r rVar, com.tencent.mm.storage.d3 d3Var, boolean z16, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetWxGame", "onAttach", null);
        this.f435421f = rVar;
        this.f435420e = d3Var;
        com.tencent.mm.ui.base.preference.h0 h0Var = (com.tencent.mm.ui.base.preference.h0) rVar;
        h0Var.g(R.xml.a4);
        this.f435422g = (CheckBoxPreference) h0Var.h("contact_info_wxgame_top");
        this.f435423h = (CheckBoxPreference) h0Var.h("contact_info_wxgame_not_disturb");
        d();
        return true;
    }

    public final void a(String str, boolean z16) throws JSONException {
        if (((com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class))).ya()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(str, z16);
            } catch (JSONException unused) {
            }
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
            com.tencent.mm.plugin.lite.w.k("wxalite7f2b757eb3c356d7b3d4291ded2f7743", "game.gamePluginDataChange", jSONObject);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0244  */
    @Override // vo4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(java.lang.String r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 696
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yf3.b7.b(java.lang.String):boolean");
    }

    public final void d() {
        HelperHeaderPreference helperHeaderPreference = (HelperHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) this.f435421f).h("contact_info_wxgame_header_helper");
        helperHeaderPreference.T(this.f435420e.h1(), this.f435420e.k2(), this.f435419d.getString(R.string.bji));
        if (!this.f435420e.u2()) {
            helperHeaderPreference.V(0);
            ((com.tencent.mm.ui.base.preference.h0) this.f435421f).m("contact_info_wxgame_install", false);
            ((com.tencent.mm.ui.base.preference.h0) this.f435421f).m("contact_info_wxgame_uninstall", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f435421f).m("contact_info_wxgame_go_to", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f435421f).m("contact_info_wxgame_invite_friend", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f435421f).m("contact_info_wxgame_top", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f435421f).m("contact_info_wxgame_not_disturb", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f435421f).m("contact_info_wxgame_push_setting", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f435421f).m("contact_info_wxgame_clear_data", true);
            return;
        }
        helperHeaderPreference.V(1);
        ((com.tencent.mm.ui.base.preference.h0) this.f435421f).m("contact_info_wxgame_install", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f435421f).m("contact_info_wxgame_uninstall", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f435421f).m("contact_info_wxgame_go_to", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f435421f).m("contact_info_wxgame_invite_friend", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f435421f).m("contact_info_wxgame_top", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f435421f).m("contact_info_wxgame_not_disturb", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f435421f).m("contact_info_wxgame_push_setting", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f435421f).m("contact_info_wxgame_clear_data", false);
        this.f435422g.W(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().M(this.f435420e.h1()));
        this.f435423h.W(nt0.b2.N(this.f435420e));
    }

    @Override // vo4.a
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i17 == -1 && i16 == 1 && intent != null) {
            ArrayList arrayListP1 = com.tencent.mm.sdk.platformtools.x8.P1(intent.getStringExtra("received_card_name").split(","));
            String stringExtra = intent.getStringExtra("custom_send_text");
            Iterator it = arrayListP1.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                ((b45.u5) p53.s1.a()).ga("gh_25d9ac85a4bc", str, com.tencent.mm.storage.d3.E4(str), null);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                    SendMsgEvent sendMsgEvent = new SendMsgEvent();
                    mt mtVar = sendMsgEvent.f52094g;
                    mtVar.f213611a = str;
                    mtVar.f213612b = stringExtra;
                    mtVar.f213613c = nt0.b2.A(str);
                    mtVar.f213614d = 0;
                    sendMsgEvent.e();
                }
            }
        }
    }

    @Override // vo4.a
    public boolean onDetach() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetWxGame", "onDetach", null);
        return true;
    }
}
