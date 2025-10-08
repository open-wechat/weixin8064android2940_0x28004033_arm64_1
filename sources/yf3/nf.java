package yf3;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI3;

/* loaded from: classes.dex */
public class nf implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SayHiWithSnsPermissionUI3 f435781a;

    public nf(SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3) {
        this.f435781a = sayHiWithSnsPermissionUI3;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3 = this.f435781a;
        sayHiWithSnsPermissionUI3.hideVKB();
        if (z16) {
            return;
        }
        String str2 = "https://" + com.tencent.mm.sdk.platformtools.w9.a(R.string.fyn) + "/cgi-bin/mmsupport-bin/newreadtemplate?t=contact/faq1&wechat_real_lang=" + com.tencent.mm.sdk.platformtools.k2.f(sayHiWithSnsPermissionUI3);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str2);
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        oq4.l.j(sayHiWithSnsPermissionUI3.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
