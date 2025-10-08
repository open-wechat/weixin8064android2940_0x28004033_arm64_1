package z51;

import android.content.ComponentName;
import android.content.Context;
import android.nfc.NfcAdapter;
import android.nfc.cardemulation.CardEmulation;
import b61.d;
import com.tencent.mm.plugin.appbrand.jsapi.nfc.hce.HCEService;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class c implements b {
    public void a(Context context, JSONObject data, a callback) throws JSONException {
        boolean z16;
        o.g(context, "context");
        o.g(data, "data");
        o.g(callback, "callback");
        boolean zB = d.b();
        boolean zA = d.a();
        boolean zC = d.c();
        ComponentName componentName = new ComponentName(context, HCEService.class.getCanonicalName());
        CardEmulation cardEmulation = CardEmulation.getInstance(NfcAdapter.getDefaultAdapter(context));
        m2.j("HceStateService", "component name: " + componentName, null);
        if (cardEmulation.isDefaultServiceForCategory(componentName, "payment")) {
            m2.j("HceStateService", "now is NFC Default Application", null);
            z16 = true;
        } else {
            m2.j("HceStateService", "not NFC Default Application, isAutoSet: %b", null);
            z16 = false;
        }
        String str = (true && true) ? "ok" : null;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errCode", (Object) 0);
        jSONObject.put("errMsg", str);
        jSONObject.put("isNFCSupported", zB);
        jSONObject.put("isHCESupported", zA);
        jSONObject.put("isNFCOpened", zC);
        jSONObject.put("isDefaultWalletApp", z16);
        callback.b(jSONObject);
    }
}
