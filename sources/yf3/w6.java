package yf3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.pluginsdk.ui.preference.HelperHeaderPreference;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import ht4.x0;
import vo4.a;

/* loaded from: classes7.dex */
public class w6 implements a, x0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f436046d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f436047e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.storage.d3 f436048f;

    public w6(Context context) {
        this.f436047e = context;
    }

    public static void a(Context context, boolean z16, com.tencent.mm.ui.r9 r9Var) {
        ((rd5.t0) rd5.t0.f344539d).j(new v6(tw4.e1.P(context, context.getString(R.string.f46545yv), context.getString(z16 ? R.string.iwq : R.string.iww), true, true, null), new u6(z16, r9Var)), 1500L);
    }

    @Override // vo4.a
    public boolean R(com.tencent.mm.ui.base.preference.r rVar, com.tencent.mm.storage.d3 d3Var, boolean z16, int i16) {
        boolean z17 = false;
        nh5.a.g(null, rVar != null);
        nh5.a.g(null, d3Var != null);
        String strH1 = d3Var.h1();
        if (strH1 != null && strH1.equalsIgnoreCase("voiceinputapp")) {
            z17 = true;
        }
        nh5.a.g(null, z17);
        nt0.n8.b().q().a(this);
        this.f436048f = d3Var;
        this.f436046d = rVar;
        ((com.tencent.mm.ui.base.preference.h0) rVar).g(R.xml.f50380a3);
        d();
        return true;
    }

    @Override // vo4.a
    public boolean b(String str) {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if ((str == null ? "" : str).length() <= 0) {
            return false;
        }
        boolean zEquals = str.equals("contact_info_voiceinput_install");
        Context context = this.f436047e;
        if (zEquals) {
            a(context, true, null);
            return true;
        }
        if (!str.equals("contact_info_voiceinput_uninstall")) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactWidgetVoiceInput", "handleEvent : unExpected key = ".concat(str), null);
            return false;
        }
        Context context2 = this.f436047e;
        tw4.e1.z(context2, context2.getString(R.string.iws), "", context.getString(R.string.f46324sl), context.getString(R.string.f46319sg), new t6(this), null);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    public final void d() {
        ?? r06 = (nt0.w1.o() & TPMediaCodecProfileLevel.HEVCHighTierLevel62) == 0 ? 1 : 0;
        HelperHeaderPreference helperHeaderPreference = (HelperHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) this.f436046d).h("contact_info_header_helper");
        helperHeaderPreference.T(this.f436048f.h1(), this.f436048f.l2(), this.f436047e.getString(R.string.bje));
        helperHeaderPreference.V(r06);
        ((com.tencent.mm.ui.base.preference.h0) this.f436046d).m("contact_info_voiceinput_install", r06);
        ((com.tencent.mm.ui.base.preference.h0) this.f436046d).m("contact_info_voiceinput_uninstall", r06 ^ 1);
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        int iO1 = com.tencent.mm.sdk.platformtools.x8.o1(obj, 0);
        if (y0Var != nt0.n8.b().q() || iO1 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactWidgetVoiceInput", "onNotifyChange error obj:%d stg:%s", Integer.valueOf(iO1), y0Var);
        } else if (iO1 == 40 || iO1 == 34 || iO1 == 7) {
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
