package zj4;

import com.tencent.mm.plugin.webview.ui.tools.browser.BrowserChooseUI;

/* loaded from: classes6.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f445335d;

    public n(p pVar) {
        this.f445335d = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p pVar = this.f445335d;
        bk4.a aVar = pVar.f445337a;
        dk4.j jVar = pVar.f445342f;
        ((BrowserChooseUI) aVar).getClass();
        if (jVar != null) {
            jVar.show();
        }
        s.b(pVar.f445338b, 1, pVar.f445340d);
    }
}
