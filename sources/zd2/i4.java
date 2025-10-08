package zd2;

import dz0.ra;
import qb2.nc;

/* loaded from: classes3.dex */
public final class i4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f443840d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xi0.a f443841e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f443842f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4(k4 k4Var, xi0.a aVar, di5.l lVar) {
        super(1);
        this.f443840d = k4Var;
        this.f443841e = aVar;
        this.f443842f = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        com.tencent.mm.sdk.platformtools.m2.j("LiveMicIntercomSlice", "startTrtcEnterRoom errCode: " + iIntValue, null);
        k4 k4Var = this.f443840d;
        if (iIntValue >= 0) {
            ((f12.d1) ((ra) bv4.n0.c(ra.class))).aa(k4Var.f443727d, 1);
            xi0.g gVar = xi0.k.f423962a;
            if (gVar != null) {
                gVar.onAcceptLiveMic(this.f443841e);
            }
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
            nc ncVar = nc.f334681a;
            ncVar.i0();
            k4 k4Var2 = (k4) ncVar.i(k4.class);
            if (k4Var2 != null) {
                k4Var2.f443884r = true;
            }
        } else {
            ((f12.d1) ((ra) bv4.n0.c(ra.class))).fa(iIntValue, ((x0) k4Var.business(x0.class)).f444316p.f411181q, ((x0) k4Var.business(x0.class)).f444317q.getLong(0));
        }
        this.f443842f.invoke(Boolean.valueOf(iIntValue >= 0));
        return oh5.f0.f319900a;
    }
}
