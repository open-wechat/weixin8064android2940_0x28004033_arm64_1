package zy3;

import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Set;
import oh5.f0;
import ph5.h0;
import ph5.n0;

/* loaded from: classes4.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final m f448257d = new m();

    public m() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$loadFront$2$2");
        qb3.d it = (qb3.d) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$loadFront$2$2");
        kotlin.jvm.internal.o.g(it, "it");
        ArrayList arrayListB3 = ImproveDataUIC.B3();
        ArrayList arrayList = it.f335204c;
        Set setB0 = n0.b0(arrayListB3, n0.V0(arrayList));
        if (!setB0.isEmpty()) {
            ArrayList arrayListB32 = ImproveDataUIC.B3();
            kotlin.jvm.internal.o.g(arrayListB32, "<this>");
            Set setU0 = n0.U0(arrayListB32);
            h0.u(setU0, arrayList);
            ImproveDataUIC.B3().clear();
            arrayList.clear();
            arrayList.addAll(setU0);
            m2.j("MicroMsg.Improve.DataUIC", "intersectResult size:" + setB0.size(), null);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$loadFront$2$2");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$loadFront$2$2");
        return f0Var;
    }
}
