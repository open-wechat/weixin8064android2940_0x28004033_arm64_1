package zt3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import pw3.m0;

/* loaded from: classes4.dex */
public abstract class a {
    public static c a(int i16, Context context) {
        SnsMethodCalculate.markStartTimeMs("make", "com.tencent.mm.plugin.sns.ad.timeline.clicker.AdTimelinePartActionMaker");
        try {
            m2.j("AdTimelinePartActionMaker", "make, type=" + i16, null);
            String strValueOf = String.valueOf(i16);
            SnsMethodCalculate.markStartTimeMs("idKeyAndKv", "com.tencent.mm.plugin.sns.data.SnsAdUtilKt");
            m0.a(1837, 22, 1, true, strValueOf);
            SnsMethodCalculate.markEndTimeMs("idKeyAndKv", "com.tencent.mm.plugin.sns.data.SnsAdUtilKt");
        } catch (Throwable unused) {
        }
        if (i16 == 1) {
            cu3.a aVar = new cu3.a(context);
            SnsMethodCalculate.markEndTimeMs("make", "com.tencent.mm.plugin.sns.ad.timeline.clicker.AdTimelinePartActionMaker");
            return aVar;
        }
        if (i16 == 3) {
            au3.b bVar = new au3.b(context);
            SnsMethodCalculate.markEndTimeMs("make", "com.tencent.mm.plugin.sns.ad.timeline.clicker.AdTimelinePartActionMaker");
            return bVar;
        }
        if (i16 == 4) {
            eu3.b bVar2 = new eu3.b(context);
            SnsMethodCalculate.markEndTimeMs("make", "com.tencent.mm.plugin.sns.ad.timeline.clicker.AdTimelinePartActionMaker");
            return bVar2;
        }
        if (i16 == 5) {
            gu3.b bVar3 = new gu3.b(context);
            SnsMethodCalculate.markEndTimeMs("make", "com.tencent.mm.plugin.sns.ad.timeline.clicker.AdTimelinePartActionMaker");
            return bVar3;
        }
        SnsMethodCalculate.markEndTimeMs("make", "com.tencent.mm.plugin.sns.ad.timeline.clicker.AdTimelinePartActionMaker");
        return null;
    }

    public static c b(Context context) {
        SnsMethodCalculate.markStartTimeMs("makeActionButtonAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.AdTimelinePartActionMaker");
        c cVarA = a(3, context);
        SnsMethodCalculate.markEndTimeMs("makeActionButtonAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.AdTimelinePartActionMaker");
        return cVarA;
    }

    public static c c(Context context) {
        SnsMethodCalculate.markStartTimeMs("makeAvatarAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.AdTimelinePartActionMaker");
        c cVarA = a(1, context);
        SnsMethodCalculate.markEndTimeMs("makeAvatarAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.AdTimelinePartActionMaker");
        return cVarA;
    }
}
