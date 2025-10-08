package yj4;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.webview.ui.tools.bag.WebViewBag;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import mq4.f0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t f437429d;

    public r(t tVar) {
        this.f437429d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Iterator<String> itKeys;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/bag/WebViewBagMgr$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = this.f437429d;
        s sVar = tVar.f437444h;
        String str = sVar.f437431b;
        int i16 = sVar.f437436g;
        m2.j("MicroMsg.WebViewBagMgr", "bag handleClick: url:%s scene:%d", str, Integer.valueOf(i16));
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = tVar.f437443g;
        if (j16 <= 0 || jCurrentTimeMillis - j16 >= 500) {
            tVar.f437443g = jCurrentTimeMillis;
            tVar.k(13);
            if (!x8.K0(str)) {
                Intent intent = new Intent();
                s sVar2 = tVar.f437444h;
                JSONObject jSONObject = sVar2.f437437h;
                int i17 = n.f437420a;
                if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
                    Bundle bundle = new Bundle();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        try {
                            m.a(bundle, next, jSONObject.getJSONObject(next));
                        } catch (JSONException unused) {
                        }
                    }
                    intent.putExtras(bundle);
                }
                intent.putExtra("rawUrl", str);
                intent.putExtra("from_bag", true);
                intent.putExtra("from_bag_id", sVar2.f437430a);
                intent.putExtra("from_bag_icon", sVar2.f437432c);
                if (i16 == 1) {
                    m2.j("MicroMsg.WebViewBagMgr", "handleClick go jd url", null);
                    intent.putExtra("useJs", true);
                    intent.putExtra("vertical_scroll", true);
                    intent.putExtra("minimize_secene", 1);
                    intent.putExtra("KPublisherId", "jd_store");
                    f0.f306261a = 9;
                } else if (i16 == 2) {
                    m2.j("MicroMsg.WebViewBagMgr", "handleClick go game url", null);
                }
                if (i16 == 3) {
                    m2.j("MicroMsg.WebViewBagMgr", "handleClick luggage", null);
                    Context context = a3.f181960a;
                    if (!x8.K0(intent.getStringExtra("rawUrl"))) {
                        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
                    }
                } else {
                    oq4.l.j(a3.f181960a, "webview", ".ui.tools.WebViewUI", intent, null);
                }
                WebViewBag webViewBag = tVar.f437440d;
                if (webViewBag != null) {
                    webViewBag.setTouchEnable(false);
                }
                tVar.n(0.0f);
                sVar2.f437435f = System.currentTimeMillis();
                sVar2.a();
                tVar.m();
            }
        } else {
            m2.j("MicroMsg.WebViewBagMgr", "handleClick twice click too short", null);
            tVar.f437443g = jCurrentTimeMillis;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/bag/WebViewBagMgr$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
