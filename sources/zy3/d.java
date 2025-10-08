package zy3;

import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.m0;
import ph5.n0;

/* loaded from: classes4.dex */
public final class d {
    public d(kotlin.jvm.internal.i iVar) {
    }

    public final void a(kt4.c cVar) {
        HashMap map;
        SnsMethodCalculate.markStartTimeMs("updateResumeData", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$Companion");
        kt4.b bVar = cVar.f294025a;
        kt4.b bVar2 = kt4.b.f294019b;
        Object obj = null;
        if (kotlin.jvm.internal.o.b(bVar, kt4.b.f294020c)) {
            nz3.p pVar = (nz3.p) cVar.f294028d;
            if (pVar != null) {
                Iterator it = ImproveDataUIC.D3().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (pVar.getCreateTime() > ((pz3.a) next).k().getCreateTime()) {
                        obj = next;
                        break;
                    }
                }
                ImproveDataUIC.D3().add(n0.a0(ImproveDataUIC.D3(), (pz3.a) obj), new pz3.a(pVar, true));
            }
        } else if (kotlin.jvm.internal.o.b(bVar, kt4.b.f294021d)) {
            nz3.p pVar2 = (nz3.p) cVar.f294028d;
            if (pVar2 != null) {
                Iterator it5 = ImproveDataUIC.D3().iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    Object next2 = it5.next();
                    pz3.a aVar = (pz3.a) next2;
                    if (kotlin.jvm.internal.o.b(pVar2.f1(), aVar.k().f1()) || (aVar.k().G0() == 0 && pVar2.Z0() == aVar.k().Z0())) {
                        obj = next2;
                        break;
                    }
                }
                int iA0 = n0.a0(ImproveDataUIC.D3(), (pz3.a) obj);
                ImproveDataUIC.D3().remove(iA0);
                ImproveDataUIC.D3().add(iA0, new pz3.a(pVar2, true));
            }
        } else if (kotlin.jvm.internal.o.b(bVar, kt4.b.f294022e)) {
            nz3.p pVar3 = (nz3.p) cVar.f294028d;
            if (pVar3 != null) {
                Iterator it6 = ImproveDataUIC.D3().iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        break;
                    }
                    Object next3 = it6.next();
                    if (kotlin.jvm.internal.o.b(pVar3.f1(), ((pz3.a) next3).k().f1())) {
                        obj = next3;
                        break;
                    }
                }
                m0.a(ImproveDataUIC.D3()).remove((pz3.a) obj);
            }
        } else if (kotlin.jvm.internal.o.b(bVar, kt4.b.f294023f) && (map = cVar.f294029e) != null) {
            Iterator it7 = map.entrySet().iterator();
            while (it7.hasNext()) {
                ImproveDataUIC.f158985r.a((kt4.c) ((Map.Entry) it7.next()).getValue());
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateResumeData", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$Companion");
    }
}
