package zy3;

import androidx.lifecycle.c1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.d0;
import pw3.x0;
import rg0.j1;
import wq4.xx5;

/* loaded from: classes4.dex */
public final class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f448237d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f448238e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xx5 f448239f;

    public b0(c0 c0Var, int i16, xx5 xx5Var) {
        this.f448237d = c0Var;
        this.f448238e = i16;
        this.f448239f = xx5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c1 c1VarA;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveUnreadLoader$onSceneEnd$1");
        synchronized (ug0.k.f372755i) {
            j1.b().c();
            if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(pz3.g.class);
        }
        pz3.f fVar = (pz3.f) ((pz3.g) c1VarA).C3(pz3.f.class);
        c0 c0Var = this.f448237d;
        c0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getLiveList", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveUnreadLoader");
        SnsMethodCalculate.markEndTimeMs("getLiveList", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveUnreadLoader");
        boolean z16 = false;
        List listQ3 = fVar.Q3(new qb3.c(c0Var.f448241d.f143247w.get(), 0, this.f448238e, new a0(x0.s0(((SnsObject) this.f448239f.f414710f.getFirst()).Id), x0.s0(((SnsObject) this.f448239f.f414710f.getLast()).Id), 0, 0, 12, null)));
        ArrayList arrayList = new ArrayList(d0.q(listQ3, 10));
        Iterator it = listQ3.iterator();
        while (true) {
            kotlin.jvm.internal.i iVar = null;
            if (!it.hasNext()) {
                m2.j("MicroMsg.Improve.UnreadLoader", "preload form db size:" + arrayList.size(), null);
                this.f448237d.b().clear();
                this.f448237d.b().addAll(arrayList);
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveUnreadLoader$onSceneEnd$1");
                return;
            }
            arrayList.add(new pz3.a((nz3.p) it.next(), z16, 2, iVar));
        }
    }
}
