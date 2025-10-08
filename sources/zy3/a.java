package zy3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class a extends b {
    public final void a(MvvmList mvvmList, nz3.p pVar) {
        SnsMethodCalculate.markStartTimeMs("handleDelete", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataDelete");
        nz3.p pVar2 = new nz3.p();
        pVar2.convertFrom(pVar.y0(), false);
        mvvmList.t(new pz3.a(pVar2, true));
        SnsMethodCalculate.markEndTimeMs("handleDelete", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataDelete");
    }
}
