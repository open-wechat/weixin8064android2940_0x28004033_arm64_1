package zj4;

import com.tencent.mm.plugin.webview.ui.tools.browser.BrowserChooseUI;

/* loaded from: classes6.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BrowserChooseUI f445347d;

    public t(BrowserChooseUI browserChooseUI) {
        this.f445347d = browserChooseUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p pVar = this.f445347d.f173951e;
        pVar.c();
        s.a(pVar.f445338b, 1, pVar.f445340d);
    }
}
