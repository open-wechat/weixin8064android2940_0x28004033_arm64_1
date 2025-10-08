package zk2;

import android.view.View;
import dz0.pa;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.al2;

/* loaded from: classes3.dex */
public final class x2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m3 f445854d;

    public x2(m3 m3Var) {
        this.f445854d = m3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        sf2.j5 j5Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingBubbleWidget$closeOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m3 m3Var = this.f445854d;
        if (m3Var.f445657e.getLiveRole() == 0) {
            tb2.e liveData = m3Var.getLiveData();
            Long lValueOf = null;
            if ((liveData != null ? ((zd2.c6) liveData.a(zd2.c6.class)).f443668w : null) != null) {
                tb2.e liveData2 = m3Var.getLiveData();
                sf2.j5 j5Var2 = liveData2 != null ? ((zd2.c6) liveData2.a(zd2.c6.class)).f443668w : null;
                boolean z16 = j5Var2 instanceof qd2.m0;
                w62.c cVar = w62.c.f389175a;
                if (z16) {
                    tb2.e liveData3 = m3Var.getLiveData();
                    kotlin.jvm.internal.o.d(liveData3);
                    qd2.m0 m0Var = (qd2.m0) j5Var2;
                    w62.c.c(cVar, liveData3, 2, 5, String.valueOf(m0Var.f335607w), 0, null, 0, 0, null, 0, 1008, null);
                    bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    yc2.p0 p0Var = (yc2.p0) mVarC;
                    yc2.u3 u3Var = yc2.u3.f434615o;
                    tb2.e liveData4 = m3Var.getLiveData();
                    if (liveData4 != null && (j5Var = ((zd2.c6) liveData4.a(zd2.c6.class)).f443668w) != null) {
                        lValueOf = Long.valueOf(j5Var.getItemId());
                    }
                    yc2.p0.Zb(p0Var, u3Var, null, String.valueOf(lValueOf), null, null, null, 0, 0L, uk2.i3.f373753a.o(m0Var.f335606v), null, null, null, false, null, 16120, null);
                    pa paVar = (pa) bv4.n0.c(pa.class);
                    al2 reportObj = m3Var.getReportObj();
                    md2.k4 k4Var = md2.k4.f304092a;
                    aj0.c cVar2 = m3Var.f445657e;
                    kotlin.jvm.internal.o.e(cVar2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderBaseLivePluginLayout");
                    ((dz0.d2) paVar).yc(reportObj, 18054, md2.k4.m0(k4Var, ((com.tencent.mm.plugin.finder.live.view.k0) cVar2).getBuContext(), 29, ah0.v.t(m0Var.f335607w), 0, 8, null));
                } else if (j5Var2 instanceof qd2.k0) {
                    tb2.e liveData5 = m3Var.getLiveData();
                    kotlin.jvm.internal.o.d(liveData5);
                    w62.c.c(cVar, liveData5, 2, 6, String.valueOf(((qd2.k0) j5Var2).f335599w), 0, null, 0, 0, null, 0, 1008, null);
                }
            }
        }
        m3.a(m3Var);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingBubbleWidget$closeOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
