package zs3;

import android.text.TextUtils;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f447312d;

    /* renamed from: e */
    public final /* synthetic */ b f447313e;

    public a(b bVar, String str) {
        this.f447313e = bVar;
        this.f447312d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.opensdk.LandingPageOpenSdkBackHelper$1$1");
        b bVar = this.f447313e;
        TextView textView = (TextView) bVar.f447314a.get();
        if (textView != null) {
            String str = this.f447312d;
            if (!TextUtils.isEmpty(str)) {
                textView.setText(bVar.f447315b + str);
            }
        } else {
            m2.s("LandingPageOpenSdkBackHelper", "getOpenSdkAppInfo, backTxtViewRef get null", null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.opensdk.LandingPageOpenSdkBackHelper$1$1");
    }
}
