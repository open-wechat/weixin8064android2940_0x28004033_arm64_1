package z61;

import android.app.Activity;
import android.view.Window;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class f extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 581;
    private static final String NAME = "hideVirtualBottomNavigationBar";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        C(lVar, i16);
    }

    public final void C(l lVar, int i16) {
        if (!x3.e()) {
            x3.h(new d(this, lVar, i16));
            return;
        }
        m2.j("JsApiHideVirtualBottomNavigationBar", "hide", null);
        Activity activityA = mt4.a.a(lVar.getContext());
        if (activityA == null) {
            m2.j("JsApiHideVirtualBottomNavigationBar", "null == activity", null);
        } else {
            Window window = activityA.getWindow();
            if (window == null) {
                m2.j("JsApiHideVirtualBottomNavigationBar", "null == window", null);
            } else {
                int systemUiVisibility = window.getDecorView().getSystemUiVisibility() | 512 | 2 | 4096 | 256;
                window.getDecorView().setSystemUiVisibility(systemUiVisibility);
                window.getDecorView().setOnSystemUiVisibilityChangeListener(new e(this, window, systemUiVisibility));
            }
        }
        lVar.a(i16, o("ok"));
    }
}
