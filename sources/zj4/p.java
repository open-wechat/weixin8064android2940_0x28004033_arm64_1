package zj4;

import android.content.Intent;
import com.tencent.mm.plugin.webview.ui.tools.browser.BrowserChooseUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final bk4.a f445337a;

    /* renamed from: b, reason: collision with root package name */
    public long f445338b;

    /* renamed from: c, reason: collision with root package name */
    public final List f445339c;

    /* renamed from: d, reason: collision with root package name */
    public int f445340d;

    /* renamed from: e, reason: collision with root package name */
    public int f445341e;

    /* renamed from: f, reason: collision with root package name */
    public dk4.j f445342f;

    /* renamed from: g, reason: collision with root package name */
    public final d f445343g;

    /* renamed from: h, reason: collision with root package name */
    public final g f445344h;

    public p(bk4.a uiModel) {
        kotlin.jvm.internal.o.g(uiModel, "uiModel");
        this.f445337a = uiModel;
        this.f445339c = new ArrayList();
        this.f445341e = -1;
        this.f445343g = new d(this);
        this.f445344h = new g(this);
    }

    public static final void a(p pVar, int i16) {
        pVar.getClass();
        Intent intent = new Intent();
        intent.putExtra("show_webview_menu", i16 != 5);
        pVar.b(0, intent);
        s.a(pVar.f445338b, i16, pVar.f445340d);
    }

    public final void b(int i16, Intent intent) {
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Boolean.valueOf(intent == null);
        m2.j("MicroMsg.BrowserChooseController", "finishUI resultCode: %d, data == null: %b", objArr);
        BrowserChooseUI browserChooseUI = (BrowserChooseUI) this.f445337a;
        browserChooseUI.setResult(i16, intent);
        browserChooseUI.finish();
    }

    public final void c() {
        m2.j("MicroMsg.BrowserChooseController", "showBrowserChooseDialog", null);
        BrowserChooseUI browserChooseUI = (BrowserChooseUI) this.f445337a;
        dk4.b bVar = new dk4.b(browserChooseUI.getContext());
        bVar.setOnKeyListener(new i(bVar, this));
        bVar.setOnCancelListener(new j(this));
        bVar.f212166h = this.f445343g;
        List list = this.f445339c;
        kotlin.jvm.internal.o.g(list, "list");
        bVar.f212164f = list;
        Intent intent = (Intent) browserChooseUI.getIntent().getParcelableExtra("targetintent");
        bVar.f212167i = intent != null ? intent.getBooleanExtra("show_browser_setting_entry", false) : false;
        browserChooseUI.getClass();
        bVar.show();
    }
}
