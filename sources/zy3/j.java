package zy3;

import androidx.lifecycle.c1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.i2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import pw3.x0;
import rg0.j1;

/* loaded from: classes4.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f448253d;

    public j(ArrayList arrayList) {
        this.f448253d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c1 c1VarA;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$executeDeleteFeedResource$1");
        for (Long l16 : this.f448253d) {
            StringBuilder sb6 = new StringBuilder("executeDeleteFeedResource feed id:");
            kotlin.jvm.internal.o.d(l16);
            sb6.append(x0.s0(l16.longValue()));
            m2.j("MicroMsg.Improve.DataUIC", sb6.toString(), null);
            SnsInfo snsInfoE1 = l4.ic().e1(l16.longValue());
            if (snsInfoE1 == null) {
                m2.e("MicroMsg.Improve.DataUIC", "can't get sns info", null);
            } else {
                i2.f156294a.a(snsInfoE1);
                synchronized (ug0.k.f372755i) {
                    j1.b().c();
                    if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                        throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                    }
                    c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(pz3.g.class);
                }
                ((pz3.f) ((pz3.g) c1VarA).C3(pz3.f.class)).L3(snsInfoE1.localid, l16.longValue(), snsInfoE1.getCreateTime());
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$executeDeleteFeedResource$1");
    }
}
