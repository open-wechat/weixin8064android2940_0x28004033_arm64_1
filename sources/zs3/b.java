package zs3;

import com.tencent.mm.plugin.sns.model.t;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class b implements t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f447314a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f447315b;

    public b(WeakReference weakReference, String str) {
        this.f447314a = weakReference;
        this.f447315b = str;
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void a(Object obj) {
        String strOptString;
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.opensdk.LandingPageOpenSdkBackHelper$1");
        m2.j("LandingPageOpenSdkBackHelper", "getOpenSdkAppInfo, ret=" + obj, null);
        if (obj instanceof String) {
            try {
                strOptString = new JSONObject((String) obj).optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
            } catch (Exception unused) {
            }
        } else {
            strOptString = "";
        }
        x3.h(new a(this, strOptString));
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.opensdk.LandingPageOpenSdkBackHelper$1");
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void b(int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.opensdk.LandingPageOpenSdkBackHelper$1");
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.opensdk.LandingPageOpenSdkBackHelper$1");
    }
}
