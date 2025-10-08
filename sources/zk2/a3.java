package zk2;

import android.content.Context;
import com.tencent.mm.plugin.finder.view.FinderLiveShoppingCouponView;
import com.tencent.mm.ui.MMActivity;
import java.util.LinkedList;
import org.json.JSONException;
import qb2.dd;

/* loaded from: classes3.dex */
public final class a3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f445383d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f445384e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m3 f445385f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ tb2.e f445386g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ qd2.k0 f445387h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(Context context, boolean z16, m3 m3Var, tb2.e eVar, qd2.k0 k0Var) {
        super(0);
        this.f445383d = context;
        this.f445384e = z16;
        this.f445385f = m3Var;
        this.f445386g = eVar;
        this.f445387h = k0Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        md2.k4 k4Var = md2.k4.f304092a;
        Context context = this.f445383d;
        k4Var.g3(context, false);
        boolean z16 = this.f445384e;
        m3 m3Var = this.f445385f;
        if (z16) {
            MMActivity mMActivity = (MMActivity) context;
            FinderLiveShoppingCouponView couponView = m3Var.getCouponView();
            qd2.k0 k0Var = this.f445387h;
            int integer = k0Var.f335598v.getInteger(21);
            aj0.c cVar = m3Var.f445657e;
            if (integer == 1) {
                tb2.e eVar = m3Var.R;
                zd2.c6 c6Var = eVar != null ? (zd2.c6) eVar.a(zd2.c6.class) : null;
                if (c6Var != null) {
                    String string = k0Var.f335598v.getString(20);
                    c6Var.V = string != null ? string : "";
                }
                aj0.c.e(cVar, aj0.b.f3747d2, null, 2, null);
                bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                yc2.p0.hc((yc2.p0) mVarC, yc2.u3.f434622s, k0Var, "0", null, 8, null);
            } else if (integer == 2) {
                k4Var.g3(mMActivity, true);
                dd ddVarV0 = m3Var.f445659g.V0();
                if (ddVarV0 != null) {
                    LinkedList linkedList = new LinkedList();
                    String str = k0Var.f335600x;
                    linkedList.add(str != null ? str : "");
                    ((qb2.e4) ddVarV0).h0(mMActivity, linkedList, true, new y2(mMActivity, k0Var, couponView, m3Var));
                }
            } else if (integer == 3) {
                aj0.c.e(cVar, aj0.b.Z1, null, 2, null);
                bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                yc2.p0.hc((yc2.p0) mVarC2, yc2.u3.f434622s, k0Var, "0", null, 8, null);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.s(m3Var.f445660h, "get shop shelf failed", null);
        }
        return oh5.f0.f319900a;
    }
}
