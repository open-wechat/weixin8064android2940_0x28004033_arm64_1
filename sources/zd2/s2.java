package zd2;

import dz0.ra;
import java.util.HashMap;
import qb2.nc;
import wq4.za1;

/* loaded from: classes3.dex */
public final class s2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ tb2.e f444068d;

    /* renamed from: e */
    public final /* synthetic */ String f444069e;

    /* renamed from: f */
    public final /* synthetic */ d4 f444070f;

    /* renamed from: g */
    public final /* synthetic */ za1 f444071g;

    /* renamed from: h */
    public final /* synthetic */ xi0.a f444072h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(tb2.e eVar, String str, d4 d4Var, za1 za1Var, xi0.a aVar) {
        super(1);
        this.f444068d = eVar;
        this.f444069e = str;
        this.f444070f = d4Var;
        this.f444071g = za1Var;
        this.f444072h = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        HashMap map = ((d4) this.f444068d.a(d4.class)).f443690J;
        String str = this.f444069e;
        Integer num = (Integer) map.get(str);
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", "receive accept audience mic msg  enterRoomResp: " + iIntValue + " linkState: " + num, null);
        if (num != null && num.intValue() == 3) {
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", "seesionId:" + str + " has closed. skip this accept.", null);
        } else {
            d4 d4Var = this.f444070f;
            if (iIntValue >= 0) {
                ((f12.d1) ((ra) bv4.n0.c(ra.class))).aa(d4Var.f443727d, this.f444071g.getInteger(1));
                d4Var.r4(this.f444072h);
                ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
                ei0.v0 v0Var = nc.f334685c;
                if (v0Var != null) {
                    v0Var.a0(false);
                }
                ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
                ei0.v0 v0Var2 = nc.f334685c;
                if (v0Var2 != null) {
                    v0Var2.Z(false);
                }
                ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
                nc.f334681a.i0();
                ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
                ei0.v0 v0Var3 = nc.f334685c;
                if (v0Var3 != null) {
                    v0Var3.A(((x0) d4Var.business(x0.class)).N3());
                }
            } else {
                ((f12.d1) ((ra) bv4.n0.c(ra.class))).fa(iIntValue, ((x0) d4Var.business(x0.class)).f444316p.f411181q, ((x0) d4Var.business(x0.class)).f444317q.getLong(0));
            }
        }
        return oh5.f0.f319900a;
    }
}
