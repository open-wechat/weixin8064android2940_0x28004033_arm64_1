package yj4;

import android.content.Context;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.bag.WebViewBag;
import com.tencent.mm.pluginsdk.permission.RequestFloatWindowPermissionDialog;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import pp4.f0;

/* loaded from: classes9.dex */
public class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f437450d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f437451e;

    public z(int i16, Bundle bundle) {
        this.f437450d = i16;
        this.f437451e = bundle;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        Bundle bundle = this.f437451e;
        int i16 = this.f437450d;
        if (i16 != 1) {
            if (i16 == 2) {
                WebViewBag webViewBag = t.INSTANCE.f437440d;
                if (webViewBag == null) {
                    return;
                }
                webViewBag.setVisibility(8);
                return;
            }
            if (i16 == 3) {
                t.INSTANCE.i();
                return;
            }
            if (i16 == 4) {
                t.INSTANCE.j();
                return;
            } else {
                if (i16 != 9) {
                    return;
                }
                t.INSTANCE.n(bundle.getFloat("key_alpha", 1.0f));
                return;
            }
        }
        String string = bundle.getString("key_url");
        String string2 = bundle.getString("key_bag_icon");
        int i17 = bundle.getInt("key_scene", 0);
        boolean z16 = bundle.getBoolean("key_from_bag", false);
        Bundle bundle2 = bundle.getBundle("key_extras");
        t tVar = t.INSTANCE;
        tVar.getClass();
        if (((g70.f) ((h70.j) n0.c(h70.j.class))).ya(a3.f181960a)) {
            tVar.l(string, i17, string2, bundle2, z16);
            tVar.o(false);
            return;
        }
        m2.s("MicroMsg.WebViewBagMgr", "showBag: no float window permission", null);
        Context context = a3.f181960a;
        h70.i iVar = (h70.i) n0.c(h70.i.class);
        String string3 = context.getString(R.string.l5b);
        o oVar = new o(tVar, string, i17, string2, bundle2, z16);
        String strA = po4.a.a();
        ((g70.f) iVar).getClass();
        RequestFloatWindowPermissionDialog.J6(context, string3, new f0(oVar), true, strA);
    }
}
