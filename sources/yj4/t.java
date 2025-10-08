package yj4;

import android.os.Bundle;
import android.view.WindowManager;
import bv4.n0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.webview.ui.tools.bag.WebViewBag;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.storage.y2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes9.dex */
public enum t {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public WebViewBag f437440d;

    /* renamed from: e, reason: collision with root package name */
    public d f437441e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f437442f;

    /* renamed from: g, reason: collision with root package name */
    public long f437443g = -1;

    /* renamed from: h, reason: collision with root package name */
    public final s f437444h = new s();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f437445i = new LinkedList();

    t() {
    }

    public final void h() {
        m2.j("MicroMsg.WebViewBagMgr", "attachBag", null);
        WindowManager windowManager = (WindowManager) a3.f181960a.getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        if (eo.h.c(26)) {
            layoutParams.type = 2038;
        } else {
            layoutParams.type = 2002;
        }
        layoutParams.format = 1;
        layoutParams.packageName = a3.f181960a.getPackageName();
        layoutParams.flags = 40;
        layoutParams.gravity = 51;
        int i16 = e.f437410d;
        layoutParams.width = i16;
        layoutParams.height = i16;
        s sVar = this.f437444h;
        layoutParams.x = sVar.f437434e;
        layoutParams.y = sVar.f437433d;
        try {
            windowManager.addView(this.f437440d, layoutParams);
            m();
        } catch (Exception e16) {
            m2.e("MicroMsg.WebViewBagMgr", "add failed %s", e16);
        }
    }

    public void i() {
        m2.j("MicroMsg.WebViewBagMgr", "checkResumeBag mInWebViewUIFromBag:%b", Boolean.valueOf(this.f437442f));
        if (!x8.K0(this.f437444h.f437431b) && !this.f437442f) {
            boolean z16 = System.currentTimeMillis() - this.f437443g > 500;
            if (!z16) {
                m2.s("MicroMsg.WebViewBagMgr", "click to fast!!!", null);
            }
            if (z16) {
                WebViewBag webViewBag = this.f437440d;
                if (webViewBag == null || webViewBag.getVisibility() != 0) {
                    o(false);
                    m2.j("MicroMsg.WebViewBagMgr", "checkResumeBag show bag", null);
                    return;
                } else {
                    m2.j("MicroMsg.WebViewBagMgr", "already show", null);
                    this.f437440d.setTouchEnable(true);
                    return;
                }
            }
        }
        WebViewBag webViewBag2 = this.f437440d;
        if (webViewBag2 != null) {
            webViewBag2.setVisibility(8);
        }
        m2.j("MicroMsg.WebViewBagMgr", "checkResumeBag hide bag", null);
    }

    public void j() {
        s sVar = this.f437444h;
        m2.j("MicroMsg.WebViewBagMgr", "clearBag mCurrentUrl:%s", sVar.f437431b);
        WebViewBag webViewBag = this.f437440d;
        if (webViewBag != null) {
            webViewBag.setVisibility(8);
        }
        sVar.f437430a = null;
        sVar.f437431b = null;
        sVar.f437432c = null;
        sVar.f437435f = 0L;
        sVar.f437436g = 0;
        sVar.f437437h = new JSONObject();
        sVar.a();
        m2.j("MicroMsg.WebViewBagMgr", "unAttachBag", null);
        if (this.f437440d != null) {
            try {
                ((WindowManager) a3.f181960a.getSystemService("window")).removeView(this.f437440d);
            } catch (Exception e16) {
                m2.e("MicroMsg.WebViewBagMgr", "remove failed %s", e16);
            }
            this.f437440d = null;
        } else {
            m2.e("MicroMsg.WebViewBagMgr", "unAttachBag mBag null", null);
        }
        d dVar = this.f437441e;
        if (dVar != null) {
            try {
                ((WindowManager) a3.f181960a.getSystemService("window")).removeView(dVar.f437398a);
            } catch (Exception e17) {
                m2.e("MicroMsg.BagCancelController", "whenBagUnAttach remove failed %s", e17);
            }
            this.f437441e = null;
        }
        Iterator it = this.f437445i.iterator();
        if (it.hasNext()) {
            s.e.a(it.next());
            throw null;
        }
    }

    public final void k(int i16) {
        g0 g0Var = g0.INSTANCE;
        s sVar = this.f437444h;
        g0Var.c(11576, sVar.f437431b, Integer.valueOf(i16), 0, Long.valueOf(System.currentTimeMillis() - sVar.f437435f), sVar.f437430a);
    }

    public final void l(String str, int i16, String str2, Bundle bundle, boolean z16) throws JSONException {
        s sVar = this.f437444h;
        if (!z16 || x8.K0(sVar.f437430a)) {
            k(23);
            sVar.f437430a = z2.a(String.format("bagId#%d#%s", Long.valueOf(System.currentTimeMillis()), sVar.f437431b));
        }
        sVar.f437431b = str;
        sVar.f437432c = str2;
        sVar.f437436g = i16;
        sVar.f437435f = System.currentTimeMillis();
        int i17 = n.f437420a;
        JSONObject jSONObject = new JSONObject();
        if (bundle != null) {
            try {
                for (String str3 : bundle.keySet()) {
                    jSONObject.put(str3, new m(bundle.get(str3)));
                }
            } catch (JSONException e16) {
                m2.e("MicroMsg.WebViewBagIntentLogic", "save exp:%s", e16);
            }
        }
        sVar.f437437h = jSONObject;
        sVar.a();
    }

    public final void m() {
        s sVar = this.f437444h;
        m2.j("MicroMsg.WebViewBagMgr", "setAngryInfo mBagInfo.lastActiveTime:%d", Long.valueOf(sVar.f437435f));
        if (this.f437440d == null) {
            return;
        }
        if ("1".equals((String) j1.u().d().m(y2.USERINFO_WEBVIEW_BAG_TEST_INFO_STRING_SYNC, "0"))) {
            this.f437440d.b(CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL, 100, sVar.f437435f + 2000);
        } else {
            this.f437440d.b(3600000, 30000, sVar.f437435f + 3600000);
        }
    }

    public void n(float f16) {
        WebViewBag webViewBag = this.f437440d;
        if (webViewBag == null) {
            return;
        }
        webViewBag.setAlpha(f16);
        if (f16 == 0.0f) {
            this.f437440d.setVisibility(8);
        } else {
            this.f437440d.setVisibility(0);
        }
    }

    public final void o(boolean z16) {
        s sVar = this.f437444h;
        m2.j("MicroMsg.WebViewBagMgr", "showBag url:%s", sVar.f437431b);
        if (!((g70.f) ((h70.j) n0.c(h70.j.class))).ya(a3.f181960a)) {
            m2.s("MicroMsg.WebViewBagMgr", "showBag: no float window permission", null);
            return;
        }
        if (x8.K0(sVar.f437431b)) {
            j();
            return;
        }
        WebViewBag webViewBag = this.f437440d;
        boolean z17 = webViewBag == null;
        if (webViewBag == null) {
            this.f437441e = new d(new p(this));
            WebViewBag webViewBag2 = new WebViewBag(a3.f181960a, null);
            this.f437440d = webViewBag2;
            webViewBag2.setListener(new q(this));
            this.f437440d.setOnClickListener(new r(this));
        }
        n(1.0f);
        this.f437440d.setTouchEnable(true);
        this.f437440d.setIcon(sVar.f437432c);
        m();
        m2.j("MicroMsg.WebViewBagMgr", "bag showed needAttach:%b mCurrentBagId:%s", Boolean.valueOf(z17), sVar.f437430a);
        if (z17) {
            if (!z16) {
                h();
                return;
            }
            this.f437440d.setVisibility(4);
            h();
            this.f437440d.setVisibility(0);
            this.f437440d.d();
            return;
        }
        if (this.f437440d.getVisibility() == 0) {
            m2.j("MicroMsg.WebViewBagMgr", "already showed", null);
            return;
        }
        this.f437440d.setVisibility(0);
        if (z16) {
            this.f437440d.d();
        }
    }
}
