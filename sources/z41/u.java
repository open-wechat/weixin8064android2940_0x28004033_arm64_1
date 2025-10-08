package z41;

import java.util.HashMap;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c1;

/* loaded from: classes8.dex */
public final class u extends p {
    public static final int CTRL_INDEX = 1315;
    public static final String NAME = "cryptoGetGeneratedKeys";

    @Override // z41.p
    public Object C(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, Continuation continuation) throws JSONException {
        HashMap mapH = c1.h(new oh5.l("keyAliases", p.f441897g.d(lVar)));
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        mapH.put("errno", 0);
        String strT = t("ok", mapH);
        kotlin.jvm.internal.o.f(strT, "makeReturnJson(...)");
        return strT;
    }
}
