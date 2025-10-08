package zk2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.live.plugin.a80;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveProductPairingTagView;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import dz0.pa;
import java.util.ArrayList;
import qb2.nc;
import wq4.f14;
import wq4.ws4;
import wq4.xs4;

/* loaded from: classes3.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xs4 f445792d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveProductPairingTagView f445793e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ws4 f445794f;

    public t(xs4 xs4Var, FinderLiveProductPairingTagView finderLiveProductPairingTagView, ws4 ws4Var) {
        this.f445792d = xs4Var;
        this.f445793e = finderLiveProductPairingTagView;
        this.f445794f = ws4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        a80 a80Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/view/FinderLiveProductPairingTagView$bind$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        xs4 xs4Var = this.f445792d;
        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) xs4Var.getCustom(4);
        if (finderJumpInfo != null) {
            nc ncVar = nc.f334681a;
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
            if (k0Var != null && (a80Var = (a80) k0Var.getPlugin(a80.class)) != null) {
                f14 f14Var = new f14();
                f14Var.set(6, Boolean.TRUE);
                f14Var.set(1, finderJumpInfo);
                if (a80Var.v0()) {
                    com.tencent.mm.plugin.finder.live.plugin.i.q1(a80Var, "PORTRAIT_ACTION_DISPATCH_JUMP", f14Var, 0, 4, null);
                } else {
                    bv4.m mVarC = bv4.n0.c(pa.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    Context context = a80Var.f3734d.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    pa.Mf((pa) mVarC, context, f14Var, null, null, 8, null);
                }
            }
        }
        int i16 = FinderLiveProductPairingTagView.f118848e;
        this.f445793e.getClass();
        bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC2;
        yc2.q3 q3Var = yc2.q3.f434379s;
        lf0.g gVar = new lf0.g();
        yc2.u3 u3Var = yc2.u3.f434607e;
        gVar.o("commerceAction", 1069);
        ws4 ws4Var = this.f445794f;
        gVar.h("pairing_id", ws4Var != null ? Long.valueOf(ws4Var.getLong(0)) : null);
        gVar.p("product_id", xs4Var.getLong(2));
        yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveProductPairingTagView$bind$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
