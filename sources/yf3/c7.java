package yf3;

import android.content.Intent;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class c7 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e7 f435450a;

    public c7(e7 e7Var) {
        this.f435450a = e7Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("https://");
        sb6.append(com.tencent.mm.sdk.platformtools.w9.a(R.string.fyn));
        sb6.append("/cgi-bin/mmsupport-bin/newreadtemplate?t=contact/faq1&wechat_real_lang=");
        e7 e7Var = this.f435450a;
        sb6.append(com.tencent.mm.sdk.platformtools.k2.f(e7Var.getContext()));
        String string = sb6.toString();
        Intent intent = new Intent();
        intent.putExtra("rawUrl", string);
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        oq4.l.j(e7Var.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
