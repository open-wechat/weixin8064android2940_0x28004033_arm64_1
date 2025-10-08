package y92;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import tw4.u7;

/* loaded from: classes3.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f433186d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(x0 x0Var) {
        super(1);
        this.f433186d = x0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        n92.c cVar;
        ei0.v0 v0VarH;
        if (((Boolean) obj).booleanValue()) {
            x0 x0Var = this.f433186d;
            int i16 = x0Var.M;
            if (i16 != x0Var.N) {
                boolean zY = ah0.v.y(i16, TPMediaCodecProfileLevel.HEVCMainTierLevel62);
                Context context = x0Var.f111497e;
                if (zY) {
                    u7.i(context, context.getResources().getString(R.string.mmp), R.raw.icons_outlined_done);
                } else if (ah0.v.y(x0Var.M, 16384)) {
                    u7.i(context, context.getResources().getString(R.string.dne), R.raw.icons_outlined_done);
                } else if (ah0.v.y(x0Var.M, 64) && !ah0.v.y(x0Var.M, TPMediaCodecProfileLevel.HEVCMainTierLevel62)) {
                    u7.i(context, context.getResources().getString(R.string.f47502dn5), R.raw.icons_outlined_done);
                } else if (!ah0.v.y(x0Var.M, TPMediaCodecProfileLevel.HEVCMainTierLevel62) && !ah0.v.y(x0Var.M, 16384) && !ah0.v.y(x0Var.M, 64)) {
                    u7.i(context, context.getResources().getString(R.string.mkc), R.raw.icons_outlined_done);
                }
            }
            super/*com.tencent.mm.plugin.finder.live.widget.d0*/.H();
            if (((zd2.v0) ((y62.n2) x0Var.f433217J).a().a(zd2.v0.class)).W4() && (cVar = x0Var.K) != null && (v0VarH = cVar.h()) != null) {
                v0VarH.H0(false);
            }
        }
        return oh5.f0.f319900a;
    }
}
