package yf3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import ht4.x0;
import vo4.a;

/* loaded from: classes7.dex */
public class b6 implements a, x0 {

    /* renamed from: g, reason: collision with root package name */
    public static boolean f435415g;

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f435416d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f435417e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.storage.d3 f435418f;

    public b6(Context context) {
        this.f435417e = context;
    }

    public static void a(Context context) {
        f435415g = false;
        nt0.g9.h("medianote", new a6(tw4.e1.P(context, context.getString(R.string.f46545yv), context.getString(R.string.f46576zq), true, true, new z5())));
        ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
        com.tencent.mm.modelsimple.h1.L("medianote", 15);
        ((com.tencent.mm.storage.q3) nt0.n8.b().s()).k("medianote");
    }

    public static void d(boolean z16) {
        int iQ = nt0.w1.q();
        nt0.n8.b().q().w(7, Integer.valueOf(z16 ? iQ | 16384 : iQ & (-16385)));
        ((lv0.b0) nt0.n8.b().x()).f(new lv0.o(13, z16 ? 1 : 2));
    }

    public static void e(Context context, boolean z16, com.tencent.mm.ui.r9 r9Var) {
        ((rd5.t0) rd5.t0.f344539d).j(new y5(tw4.e1.P(context, context.getString(R.string.f46545yv), context.getString(z16 ? R.string.iwq : R.string.iww), true, true, null), new x5(z16, context, r9Var)), 1500L);
    }

    @Override // vo4.a
    public boolean R(com.tencent.mm.ui.base.preference.r rVar, com.tencent.mm.storage.d3 d3Var, boolean z16, int i16) {
        nh5.a.g(null, rVar != null);
        nh5.a.g(null, d3Var != null);
        nh5.a.g(null, com.tencent.mm.storage.d3.X3(d3Var.h1()));
        nt0.n8.b().q().a(this);
        this.f435418f = d3Var;
        this.f435416d = rVar;
        ((com.tencent.mm.ui.base.preference.h0) rVar).g(R.xml.f50371v);
        f();
        return true;
    }

    @Override // vo4.a
    public boolean b(String str) {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if ((str == null ? "" : str).length() <= 0) {
            return false;
        }
        boolean zEquals = str.equals("contact_info_medianote_view");
        Context context = this.f435417e;
        if (zEquals) {
            Intent intent = new Intent();
            intent.putExtra("Chat_User", "medianote");
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.h(intent, context);
            ((f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).Ca();
            return true;
        }
        if (str.equals("contact_info_medianote_sync_to_qqmail")) {
            if (nt0.w1.t()) {
                d(((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f435416d).h(str)).V());
            } else {
                tw4.e1.n(context, R.string.f46935bf0, R.string.bez, new u5(this), null);
                f();
            }
            return true;
        }
        if (str.equals("contact_info_medianote_clear_data")) {
            Context context2 = this.f435417e;
            tw4.e1.z(context2, context2.getString(R.string.bcu), "", context.getString(R.string.f46324sl), context.getString(R.string.f46319sg), new v5(this), null);
            return true;
        }
        if (str.equals("contact_info_medianote_install")) {
            e(context, true, null);
            return true;
        }
        if (!str.equals("contact_info_medianote_uninstall")) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactWidgetMediaNote", "handleEvent : unExpected key = ".concat(str), null);
            return false;
        }
        Context context3 = this.f435417e;
        tw4.e1.z(context3, context3.getString(R.string.iws), "", context.getString(R.string.f46324sl), context.getString(R.string.f46319sg), new w5(this), null);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009d  */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f() {
        /*
            r9 = this;
            int r0 = nt0.w1.o()
            r0 = r0 & 16
            r1 = 0
            r2 = 1
            if (r0 != 0) goto Lc
            r0 = r2
            goto Ld
        Lc:
            r0 = r1
        Ld:
            int r3 = nt0.w1.q()
            boolean r4 = nt0.w1.t()
            if (r4 != 0) goto L2e
            r4 = r3 & 16384(0x4000, float:2.2959E-41)
            if (r4 == 0) goto L34
            r3 = r3 & (-16385(0xffffffffffffbfff, float:NaN))
            nt0.e r4 = nt0.n8.b()
            com.tencent.mm.storage.r2 r4 = r4.q()
            r5 = 7
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4.w(r5, r3)
            goto L34
        L2e:
            r3 = r3 & 16384(0x4000, float:2.2959E-41)
            if (r3 == 0) goto L34
            r3 = r2
            goto L35
        L34:
            r3 = r1
        L35:
            com.tencent.mm.ui.base.preference.r r4 = r9.f435416d
            java.lang.String r5 = "contact_info_header_helper"
            com.tencent.mm.ui.base.preference.h0 r4 = (com.tencent.mm.ui.base.preference.h0) r4
            com.tencent.mm.ui.base.preference.Preference r4 = r4.h(r5)
            com.tencent.mm.pluginsdk.ui.preference.HelperHeaderPreference r4 = (com.tencent.mm.pluginsdk.ui.preference.HelperHeaderPreference) r4
            com.tencent.mm.storage.d3 r5 = r9.f435418f
            java.lang.String r5 = r5.h1()
            com.tencent.mm.storage.d3 r6 = r9.f435418f
            java.lang.String r6 = r6.l2()
            android.content.Context r7 = r9.f435417e
            r8 = 2131759352(0x7f1010f8, float:1.9149694E38)
            java.lang.String r7 = r7.getString(r8)
            r4.T(r5, r6, r7)
            r4.V(r0)
            com.tencent.mm.ui.base.preference.r r4 = r9.f435416d
            java.lang.String r5 = "contact_info_medianote_install"
            com.tencent.mm.ui.base.preference.h0 r4 = (com.tencent.mm.ui.base.preference.h0) r4
            r4.m(r5, r0)
            com.tencent.mm.ui.base.preference.r r4 = r9.f435416d
            r5 = r0 ^ 1
            com.tencent.mm.ui.base.preference.h0 r4 = (com.tencent.mm.ui.base.preference.h0) r4
            java.lang.String r6 = "contact_info_medianote_view"
            r4.m(r6, r5)
            if (r0 == 0) goto L9d
            boolean r4 = nt0.w1.t()
            if (r4 != 0) goto L9d
            java.lang.Class<eo4.e> r4 = eo4.e.class
            wg0.a r4 = rg0.j1.s(r4)
            eo4.e r4 = (eo4.e) r4
            com.tencent.mm.plugin.zero.a r4 = (com.tencent.mm.plugin.zero.a) r4
            ho.j r4 = r4.b()
            java.lang.String r5 = "BindQQSwitch"
            java.lang.String r4 = r4.d(r5)
            int r4 = com.tencent.mm.sdk.platformtools.x8.O(r4, r2)
            if (r4 != r2) goto L93
            r1 = r2
        L93:
            r4 = 0
            java.lang.String r5 = "MicroMsg.ContactWidgetMediaNote"
            java.lang.String r6 = "summerqq BindQQSwitch off"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r6, r4)
            goto L9e
        L9d:
            r1 = r0
        L9e:
            com.tencent.mm.ui.base.preference.r r4 = r9.f435416d
            r1 = r1 ^ r2
            com.tencent.mm.ui.base.preference.h0 r4 = (com.tencent.mm.ui.base.preference.h0) r4
            java.lang.String r5 = "contact_info_medianote_sync_to_qqmail"
            r4.m(r5, r1)
            com.tencent.mm.ui.base.preference.r r1 = r9.f435416d
            r4 = r0 ^ 1
            com.tencent.mm.ui.base.preference.h0 r1 = (com.tencent.mm.ui.base.preference.h0) r1
            java.lang.String r6 = "contact_info_medianote_clear_data"
            r1.m(r6, r4)
            com.tencent.mm.ui.base.preference.r r1 = r9.f435416d
            r0 = r0 ^ r2
            com.tencent.mm.ui.base.preference.h0 r1 = (com.tencent.mm.ui.base.preference.h0) r1
            java.lang.String r2 = "contact_info_medianote_uninstall"
            r1.m(r2, r0)
            com.tencent.mm.ui.base.preference.r r0 = r9.f435416d
            com.tencent.mm.ui.base.preference.h0 r0 = (com.tencent.mm.ui.base.preference.h0) r0
            com.tencent.mm.ui.base.preference.Preference r0 = r0.h(r5)
            com.tencent.mm.ui.base.preference.CheckBoxPreference r0 = (com.tencent.mm.ui.base.preference.CheckBoxPreference) r0
            r0.W(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: yf3.b6.f():void");
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        int iO1 = com.tencent.mm.sdk.platformtools.x8.o1(obj, 0);
        if (y0Var != nt0.n8.b().q() || iO1 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactWidgetMediaNote", "onNotifyChange error obj:%d stg:%s", Integer.valueOf(iO1), y0Var);
        } else if (iO1 == 40 || iO1 == 34 || iO1 == 7) {
            f();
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
