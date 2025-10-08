package yz2;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.i4;
import com.tencent.mm.plugin.appbrand.jsapi.s3;
import com.tencent.mm.sdk.platformtools.m2;
import d20.y;
import i40.k0;
import java.util.HashMap;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f440681a = new HashMap();

    public b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((y) ((k0) n0.c(k0.class))).getClass();
        gj4.d.f247356a.a();
        a("getLocalMiniGameVideo");
        a(i4.NAME);
        a("cancelHaowanPublish");
        a("getGameCommInfo");
        a("operateGameCenterMsg");
        a("fetchGameCenterEntranceInfo");
        a("dispatchEvent");
        a("getGameWeakNetInfo");
        a("getOpenDeviceId");
        a("requestOverlayPermission");
        a(s3.NAME);
        a("initGameLifeContact");
        a("setBlackList");
        a("switchToGameTab");
        a("interceptBack");
        a("browseEmoticonView");
        a("getStoreEmoticonImage");
        a("delMiniGameVideo");
        a("notifyAccountState");
        a("getGameChatRedInfo");
        a("openGameChatVc");
        a("shareCustomContent");
        a("patchApkChannel");
        m2.j("LiteAppJsApiBridgeLuggageJsApiPool", "init LiteAppJsApiBridgeLuggageJsApiPool takes %d ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public final void a(String str) {
        this.f440681a.put(str, a.class);
    }
}
