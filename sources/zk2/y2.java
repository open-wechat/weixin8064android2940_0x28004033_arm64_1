package zk2;

import com.tencent.mm.plugin.finder.view.FinderLiveShoppingCouponView;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;
import wq4.cz1;

/* loaded from: classes3.dex */
public final class y2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ MMActivity f445876d;

    /* renamed from: e */
    public final /* synthetic */ qd2.k0 f445877e;

    /* renamed from: f */
    public final /* synthetic */ FinderLiveShoppingCouponView f445878f;

    /* renamed from: g */
    public final /* synthetic */ m3 f445879g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(MMActivity mMActivity, qd2.k0 k0Var, FinderLiveShoppingCouponView finderLiveShoppingCouponView, m3 m3Var) {
        super(2);
        this.f445876d = mMActivity;
        this.f445877e = k0Var;
        this.f445878f = finderLiveShoppingCouponView;
        this.f445879g = m3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        cz1 cz1Var = (cz1) obj2;
        md2.k4 k4Var = md2.k4.f304092a;
        MMActivity mMActivity = this.f445876d;
        k4Var.g3(mMActivity, false);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.hc((yc2.p0) mVarC, yc2.u3.f434622s, this.f445877e, zBooleanValue ? "0" : "1", null, 8, null);
        String string = cz1Var != null ? cz1Var.getString(2) : null;
        int integer = cz1Var != null ? cz1Var.getInteger(3) : 0;
        Integer numValueOf = cz1Var != null ? Integer.valueOf(cz1Var.getInteger(4)) : null;
        qd2.k0 k0Var = this.f445877e;
        k0Var.j(string, integer, numValueOf, 0);
        FinderLiveShoppingCouponView finderLiveShoppingCouponView = this.f445878f;
        if (finderLiveShoppingCouponView != null) {
            finderLiveShoppingCouponView.c(k0Var, this.f445879g.d(), false);
        }
        if (zBooleanValue) {
            k0Var.i(mMActivity);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "receive coupon failed", null);
        }
        return oh5.f0.f319900a;
    }
}
