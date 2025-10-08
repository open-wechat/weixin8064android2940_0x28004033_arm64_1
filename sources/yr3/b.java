package yr3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.listener.i;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f438993d;

    public b(d dVar) {
        this.f438993d = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem$mProxySightClickListener$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/improve/item/videoitem/AdImproveVideoTimelineItem$mProxySightClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsMethodCalculate.markStartTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
        d dVar = this.f438993d;
        String str = dVar.C;
        SnsMethodCalculate.markEndTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
        m2.j(str, "ProxySightClickListener onClick", null);
        try {
            ur3.a aVar = (ur3.a) dVar.getBaseActionProvider();
            aVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getSightItemClickListener", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseActionProvider");
            i iVar = aVar.f375254a.f160248f;
            View.OnClickListener onClickListener = iVar != null ? iVar.I : null;
            SnsMethodCalculate.markEndTimeMs("getSightItemClickListener", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseActionProvider");
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        } catch (Exception e16) {
            SnsMethodCalculate.markStartTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
            SnsMethodCalculate.markEndTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
            m2.e(dVar.C, "ProxySightClickListener onClick, exp=" + e16, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/improve/item/videoitem/AdImproveVideoTimelineItem$mProxySightClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem$mProxySightClickListener$1");
    }
}
