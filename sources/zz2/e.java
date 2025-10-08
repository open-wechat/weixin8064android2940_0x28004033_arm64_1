package zz2;

import bv4.n0;
import com.tencent.mm.feature.lite.m1;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.q;
import com.tencent.mm.plugin.appbrand.jsapi.audio.t1;
import com.tencent.mm.plugin.appbrand.jsapi.lbs.g0;
import com.tencent.mm.plugin.appbrand.jsapi.media.c3;
import com.tencent.mm.plugin.appbrand.jsapi.media.x3;
import com.tencent.mm.plugin.appbrand.jsapi.pay.j0;
import com.tencent.mm.plugin.appbrand.jsapi.r3;
import com.tencent.mm.plugin.appbrand.jsapi.ua;
import com.tencent.mm.plugin.appbrand.jsapi.w7;
import com.tencent.mm.plugin.appbrand.jsapi.wccoin.s;
import com.tencent.mm.plugin.appbrand.jsapi.wccoin.u;
import com.tencent.mm.plugin.appbrand.jsapi.wccoin.w;
import com.tencent.mm.plugin.appbrand.jsapi.wccoin.y;
import com.tencent.mm.plugin.lite.jsapi.bridge.webview.LiteAppTingAudioStateApi;
import com.tencent.mm.sdk.platformtools.m2;
import i40.i0;
import java.util.HashMap;
import x61.r0;

/* loaded from: classes.dex */
public class e {

    /* renamed from: a */
    public final HashMap f448459a;

    public e() {
        HashMap map = new HashMap();
        this.f448459a = map;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((m1) ((i0) n0.c(i0.class))).getClass();
        gj4.d.f247356a.a();
        a("scanQRCode");
        a(c3.NAME);
        a(x3.NAME);
        a("closeWindowAndGoNext");
        a(q.NAME);
        a("launchGameVideoEditor");
        a("chooseHaowanMedia");
        a("publishHaowanEdition");
        a("queryHaowanPublish");
        a("imagePreview");
        a("mmsf0001");
        a("launch3rdApp");
        a("deleteAccountSuccess");
        a("internelWxFaceVerify");
        a("openSecurityView");
        a("privateCommonApi");
        a("openUrlWithExtraWebview");
        a("openSpecificView");
        a(u.NAME);
        a(y.NAME);
        a(com.tencent.mm.plugin.appbrand.jsapi.wccoin.q.NAME);
        a(s.NAME);
        a("verifyWCPayPassword");
        a("requestWxFacePictureVerify");
        a("editAddress");
        a("uploadMediaFile");
        a("previewVideo");
        a("chooseVideo");
        a("openBizChat");
        a("getLocalWePkgInfo");
        a("addToEmoticon");
        a("batchUpdateWepkg");
        a("batchViewCard");
        a("privateOpenWeappFunctionalPage");
        a("openCustomWebview");
        a("openDesignerProfile");
        a("openEmoticonTopicList");
        a("recordVideo");
        a(w7.NAME);
        a("geoLocation");
        a("quicklyAddBrandContact");
        a("openWebViewUseFastLoad");
        a("getBrandWCPayRequest");
        a("getBrandWCPayBindCardRequest");
        a(com.tencent.mm.plugin.appbrand.jsapi.bio.face.h.NAME);
        a("openLuckyMoneyDetailView");
        a("openLuckyMoneyHistory");
        a("openWCPaySpecificView");
        a(com.tencent.mm.plugin.appbrand.jsapi.fakenative.h.NAME);
        a(g0.NAME);
        a("getAdIdInfo");
        a("publishTextState");
        a("openWeApp");
        a("openMapNavigateMenu");
        map.put("setTingAudioState", LiteAppTingAudioStateApi.class);
        map.put(com.tencent.mm.plugin.appbrand.jsapi.audio.i0.NAME, LiteAppTingAudioStateApi.class);
        map.put(t1.NAME, LiteAppTingAudioStateApi.class);
        a("openLiveIncome");
        a("recordOperateUserData");
        a("openLiveLottery");
        a("getUserConfig");
        a("cleanFinderRedDot");
        a("getFinderRedDot");
        a("getLocalImgData");
        a(r0.NAME);
        a("openCustomerServiceChat");
        a("openTingView");
        a("openLiteApp");
        a("preloadLiteApp");
        a(w.NAME);
        a(r3.NAME);
        a("handleDynamicCardDebugAction");
        a("handleDeviceInfo");
        a("getBrandWCPayRequest");
        a("openStoreEmoticonDetailPage");
        a(ua.NAME);
        a("emoticonAPICollection");
        a("operateStreamVoiceInput");
        a("handleHaokanAction");
        a("downloadPageDataForFastLoad");
        a(u51.u.NAME);
        a("openFinderTemplateSetView");
        a("choosePassport");
        a("jumpToTabFind");
        a("getDiscoverEntranceStatus");
        a("checkPCWechatOnline");
        a("openWebOnPC");
        a(j0.NAME);
        a("requestBindPhoneNumber");
        m2.j("LiteAppJsApiBridgeWebViewJsApiPool", "init WebViewServiceJsApiPool takes %d ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public final void a(String str) {
        this.f448459a.put(str, a.class);
    }
}
