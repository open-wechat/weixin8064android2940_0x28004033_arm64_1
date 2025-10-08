package yz3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import pw3.x0;
import wk5.p0;

/* loaded from: classes4.dex */
public final class t {

    /* renamed from: a */
    public static final t f440715a = new t();

    public final String a(pz3.a aVar) {
        SnsMethodCalculate.markStartTimeMs("debugInfo", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineUtils");
        if (aVar == null) {
            SnsMethodCalculate.markEndTimeMs("debugInfo", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineUtils");
            return "null";
        }
        String strB = b(aVar.k().V0());
        String strB2 = b(aVar.k().d1());
        String str = x0.t0(aVar.k().G0()) + '-' + strB + '-' + strB2;
        SnsMethodCalculate.markEndTimeMs("debugInfo", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineUtils");
        return str;
    }

    public final String b(String str) {
        SnsMethodCalculate.markStartTimeMs("encryptContent", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineUtils");
        if (str == null || TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("encryptContent", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineUtils");
            return "";
        }
        if (str.length() <= 2) {
            SnsMethodCalculate.markEndTimeMs("encryptContent", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineUtils");
            return str;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(p0.u0(str));
        sb6.append('*');
        sb6.append(str.length());
        sb6.append('*');
        sb6.append(p0.x0(str));
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("encryptContent", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineUtils");
        return string;
    }
}
