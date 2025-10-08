package z61;

import android.app.Activity;
import android.view.Window;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class i extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 580;
    private static final String NAME = "showVirtualBottomNavigationBar";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        C(lVar, i16);
    }

    public final void C(l lVar, int i16) {
        if (!x3.e()) {
            x3.h(new h(this, lVar, i16));
            return;
        }
        m2.j("JsApiShowVirtualBottomNavigationBar", "show", null);
        Activity activityA = mt4.a.a(lVar.getContext());
        if (activityA == null) {
            m2.j("JsApiShowVirtualBottomNavigationBar", "null == activity", null);
        } else {
            Window window = activityA.getWindow();
            if (window == null) {
                m2.j("JsApiShowVirtualBottomNavigationBar", "null == window", null);
            } else {
                window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() & (-513) & (-3) & (-4097) & (-257));
                window.getDecorView().setOnSystemUiVisibilityChangeListener(null);
            }
        }
        lVar.a(i16, o("ok"));
    }
}
