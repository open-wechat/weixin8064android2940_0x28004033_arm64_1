package yf3;

import android.content.Intent;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.profile.ui.RecommendDeleteContactUI;
import mx4.a;

/* loaded from: classes3.dex */
public final class eb extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ RecommendDeleteContactUI f435521d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb(RecommendDeleteContactUI recommendDeleteContactUI) {
        super(1);
        this.f435521d = recommendDeleteContactUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a viewModel = (a) obj;
        kotlin.jvm.internal.o.g(viewModel, "viewModel");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecommendDeleteContactUI", "itemClickListener:" + viewModel.f307682d + ' ' + viewModel.f307684f + ' ', null);
        Intent intent = new Intent();
        intent.putExtra("Contact_User", viewModel.f307682d);
        RecommendDeleteContactUI recommendDeleteContactUI = this.f435521d;
        oq4.l.n(recommendDeleteContactUI.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, 1);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        int i16 = RecommendDeleteContactUI.B;
        ((kq1.a) vVar).yc("infrequentcontactsortpage_contact_info_button", "view_clk", ph5.c1.j(new oh5.l("contacts_max_limit_sort_sessionid", recommendDeleteContactUI.N6()), new oh5.l("infrequentcontactsortpage_sessionid", recommendDeleteContactUI.f145040z), new oh5.l("wx_username", viewModel.f307682d)), 32337);
        return oh5.f0.f319900a;
    }
}
