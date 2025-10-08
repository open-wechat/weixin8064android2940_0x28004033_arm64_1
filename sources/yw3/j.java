package yw3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.vfs.w6;
import pw3.x0;

/* loaded from: classes4.dex */
public class j extends f {
    @Override // yw3.f
    public String h(String str) {
        SnsMethodCalculate.markStartTimeMs("appendUrlArg", "com.tencent.mm.plugin.sns.model.download.SnsDownloadSight");
        SnsMethodCalculate.markEndTimeMs("appendUrlArg", "com.tencent.mm.plugin.sns.model.download.SnsDownloadSight");
        return str;
    }

    @Override // yw3.f
    public int l() {
        SnsMethodCalculate.markStartTimeMs("getMediaType", "com.tencent.mm.plugin.sns.model.download.SnsDownloadSight");
        SnsMethodCalculate.markEndTimeMs("getMediaType", "com.tencent.mm.plugin.sns.model.download.SnsDownloadSight");
        return 2;
    }

    @Override // yw3.f
    public boolean q() {
        SnsMethodCalculate.markStartTimeMs("processData", "com.tencent.mm.plugin.sns.model.download.SnsDownloadSight");
        a aVar = this.f440131f;
        w6.Q(aVar.d(), aVar.h(), (aVar == null || TextUtils.isEmpty(aVar.f440094k)) ? x0.T(this.f440132g) : aVar.f440094k);
        SnsMethodCalculate.markEndTimeMs("processData", "com.tencent.mm.plugin.sns.model.download.SnsDownloadSight");
        return true;
    }
}
