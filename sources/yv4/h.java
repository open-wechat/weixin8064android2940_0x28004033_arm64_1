package yv4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.udr.e0;
import com.tencent.mm.udr.r0;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class h {
    public h(i iVar) {
    }

    public final HashMap a() throws JSONException {
        String strN;
        m2.j("MicroMsg.UDRUniversalConfig", "getUniversalConfig", null);
        HashMap map = new HashMap();
        try {
            WxUdrResource wxUdrResourceMa = ((r0) ((e0) n0.c(e0.class))).ma("ilinkres_96eea621", "UDRConfig");
            if (wxUdrResourceMa != null && (strN = w6.N(wxUdrResourceMa.getPath())) != null) {
                JSONObject jSONObject = new JSONObject(strN);
                JSONArray jSONArrayNames = jSONObject.names();
                int length = jSONArrayNames.length();
                for (int i16 = 0; i16 < length; i16++) {
                    String strOptString = jSONArrayNames.optString(i16);
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(strOptString);
                    if (jSONArrayOptJSONArray != null) {
                        HashMap map2 = new HashMap();
                        int length2 = jSONArrayOptJSONArray.length();
                        for (int i17 = 0; i17 < length2; i17++) {
                            JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i17);
                            String strOptString2 = jSONObject2.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                            String strOptString3 = jSONObject2.optString("value");
                            m2.j("MicroMsg.UDRUniversalConfig", "universal module %s name:%s,value:%s", strOptString, strOptString2, strOptString3);
                            o.d(strOptString2);
                            o.d(strOptString3);
                            map2.put(strOptString2, strOptString3);
                        }
                        o.d(strOptString);
                        map.put(strOptString, map2);
                    }
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.UDRUniversalConfig", e16, "getUniversalConfig fail", new Object[0]);
        }
        return map;
    }
}
