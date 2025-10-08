package yj2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import x52.nl;
import zd2.q1;
import zd2.t1;
import zd2.u1;
import zd2.v1;

/* loaded from: classes14.dex */
public final class d0 {
    public d0(kotlin.jvm.internal.i iVar) {
    }

    public final e0 a(boolean z16, q1 q1Var, int i16) {
        if (q1Var == null) {
            m2.e("MicroMsg.LiveDanmakuConfig", "createLiveDanmakuConfig fail,baseConfig is null!", null);
            return null;
        }
        int iOrdinal = q1Var.f444008a.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return z16 ? new e0(x.f437376a, new y(), b(q1Var, ((Number) ((oh5.n) e0.f437304e).getValue()).intValue(), i16)) : new e0(z.f437383a, new a0(), b(q1Var, ((Number) ((oh5.n) e0.f437304e).getValue()).intValue(), i16));
            }
            throw new oh5.j();
        }
        if (!z16) {
            return null;
        }
        v vVar = v.f437373a;
        w wVar = new w();
        vo.a aVar = new vo.a();
        aVar.f385201a = i16;
        aVar.f385202b = i16;
        aVar.f385203c = 6500;
        aVar.f385204d = 12000;
        aVar.f385205e = 0;
        aVar.f385206f = 0;
        aVar.f385211k = a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.c8);
        aVar.f385209i = 1;
        aVar.f385218r = nk.b(a3.f181960a).x;
        aVar.f385219s = nk.b(a3.f181960a).y;
        return new e0(vVar, wVar, aVar);
    }

    public final vo.a b(q1 q1Var, int i16, int i17) throws Resources.NotFoundException {
        oh5.o oVar;
        float f16;
        vo.a aVar = new vo.a();
        d0 d0Var = e0.f437303d;
        t1 range = q1Var.f444010c.f444047a;
        kotlin.jvm.internal.o.g(range, "range");
        int i18 = nk.b(a3.f181960a).y;
        int dimensionPixelOffset = a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.cn);
        int dimensionPixelOffset2 = a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.dv);
        int dimensionPixelOffset3 = a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.cs);
        int iFloor = (int) Math.floor((i18 - a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.d7)) / (dimensionPixelOffset3 + dimensionPixelOffset2));
        if (iFloor < 3) {
            iFloor = 3;
        }
        int i19 = ((i18 - (dimensionPixelOffset - dimensionPixelOffset2)) - (iFloor * dimensionPixelOffset3)) / iFloor;
        if (i19 >= dimensionPixelOffset2) {
            dimensionPixelOffset2 = i19;
        }
        int i26 = dimensionPixelOffset3 + dimensionPixelOffset2;
        int iOrdinal = range.ordinal();
        if (iOrdinal == 0) {
            int i27 = dimensionPixelOffset2 / 2;
            oVar = new oh5.o(3, Integer.valueOf(i27), Integer.valueOf(dimensionPixelOffset - i27));
        } else if (iOrdinal == 1) {
            int iCeil = (int) Math.ceil(((i18 / 2.0f) - a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.cn)) / i26);
            int i28 = dimensionPixelOffset2 / 2;
            oVar = new oh5.o(Integer.valueOf(iCeil >= 3 ? iCeil : 3), Integer.valueOf(i28), Integer.valueOf(dimensionPixelOffset - i28));
        } else {
            if (iOrdinal != 2) {
                throw new oh5.j();
            }
            int i29 = dimensionPixelOffset2 / 2;
            oVar = new oh5.o(Integer.valueOf(iFloor), Integer.valueOf(i29), Integer.valueOf(dimensionPixelOffset - i29));
        }
        aVar.f385201a = i17;
        aVar.f385202b = ((Number) oVar.f319915d).intValue();
        aVar.f385203c = 6500;
        u1 u1Var = q1Var.f444011d;
        aVar.f385204d = u1Var.f444110a;
        aVar.f385205e = u1Var.f444111b;
        aVar.f385206f = 0;
        aVar.f385211k = ((Number) oVar.f319916e).intValue();
        aVar.f385210j = ((Number) oVar.f319917f).intValue();
        v1 trans = q1Var.f444010c.f444048b;
        kotlin.jvm.internal.o.g(trans, "trans");
        int iOrdinal2 = trans.ordinal();
        if (iOrdinal2 == 0) {
            f16 = 1.0f;
        } else if (iOrdinal2 == 1) {
            f16 = 0.8f;
        } else {
            if (iOrdinal2 != 2) {
                throw new oh5.j();
            }
            f16 = 0.5f;
        }
        aVar.f385208h = f16;
        aVar.f385209i = i16;
        aVar.f385212l = true;
        aVar.f385213m = true;
        aVar.f385214n = true;
        nl nlVar = nl.f420402a;
        aVar.f385215o = ((Number) nl.f420406a3.p()).intValue() == 1;
        aVar.f385216p = ((Boolean) ((oh5.n) e0.f437305f).getValue()).booleanValue();
        aVar.f385217q = true;
        aVar.f385218r = nk.b(a3.f181960a).x;
        aVar.f385219s = nk.b(a3.f181960a).y;
        return aVar;
    }
}
