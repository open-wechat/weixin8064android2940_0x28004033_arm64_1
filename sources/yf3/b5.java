package yf3;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceBindHardDeviceEvent;
import com.tencent.mm.autogen.events.ExDeviceCheckDeviceIsBoundEvent;
import com.tencent.mm.autogen.events.ReportAdClickEvent;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.profile.ui.BizInfoHeaderPreference;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import com.tencent.thumbplayer.core.common.TPCodecParamers;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;
import vo4.a;
import wq4.f56;
import wq4.f65;
import wq4.g56;
import wq4.i70;
import wq4.ip5;
import wq4.jp5;
import wq4.jz6;
import wq4.mc4;
import wq4.ri;
import wq4.yi;

/* loaded from: classes7.dex */
public class b5 implements a, com.tencent.mm.modelbase.u0, bu0.d0, bu0.d2 {

    /* renamed from: J, reason: collision with root package name */
    public static final String f435394J = "https://" + com.tencent.mm.sdk.platformtools.w9.a(R.string.fy9) + "/mp/infringement?username=%s&from=1#wechat_redirect";
    public String A;
    public CheckBoxPreference C;
    public Bundle E;

    /* renamed from: d, reason: collision with root package name */
    public final MMActivity f435395d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f435396e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.storage.d3 f435397f;

    /* renamed from: g, reason: collision with root package name */
    public vj.o f435398g;

    /* renamed from: h, reason: collision with root package name */
    public List f435399h;

    /* renamed from: i, reason: collision with root package name */
    public List f435400i;

    /* renamed from: m, reason: collision with root package name */
    public vj.n f435401m;

    /* renamed from: n, reason: collision with root package name */
    public int f435402n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f435403o;

    /* renamed from: p, reason: collision with root package name */
    public final String f435404p;

    /* renamed from: q, reason: collision with root package name */
    public final i70 f435405q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f435406r;

    /* renamed from: s, reason: collision with root package name */
    public String f435407s;

    /* renamed from: y, reason: collision with root package name */
    public String f435413y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f435414z;

    /* renamed from: t, reason: collision with root package name */
    public boolean f435408t = false;

    /* renamed from: u, reason: collision with root package name */
    public boolean f435409u = false;

    /* renamed from: v, reason: collision with root package name */
    public boolean f435410v = false;

    /* renamed from: w, reason: collision with root package name */
    public boolean f435411w = false;

    /* renamed from: x, reason: collision with root package name */
    public int f435412x = 0;
    public SharedPreferences B = null;
    public boolean D = true;
    public SnsAdClick F = null;
    public String G = null;
    public com.tencent.mm.ui.widget.dialog.r3 H = null;
    public boolean I = false;

    public b5(MMActivity mMActivity, String str, i70 i70Var) {
        this.f435405q = null;
        this.f435395d = mMActivity;
        this.f435404p = str;
        this.f435405q = i70Var;
    }

    public static void e(b5 b5Var) {
        b5Var.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) b5Var.f435395d, 1, false);
        i1Var.f198461i = new g4(b5Var);
        i1Var.f198469q = new i4(b5Var);
        i1Var.u();
    }

    @Override // bu0.d2
    public void I1(int i16, com.tencent.mm.modelbase.n1 n1Var) {
        vj.o oVar = this.f435398g;
        if (oVar != null && oVar.L0() && n1Var.getType() == 1354) {
            CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f435396e).h("contact_info_subscribe_bizinfo");
            if (bu0.x2.Ba().x0(bu0.x2.Ba().G0(this.f435398g.field_username)) == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ContactWidgetBizInfo", "bizChatMyuser bizChatUserInfo is null after GetBizChatMyUserInfo", null);
            } else {
                checkBoxPreference.W(!r3.y0(4));
                ((com.tencent.mm.ui.base.preference.h0) this.f435396e).notifyDataSetChanged();
            }
        }
    }

    @Override // vo4.a
    public boolean R(com.tencent.mm.ui.base.preference.r rVar, com.tencent.mm.storage.d3 d3Var, boolean z16, int i16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        nh5.a.g(null, d3Var != null);
        String strH1 = d3Var.h1();
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (strH1 == null) {
            strH1 = "";
        }
        nh5.a.g(null, strH1.length() > 0);
        nh5.a.g(null, rVar != null);
        this.f435396e = rVar;
        this.f435397f = d3Var;
        this.f435403o = z16;
        this.f435402n = i16;
        MMActivity mMActivity = this.f435395d;
        this.f435412x = mMActivity.getIntent().getIntExtra("add_more_friend_search_scene", 0);
        this.F = (SnsAdClick) mMActivity.getIntent().getParcelableExtra("KSnsAdTag");
        this.E = mMActivity.getIntent().getBundleExtra("Contact_Ext_Args");
        this.G = mMActivity.getIntent().getStringExtra("key_add_contact_report_info");
        p();
        String stringExtra = mMActivity.getIntent().getStringExtra("Contact_BIZ_PopupInfoMsg");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            mMActivity.getIntent().putExtra("Contact_BIZ_PopupInfoMsg", "");
            tw4.e1.x(mMActivity, stringExtra, "", mMActivity.getString(R.string.f46478x1), null);
        }
        if (this.D) {
            this.D = false;
            bu0.x2.da().c(d3Var.h1(), null);
            if (bu0.z.j(d3Var.h1())) {
                String strH12 = d3Var.h1();
                ((xt.o) ((yt.u2) bv4.n0.c(yt.u2.class))).getClass();
                if (bu0.z.f(strH12)) {
                    bu0.x2.ma().h(strH12, this);
                    String strG0 = bu0.z.b(strH12).G0();
                    if (strG0 != null) {
                        bu0.x2.da().c(strG0, null);
                    }
                } else {
                    ((xt.o) ((yt.u2) bv4.n0.c(yt.u2.class))).getClass();
                    if (bu0.z.i(strH12)) {
                        bu0.x2.Ia().g1(strH12, this);
                        String strM1 = bu0.x2.Ka().m1(strH12);
                        if (strM1 != null) {
                            bu0.x2.da().c(strM1, null);
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // bu0.d0
    public void a(LinkedList linkedList) {
        bu0.e0 e0VarMa = bu0.x2.Ma();
        synchronized (e0VarMa.f17812d) {
            if (e0VarMa.f17816h.contains(this)) {
                e0VarMa.f17816h.remove(this);
            }
        }
        if (this.f435396e == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactWidgetBizInfo", "onKFSceneEnd, screen is null", null);
            return;
        }
        if (this.f435397f == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactWidgetBizInfo", "onKFSceneEnd, contact is null", null);
            return;
        }
        if (linkedList == null || linkedList.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ContactWidgetBizInfo", "onKFSceneEnd, worker is null", null);
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f435413y)) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                jz6 jz6Var = (jz6) it.next();
                String str = jz6Var.f402779d;
                if (str != null && str.equals(this.f435413y)) {
                    ((com.tencent.mm.ui.base.preference.h0) this.f435396e).m("contact_info_kf_worker", false);
                    ((com.tencent.mm.ui.base.preference.h0) this.f435396e).h("contact_info_kf_worker").P(jz6Var.f402781f);
                    return;
                }
            }
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f435396e).m("contact_info_kf_worker", false);
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) this.f435396e).h("contact_info_kf_worker");
        if (preferenceH == null || linkedList.get(0) == null) {
            return;
        }
        preferenceH.P(((jz6) linkedList.get(0)).f402781f);
    }

    @Override // vo4.a
    public boolean b(String str) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i16;
        boolean z16;
        Preference preferenceH;
        vj.n nVarK0;
        int iO;
        int i17;
        int i18;
        if (str == null) {
            return false;
        }
        boolean zEquals = str.equals("contact_info_verifyuser_weibo");
        MMActivity mMActivity = this.f435395d;
        if (zEquals) {
            ag3.c cVar = new ag3.c(mMActivity);
            com.tencent.mm.storage.d3 d3Var = this.f435397f;
            String str2 = d3Var.f248422x0;
            String strH1 = d3Var.h1();
            if (str2 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ViewTWeibo", "null weibo id", null);
            } else {
                nt0.n8.e().a(205, cVar);
                boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                cVar.f3174d = new vf3.d(str2.replace("http://t.qq.com/", "").trim(), strH1);
                nt0.n8.e().g(cVar.f3174d);
                cVar.f3176f.c(3000L, 3000L);
            }
            return true;
        }
        if ("contact_info_biz_go_chatting".endsWith(str)) {
            if (this.F != null) {
                ReportAdClickEvent reportAdClickEvent = new ReportAdClickEvent();
                SnsAdClick snsAdClick = this.F;
                snsAdClick.f67323g = 5;
                reportAdClickEvent.f52027g.f214493a = snsAdClick;
                reportAdClickEvent.e();
            }
            vj.o oVar = this.f435398g;
            if (oVar == null || !(oVar.P0() || this.f435398g.L0())) {
                Intent intent = new Intent();
                if (mMActivity.getIntent().getBooleanExtra("key_start_biz_profile_from_app_brand_profile", false)) {
                    intent.setFlags(268435456);
                }
                if (this.f435403o) {
                    intent.putExtra("Chat_User", this.f435397f.h1());
                    intent.putExtra("Chat_Mode", 1);
                    mMActivity.setResult(-1, intent);
                } else {
                    intent.putExtra("Chat_User", this.f435397f.h1());
                    intent.putExtra("Chat_Mode", 1);
                    intent.putExtra("finish_direct", true);
                    ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.h(intent, mMActivity);
                }
            } else {
                Intent intent2 = new Intent();
                if (this.f435398g.L0()) {
                    String strG0 = this.f435398g.G0();
                    if (com.tencent.mm.sdk.platformtools.x8.K0(strG0)) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ContactWidgetBizInfo", "contact_info_biz_go_chatting fatherUserName is empty", null);
                        return false;
                    }
                    intent2.putExtra("enterprise_biz_name", strG0);
                    ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
                    intent2.putExtra("enterprise_biz_display_name", nt0.x1.c(strG0));
                } else {
                    intent2.putExtra("enterprise_biz_name", this.f435397f.h1());
                    p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
                    String strH12 = this.f435397f.h1();
                    ((o53.a) u0Var).getClass();
                    intent2.putExtra("enterprise_biz_display_name", nt0.x1.c(strH12));
                }
                intent2.addFlags(67108864);
                oq4.l.u(mMActivity, ".ui.conversation.EnterpriseConversationUI", intent2, null);
                mMActivity.finish();
            }
            r(5, null);
            return true;
        }
        if ("contact_info_biz_add".endsWith(str)) {
            if (((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).p()) {
                h();
            } else {
                ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).L(mMActivity, new k4(this));
            }
            int i19 = this.f435412x;
            if (i19 != 0) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11263, Integer.valueOf(i19), this.f435397f.h1());
            }
            return true;
        }
        if ("contact_info_biz_read_msg_online".endsWith(str)) {
            return true;
        }
        if ("contact_info_stick_biz".equals(str)) {
            if (((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f435396e).h("contact_info_stick_biz")).V()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13307, this.f435397f.h1(), 1, 1, 0, "", Integer.valueOf(this.f435402n));
                nt0.g0.a(this.f435397f.h1(), true);
            } else {
                nt0.b2.y0(this.f435397f.h1(), true, true);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13307, this.f435397f.h1(), 1, 2, 0, "", Integer.valueOf(this.f435402n));
            }
            return true;
        }
        if ("contact_info_guarantee_info".equals(str) && this.f435401m.f() != null && !com.tencent.mm.sdk.platformtools.x8.K0(this.f435401m.f().f383131d)) {
            Intent intent3 = new Intent();
            intent3.putExtra("rawUrl", this.f435401m.f().f383131d);
            intent3.putExtra("useJs", true);
            intent3.putExtra("vertical_scroll", true);
            intent3.putExtra("geta8key_scene", 3);
            oq4.l.j(mMActivity, "webview", ".ui.tools.WebViewUI", intent3, null);
        }
        if (str.startsWith("contact_info_bizinfo_external#") && (iO = com.tencent.mm.sdk.platformtools.x8.O(str.replace("contact_info_bizinfo_external#", ""), -1)) >= 0 && iO < this.f435399h.size()) {
            vj.d dVar = (vj.d) this.f435399h.get(iO);
            String str3 = dVar.f382993c;
            Intent intent4 = new Intent();
            intent4.putExtra("rawUrl", str3);
            intent4.putExtra("useJs", true);
            intent4.putExtra("vertical_scroll", true);
            intent4.putExtra("geta8key_scene", 3);
            intent4.putExtra("KPublisherId", "brand_profile");
            intent4.putExtra("prePublishId", "brand_profile");
            if ((this.E != null && ((i18 = this.f435402n) == 39 || i18 == 56 || i18 == 35)) || (i17 = this.f435402n) == 87 || i17 == 89 || i17 == 85 || i17 == 88) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("KFromBizSearch", true);
                bundle.putBundle("KBizSearchExtArgs", this.E);
                intent4.putExtra("jsapiargs", bundle);
                int i26 = this.f435397f.u2() ? 7 : 6;
                int identifier = mMActivity.getResources().getIdentifier(dVar.f382992b, "string", mMActivity.getPackageName());
                String string = dVar.f382991a;
                if (identifier > 0) {
                    string = mMActivity.getString(identifier);
                }
                r(i26, string);
            }
            oq4.l.j(mMActivity, "webview", ".ui.tools.WebViewUI", intent4, null);
            return true;
        }
        if ("contact_info_subscribe_bizinfo".endsWith(str) || "contact_info_show_brand".endsWith(str) || "contact_info_locate".endsWith(str)) {
            vj.o oVar2 = this.f435398g;
            if (oVar2 == null) {
                return true;
            }
            if ("contact_info_subscribe_bizinfo".endsWith(str)) {
                if (!oVar2.Q0()) {
                    if (oVar2.c1()) {
                        oVar2.field_brandFlag |= 1;
                        if (this.f435401m == null) {
                            z16 = false;
                            this.f435401m = oVar2.K0(false);
                        } else {
                            z16 = false;
                        }
                        vj.n nVar = this.f435401m;
                        if (nVar == null || !nVar.p()) {
                            i16 = 1;
                            ((com.tencent.mm.ui.base.preference.h0) this.f435396e).m("contact_info_template_recv", true);
                        } else {
                            oq4.l.g("brandservice");
                            ((com.tencent.mm.ui.base.preference.h0) this.f435396e).m("contact_info_template_recv", z16);
                            i16 = 1;
                        }
                    } else {
                        i16 = 1;
                        oVar2.field_brandFlag &= -2;
                        ((com.tencent.mm.ui.base.preference.h0) this.f435396e).m("contact_info_template_recv", true);
                    }
                    com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    Object[] objArr = new Object[6];
                    objArr[0] = oVar2.field_username;
                    objArr[i16] = Integer.valueOf(i16);
                    objArr[2] = Integer.valueOf(oVar2.c1() ? 3 : 4);
                    objArr[3] = 0;
                    objArr[4] = "";
                    objArr[5] = Integer.valueOf(this.f435402n);
                    g0Var.c(13307, objArr);
                } else if (oVar2.L0()) {
                    nt0.n8.e().a(p61.t.CTRL_INDEX, this);
                    vf3.e eVar = new vf3.e(oVar2.field_username, ((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f435396e).h("contact_info_subscribe_bizinfo")).V() ? 0 : 4, 4);
                    nt0.n8.e().g(eVar);
                    this.H = tw4.e1.P(mMActivity, mMActivity.getString(R.string.f46545yv), mMActivity.getString(R.string.f46576zq), true, true, new w4(this, eVar));
                } else if (oVar2.P0()) {
                    CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f435396e).h("contact_info_subscribe_bizinfo");
                    bu0.q qVarIa = bu0.x2.Ia();
                    String str4 = oVar2.field_username;
                    boolean z18 = !checkBoxPreference.V();
                    qVarIa.getClass();
                    yi yiVar = new yi();
                    yiVar.f415206d = str4;
                    yiVar.f415209g = z18 ? 17 : 0;
                    yiVar.f415207e = 0;
                    bu0.v2 v2Var = new bu0.v2(yiVar, 17, 1, this);
                    this.H = tw4.e1.P(mMActivity, mMActivity.getString(R.string.f46545yv), mMActivity.getString(R.string.f46576zq), true, true, new x4(this, rg0.j1.n().f345592b.h(v2Var, 0) ? v2Var : null));
                }
            } else if ("contact_info_show_brand".endsWith(str)) {
                int i27 = oVar2.field_brandFlag;
                if ((i27 & 2) == 0) {
                    oVar2.field_brandFlag = i27 | 2;
                } else {
                    oVar2.field_brandFlag = i27 & (-3);
                }
            } else if ("contact_info_locate".endsWith(str)) {
                if (oVar2.D0()) {
                    oVar2.field_brandFlag &= -5;
                } else {
                    tw4.e1.t(mMActivity, mMActivity.getString(R.string.b18, this.f435397f.l2()), mMActivity.getString(R.string.f46545yv), new r4(this, oVar2), new t4(this, oVar2));
                }
            }
            if (oVar2.L0() || oVar2.P0()) {
                return true;
            }
            f(oVar2, false);
            return true;
        }
        if ("contact_info_verifyuser".endsWith(str)) {
            if (com.tencent.mm.storage.d3.z4(this.f435397f.h1())) {
                com.tencent.mm.sdk.platformtools.aa.a();
            }
            if (nt0.b2.X()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetBizInfo", "contact_info_verifyuser no click isWeChatUser.", null);
                return true;
            }
            vj.o oVar3 = this.f435398g;
            if (oVar3 == null || (nVarK0 = oVar3.K0(false)) == null) {
                return true;
            }
            String str5 = (nVarK0.j() == null || com.tencent.mm.sdk.platformtools.x8.K0(nVarK0.j().f383112d)) ? (nVarK0.h() == null || com.tencent.mm.sdk.platformtools.x8.K0(nVarK0.h().f383179b)) ? null : nVarK0.h().f383179b : nVarK0.j().f383112d;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str5)) {
                return true;
            }
            Intent intent5 = new Intent();
            intent5.putExtra("rawUrl", str5);
            intent5.putExtra("useJs", true);
            intent5.putExtra("vertical_scroll", true);
            intent5.putExtra("geta8key_scene", 3);
            oq4.l.j(mMActivity, "webview", ".ui.tools.WebViewUI", intent5, null);
            return true;
        }
        if ("contact_info_trademark".endsWith(str)) {
            vj.o oVar4 = this.f435398g;
            if (oVar4 != null && oVar4.K0(false) != null) {
                vj.n nVarK02 = oVar4.K0(false);
                JSONObject jSONObject = nVarK02.f383188a;
                if (jSONObject != null) {
                    nVarK02.f383213z = jSONObject.optString("TrademarkUrl");
                }
                if (!com.tencent.mm.sdk.platformtools.x8.K0(nVarK02.f383213z)) {
                    Intent intent6 = new Intent();
                    vj.n nVarK03 = oVar4.K0(false);
                    JSONObject jSONObject2 = nVarK03.f383188a;
                    if (jSONObject2 != null) {
                        nVarK03.f383213z = jSONObject2.optString("TrademarkUrl");
                    }
                    intent6.putExtra("rawUrl", nVarK03.f383213z);
                    intent6.putExtra("useJs", true);
                    intent6.putExtra("vertical_scroll", true);
                    intent6.putExtra("geta8key_scene", 3);
                    oq4.l.j(mMActivity, "webview", ".ui.tools.WebViewUI", intent6, null);
                    return true;
                }
            }
            return true;
        }
        if ("contact_is_mute".endsWith(str)) {
            boolean z19 = !this.f435406r;
            this.f435406r = z19;
            if (z19) {
                nt0.b2.m0(this.f435397f, true);
            } else {
                nt0.b2.v0(this.f435397f, true);
            }
            t(this.f435406r);
        }
        if ("enterprise_contact_info_enter".equals(str)) {
            if (mMActivity == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactWidgetBizInfo", "EnterEnterprise context is null", null);
            } else if (this.f435398g == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactWidgetBizInfo", "EnterEnterprise bizInfo is null", null);
            } else {
                Intent intent7 = new Intent();
                intent7.putExtra("enterprise_biz_name", this.f435398g.field_username);
                intent7.addFlags(67108864);
                oq4.l.j(mMActivity, "brandservice", ".ui.EnterpriseBizContactListUI", intent7, null);
            }
        }
        if ("contact_info_biz_disable".equals(str)) {
            tw4.e1.z(mMActivity, mMActivity.getString(R.string.c17), "", mMActivity.getString(R.string.c16), mMActivity.getString(R.string.f46319sg), new u4(this), null);
        }
        if ("contact_info_biz_enable".equals(str)) {
            j(true);
        }
        if ("contact_info_template_recv".equals(str)) {
            Intent intent8 = new Intent();
            intent8.putExtra("enterprise_biz_name", this.f435398g.field_username);
            oq4.l.j(mMActivity, "brandservice", ".ui.ReceiveTemplateMsgMgrUI", intent8, null);
        }
        if ("contact_info_service_phone".equals(str) && (preferenceH = ((com.tencent.mm.ui.base.preference.h0) this.f435396e).h("contact_info_service_phone")) != null && preferenceH.y() != null && !com.tencent.mm.sdk.platformtools.x8.K0(preferenceH.y().toString())) {
            String string2 = preferenceH.y().toString();
            tw4.e1.J(mMActivity, true, string2, "", mMActivity.getString(R.string.bd7), mMActivity.getString(R.string.f46319sg), new n4(this, string2), null);
        }
        if ("contact_info_expose_btn".equals(str)) {
            i();
        }
        if (str.equals("biz_placed_to_the_top")) {
            if (this.B == null) {
                this.B = mMActivity.getSharedPreferences(mMActivity.getPackageName() + "_preferences", 0);
            }
            com.tencent.mm.storage.d3 d3Var2 = this.f435397f;
            if (d3Var2 != null) {
                if (d3Var2.z2()) {
                    this.f435397f.getClass();
                    nt0.b2.y0(this.f435397f.h1(), true, true);
                    this.B.edit().putBoolean("biz_placed_to_the_top", false).commit();
                    return true;
                }
                nt0.g0.a(this.f435397f.h1(), true);
                this.f435397f.getClass();
                this.B.edit().putBoolean("biz_placed_to_the_top", true).commit();
                return true;
            }
        }
        return true;
    }

    @Override // bu0.d0
    public String d() {
        return "MicroMsg.ContactWidgetBizInfo";
    }

    public final void f(vj.o oVar, boolean z16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f435396e).h("contact_info_subscribe_bizinfo");
        CheckBoxPreference checkBoxPreference2 = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f435396e).h("contact_info_locate");
        mc4 mc4Var = new mc4();
        mc4Var.f404841d = oVar.field_brandFlag;
        mc4Var.f404842e = this.f435397f.h1();
        if (n(this.f435402n)) {
            ((lv0.b0) nt0.n8.b().x()).f(new s53.h0(58, mc4Var));
        } else {
            ((lv0.b0) nt0.n8.b().x()).f(new s53.h0(47, mc4Var));
        }
        bu0.x2.Ka().update(oVar, new String[0]);
        checkBoxPreference.W(oVar.c1());
        if (checkBoxPreference2 != null) {
            checkBoxPreference2.W(oVar.D0());
        }
        if (z16) {
            p();
        }
    }

    public boolean g() {
        MMActivity mMActivity = this.f435395d;
        if (mMActivity.getIntent() == null) {
            return false;
        }
        String stringExtra = mMActivity.getIntent().getStringExtra(TPDownloadProxyEnum.USER_DEVICE_ID);
        String stringExtra2 = mMActivity.getIntent().getStringExtra("device_type");
        ExDeviceCheckDeviceIsBoundEvent exDeviceCheckDeviceIsBoundEvent = new ExDeviceCheckDeviceIsBoundEvent();
        dl.h5 h5Var = exDeviceCheckDeviceIsBoundEvent.f51467g;
        h5Var.f212995b = stringExtra;
        h5Var.f212994a = stringExtra2;
        exDeviceCheckDeviceIsBoundEvent.e();
        return exDeviceCheckDeviceIsBoundEvent.f51468h.f213129a;
    }

    public final void h() {
        MMActivity mMActivity = this.f435395d;
        if (mMActivity.getIntent() != null && mMActivity.getIntent().getBooleanExtra("KIsHardDevice", false)) {
            String stringExtra = mMActivity.getIntent().getStringExtra("KHardDeviceBindTicket");
            if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetBizInfo", "bindTicket is null, means it is not switch from QRcode scan, just add contact", null);
            } else if (!g()) {
                nt0.n8.e().a(536, this);
                ExDeviceBindHardDeviceEvent exDeviceBindHardDeviceEvent = new ExDeviceBindHardDeviceEvent();
                dl.a5 a5Var = exDeviceBindHardDeviceEvent.f51460g;
                a5Var.f212278a = stringExtra;
                a5Var.f212280c = 1;
                exDeviceBindHardDeviceEvent.e();
                com.tencent.mm.modelbase.n1 n1Var = exDeviceBindHardDeviceEvent.f51461h.f212376a;
                MMActivity mMActivity2 = this.f435395d;
                this.H = tw4.e1.P(mMActivity2, mMActivity2.getString(R.string.f46545yv), mMActivity.getString(R.string.f46576zq), true, true, new l4(this, n1Var));
                return;
            }
        }
        xp4.a aVar = new xp4.a(mMActivity, new m4(this));
        LinkedList linkedList = new LinkedList();
        linkedList.add(Integer.valueOf(this.f435402n));
        String str = this.f435407s;
        if (str != null) {
            aVar.f425871p = str;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.A)) {
            aVar.f425872q = this.A;
        }
        aVar.f425881z = true;
        aVar.b(this.f435397f.h1(), linkedList, false, this.G);
    }

    public final void i() {
        String str;
        com.tencent.mm.storage.d3 d3Var = this.f435397f;
        if (d3Var == null || com.tencent.mm.sdk.platformtools.x8.K0(d3Var.h1())) {
            return;
        }
        Intent intent = new Intent();
        vj.o oVar = this.f435398g;
        intent.putExtra("rawUrl", (oVar == null || !oVar.P0() || (str = this.f435398g.field_appId) == null) ? String.format(f435394J, this.f435397f.h1()) : String.format("https://work.weixin.qq.com/wework_admin/wxPlugins/wwappComplaint?scene=2&ref=wxPluginsWwCorp&complaintsCorpid=%s", str));
        intent.putExtra("showShare", false);
        oq4.l.j(this.f435395d, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public final void j(boolean z16) {
        vf3.f fVar = new vf3.f(this.f435398g.field_username, !z16);
        nt0.n8.e().a(com.tencent.mm.plugin.appbrand.jsapi.finder.p0.CTRL_INDEX, this);
        nt0.n8.e().g(fVar);
        MMActivity mMActivity = this.f435395d;
        this.H = tw4.e1.P(mMActivity, mMActivity.getString(R.string.f46545yv), this.f435395d.getString(R.string.f46576zq), true, true, new v4(this, fVar));
    }

    public final void k(bu0.a0 a0Var) {
        System.currentTimeMillis();
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.r0 r0VarMa = com.tencent.mm.modelavatar.b1.ma();
        if (r0VarMa.q0(a0Var.field_openId) == null) {
            com.tencent.mm.modelavatar.q0 q0Var = new com.tencent.mm.modelavatar.q0();
            q0Var.f66410a = a0Var.field_openId;
            q0Var.f66413d = a0Var.field_headImgUrl;
            q0Var.f66415f = 0;
            q0Var.f66411b = 3;
            r0VarMa.x0(q0Var);
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.b1.aa().b(a0Var.field_openId);
        System.currentTimeMillis();
    }

    public final String l(int i16) {
        MMActivity mMActivity = this.f435395d;
        if (i16 == 0) {
            return mMActivity.getResources().getString(R.string.bjb);
        }
        if (i16 == 1) {
            return mMActivity.getResources().getString(R.string.apa);
        }
        if (i16 == 2) {
            return mMActivity.getResources().getString(R.string.apb);
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ContactWidgetBizInfo", "getVerifyStr, error type %d", Integer.valueOf(i16));
        return mMActivity.getResources().getString(R.string.be6);
    }

    public final void m(boolean z16) {
        MMActivity mMActivity = this.f435395d;
        if (this.f435397f.o2()) {
            try {
                FrameLayout frameLayout = (FrameLayout) mMActivity.findViewById(R.id.l2v);
                if (frameLayout != null) {
                    if (!z16) {
                        if (frameLayout.findViewById(R.id.cax) == null) {
                            LinearLayout linearLayout = (LinearLayout) com.tencent.mm.ui.ad.b(mMActivity).inflate(R.layout.a0f, (ViewGroup) null);
                            TextView textView = (TextView) linearLayout.findViewById(R.id.ccx);
                            textView.setText(mMActivity.getResources().getString(R.string.bdb));
                            textView.setTextColor(mMActivity.getResources().getColor(R.color.f35572fp));
                            textView.setOnClickListener(new a5(this));
                            frameLayout.addView(linearLayout);
                        }
                        frameLayout.setVisibility(0);
                        ((com.tencent.mm.ui.base.preference.h0) this.f435396e).m("contact_info_expose_btn", true);
                        return;
                    }
                    View viewFindViewById = frameLayout.findViewById(R.id.cax);
                    if (viewFindViewById != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(8);
                        Collections.reverse(arrayList);
                        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/ContactWidgetBizInfo", "hideExposeBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/profile/ui/ContactWidgetBizInfo", "hideExposeBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactWidgetBizInfo", "isShowExposeBtn Exception: " + e16.getMessage(), null);
            }
        }
    }

    public final boolean n(int i16) {
        return i16 == 81 || i16 == 92 || i16 == 93 || i16 == 94;
    }

    public final boolean o(String str) {
        try {
            long jU = com.tencent.mm.sdk.platformtools.x8.U(str, 0L);
            if (jU > 0) {
                return jU - (System.currentTimeMillis() / 1000) < 0;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // vo4.a
    public void onActivityResult(int i16, int i17, Intent intent) {
        MMActivity mMActivity = this.f435395d;
        if (mMActivity == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactWidgetBizInfo", "null == context", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetBizInfo", "onActivityResult, requestCode = %d, resultCode = %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 == 1 && i17 == -1 && intent != null) {
            String stringExtra = intent.getStringExtra("be_send_card_name");
            String stringExtra2 = intent.getStringExtra("received_card_name");
            boolean booleanExtra = intent.getBooleanExtra("Is_Chatroom", false);
            String stringExtra3 = intent.getStringExtra("custom_send_text");
            ((b45.u5) p53.s1.a()).ga(stringExtra, stringExtra2, booleanExtra, null);
            ((b45.u5) p53.s1.a()).ma(stringExtra3, stringExtra2);
            com.tencent.mm.ui.widget.snackbar.j.b(mMActivity.getString(R.string.f_p), null, mMActivity, null, null);
        }
    }

    @Override // vo4.a
    public boolean onDetach() {
        BizInfoHeaderPreference bizInfoHeaderPreference = (BizInfoHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) this.f435396e).h("contact_info_header_bizinfo");
        if (bizInfoHeaderPreference == null) {
            return true;
        }
        bizInfoHeaderPreference.W();
        return true;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        f65 f65Var;
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.protobuf.f fVar2;
        f65 f65Var2;
        f65 f65Var3;
        ri riVar;
        com.tencent.mm.protobuf.f fVar3;
        com.tencent.mm.protobuf.f fVar4;
        this.f435414z = false;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.H;
        if (r3Var != null && r3Var.isShowing()) {
            this.H.dismiss();
        }
        g56 g56Var = null;
        if (n1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactWidgetBizInfo", "scene == null", null);
            return;
        }
        nt0.n8.e().s(n1Var.getType(), this);
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactWidgetBizInfo", "scene.getType() = %s", Integer.valueOf(n1Var.getType()));
            return;
        }
        n1Var.getType();
        if (n1Var.getType() == 536) {
            nt0.n8.e().s(536, this);
            p();
            return;
        }
        if (n1Var.getType() == 1363) {
            com.tencent.mm.modelbase.o oVar = ((vf3.e) n1Var).f381397e;
            jp5 jp5Var = (oVar == null || (fVar4 = oVar.f66621b.f66604a) == null) ? null : (jp5) fVar4;
            ip5 ip5Var = (oVar == null || (fVar3 = oVar.f66620a.f66594a) == null) ? null : (ip5) fVar3;
            if (jp5Var == null || (f65Var3 = jp5Var.f402611d) == null || f65Var3.f398833d != 0 || (riVar = jp5Var.f402612e) == null || com.tencent.mm.sdk.platformtools.x8.K0(riVar.f409062d)) {
                if (jp5Var == null || (f65Var2 = jp5Var.f402611d) == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ContactWidgetBizInfo", "willen onSceneEnd err:resp == null", null);
                    return;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ContactWidgetBizInfo", "willen onSceneEnd err:code:%s", Integer.valueOf(f65Var2.f398833d));
                    return;
                }
            }
            if (jp5Var.f402612e == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ContactWidgetBizInfo", "willen onSceneEnd resp.user == null", null);
                return;
            }
            cu0.a0 a0VarX0 = bu0.x2.Ba().x0(jp5Var.f402612e.f409062d);
            if (a0VarX0 == null) {
                a0VarX0 = new cu0.a0();
                a0VarX0.field_userId = jp5Var.f402612e.f409062d;
            }
            ri riVar2 = jp5Var.f402612e;
            a0VarX0.field_userName = riVar2.f409063e;
            a0VarX0.field_brandUserName = ip5Var.f401798d;
            a0VarX0.field_UserVersion = riVar2.f409064f;
            a0VarX0.field_headImageUrl = riVar2.f409065g;
            a0VarX0.field_profileUrl = riVar2.f409066h;
            a0VarX0.field_bitFlag = riVar2.f409067i;
            a0VarX0.field_addMemberUrl = riVar2.f409068m;
            a0VarX0.field_needToUpdate = false;
            if (bu0.x2.Ba().R0(a0VarX0)) {
                return;
            }
            bu0.x2.Ba().insert(a0VarX0);
            return;
        }
        if (n1Var.getType() != 1394) {
            if (n1Var.getType() == 1343) {
                p();
                return;
            } else {
                if (n1Var.getType() == 1228) {
                    p();
                    return;
                }
                return;
            }
        }
        com.tencent.mm.modelbase.o oVar2 = ((vf3.f) n1Var).f381399e;
        f56 f56Var = (oVar2 == null || (fVar2 = oVar2.f66620a.f66594a) == null) ? null : (f56) fVar2;
        if (oVar2 != null && (fVar = oVar2.f66621b.f66604a) != null) {
            g56Var = (g56) fVar;
        }
        if (g56Var == null || (f65Var = g56Var.f399650d) == null || f65Var.f398833d != 0) {
            if (g56Var == null || g56Var.f399650d == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ContactWidgetBizInfo", "chuangchen onSceneEnd type:%s, err:resp == null", Integer.valueOf(n1Var.getType()));
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ContactWidgetBizInfo", "chuangchen onSceneEnd type:%s, err:code:%s", Integer.valueOf(n1Var.getType()), Integer.valueOf(g56Var.f399650d.f398833d));
                return;
            }
        }
        if (!(!f56Var.f398809e)) {
            vj.o oVar3 = this.f435398g;
            oVar3.field_brandFlag |= 1;
            f(oVar3, true);
            ((com.tencent.mm.storage.q3) nt0.n8.b().s()).k(oVar3.field_username);
            if (((com.tencent.mm.storage.q3) nt0.n8.b().s()).u(oVar3.field_enterpriseFather) <= 0) {
                ((com.tencent.mm.storage.q3) nt0.n8.b().s()).k(oVar3.field_enterpriseFather);
                return;
            } else {
                nt0.n8.b().l().b(oVar3.field_enterpriseFather);
                return;
            }
        }
        vj.o oVar4 = this.f435398g;
        oVar4.field_brandFlag &= -2;
        f(oVar4, true);
        if (((com.tencent.mm.storage.q3) nt0.n8.b().s()).p(oVar4.field_username) == null) {
            com.tencent.mm.storage.p3 p3Var = new com.tencent.mm.storage.p3(oVar4.field_username);
            String strG0 = this.f435398g.G0();
            if (strG0 == null) {
                strG0 = "";
            }
            p3Var.W1(strG0);
            com.tencent.mm.storage.i8 i8VarB6 = ((com.tencent.mm.storage.k8) nt0.n8.b().v()).b6(oVar4.field_username);
            if (i8VarB6 != null) {
                ((com.tencent.mm.storage.q3) nt0.n8.b().s()).I(p3Var);
                ((com.tencent.mm.storage.q3) nt0.n8.b().s()).c0(i8VarB6);
            } else {
                p3Var.i2();
                ((com.tencent.mm.storage.q3) nt0.n8.b().s()).I(p3Var);
            }
        }
        if (((com.tencent.mm.storage.q3) nt0.n8.b().s()).p(oVar4.field_enterpriseFather) != null) {
            nt0.n8.b().l().b(oVar4.field_enterpriseFather);
            return;
        }
        com.tencent.mm.storage.p3 p3Var2 = new com.tencent.mm.storage.p3(oVar4.field_enterpriseFather);
        p3Var2.i2();
        ((com.tencent.mm.storage.q3) nt0.n8.b().s()).I(p3Var2);
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x06a8  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x073e  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0768  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0929  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x09d6  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0a12  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0beb  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0d36  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p() throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 3505
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yf3.b5.p():void");
    }

    public final void q() {
        com.tencent.mm.storage.d3 d3Var = this.f435397f;
        if (d3Var == null || !d3Var.u2() || com.tencent.mm.storage.d3.q4(this.f435397f.h1()) || nt0.b2.Z(this.f435397f.h1())) {
            ((com.tencent.mm.ui.base.preference.h0) this.f435396e).m("contact_is_mute", true);
            com.tencent.mm.storage.d3 d3Var2 = this.f435397f;
            if (d3Var2 == null || d3Var2.u2() || !n(this.f435402n)) {
                ((com.tencent.mm.ui.base.preference.h0) this.f435396e).m("contact_info_expose_btn", true);
                m(true);
            } else {
                ((com.tencent.mm.ui.base.preference.h0) this.f435396e).m("contact_info_expose_btn", false);
                m(false);
            }
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f435396e).m("contact_is_mute", false);
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f435396e).m("contact_info_verifyuser_weibo", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f435396e).m("contact_info_subscribe_bizinfo", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f435396e).m("contact_info_template_recv", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f435396e).m("contact_info_locate", true);
        if (this.f435408t) {
            ((com.tencent.mm.ui.base.preference.h0) this.f435396e).m("contact_info_biz_add", true);
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f435396e).m("contact_info_time_expired", true);
        }
        com.tencent.mm.storage.d3 d3Var3 = this.f435397f;
        if (d3Var3 == null || !((com.tencent.mm.storage.d3.c4(d3Var3.h1()) || nt0.b2.Z(this.f435397f.h1())) && this.f435397f.u2())) {
            ((com.tencent.mm.ui.base.preference.h0) this.f435396e).m("contact_info_biz_go_chatting", true);
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f435396e).m("contact_info_biz_go_chatting", false);
        }
        if (nt0.b2.Z(this.f435397f.h1())) {
            ((com.tencent.mm.ui.base.preference.h0) this.f435396e).m("contact_info_user_desc", true);
        }
    }

    public final void r(int i16, String str) {
        int i17;
        String str2;
        Bundle bundle = this.E;
        if (bundle != null) {
            int i18 = this.f435402n;
            if (i18 == 39 || i18 == 56 || i18 == 35 || i18 == 87 || i18 == 88 || i18 == 89 || i18 == 85) {
                if (this.f435397f == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetBizInfo", "contact is null.", null);
                    return;
                }
                String string = bundle.getString("Contact_Ext_Args_Search_Id");
                String string2 = this.E.getString("Contact_Ext_Args_Query_String");
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                if (string2 == null) {
                    string2 = "";
                }
                int i19 = this.E.getInt("Contact_Ext_Args_Index");
                int i26 = this.f435402n;
                if (i26 == 35) {
                    i17 = 1;
                } else if (i26 != 85) {
                    switch (i26) {
                        case 87:
                            i17 = 2;
                            break;
                        case TPCodecParamers.TP_PROFILE_H264_EXTENDED /* 88 */:
                            i17 = 3;
                            break;
                        case PlayerException.EXCEPTION_IN_CHECK_STATE /* 89 */:
                            i17 = 4;
                            break;
                        default:
                            i17 = 0;
                            break;
                    }
                } else {
                    i17 = 5;
                }
                String string3 = this.E.getString("Contact_Ext_Extra_Params");
                if (string3 == null) {
                    string3 = "";
                }
                StringBuilder sb6 = new StringBuilder();
                sb6.append(string2);
                sb6.append(",");
                sb6.append(i16);
                sb6.append(",");
                String strH1 = this.f435397f.h1();
                sb6.append(strH1 != null ? strH1 : "");
                sb6.append(",");
                sb6.append(i19);
                sb6.append(",");
                sb6.append(System.currentTimeMillis() / 1000);
                sb6.append(",");
                sb6.append(string);
                sb6.append(",");
                sb6.append(i17);
                String string4 = sb6.toString();
                if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    str2 = string4 + ",," + string3;
                } else {
                    str2 = string4 + "," + str + "," + string3;
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10866, str2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void s(java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yf3.b5.s(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t(boolean r4) {
        /*
            r3 = this;
            com.tencent.mm.storage.d3 r0 = r3.f435397f
            if (r0 == 0) goto L3e
            com.tencent.mm.ui.MMActivity r0 = r3.f435395d
            if (r0 == 0) goto L2d
            if (r4 == 0) goto L28
            java.lang.Class<yt.u2> r1 = yt.u2.class
            bv4.m r1 = bv4.n0.c(r1)
            yt.u2 r1 = (yt.u2) r1
            com.tencent.mm.storage.d3 r2 = r3.f435397f
            java.lang.String r2 = r2.h1()
            xt.o r1 = (xt.o) r1
            r1.getClass()
            boolean r1 = bu0.z.f(r2)
            if (r1 != 0) goto L28
            r1 = 0
            r0.setTitleMuteIconVisibility(r1)
            goto L2d
        L28:
            r1 = 8
            r0.setTitleMuteIconVisibility(r1)
        L2d:
            com.tencent.mm.ui.base.preference.r r0 = r3.f435396e
            java.lang.String r1 = "contact_is_mute"
            com.tencent.mm.ui.base.preference.h0 r0 = (com.tencent.mm.ui.base.preference.h0) r0
            com.tencent.mm.ui.base.preference.Preference r0 = r0.h(r1)
            com.tencent.mm.ui.base.preference.CheckBoxPreference r0 = (com.tencent.mm.ui.base.preference.CheckBoxPreference) r0
            if (r0 == 0) goto L3e
            r0.W(r4)
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: yf3.b5.t(boolean):void");
    }

    public final void u() {
        if (this.B == null) {
            StringBuilder sb6 = new StringBuilder();
            MMActivity mMActivity = this.f435395d;
            sb6.append(mMActivity.getPackageName());
            sb6.append("_preferences");
            this.B = mMActivity.getSharedPreferences(sb6.toString(), 0);
        }
        if (this.C != null) {
            if (this.f435397f != null) {
                this.B.edit().putBoolean("biz_placed_to_the_top", this.f435397f.z2()).commit();
            } else {
                this.B.edit().putBoolean("biz_placed_to_the_top", false).commit();
            }
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f435396e).notifyDataSetChanged();
    }
}
