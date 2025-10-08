package yf3;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI;

/* loaded from: classes.dex */
public class je implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SayHiWithSnsPermissionUI f435675a;

    public je(SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI) {
        this.f435675a = sayHiWithSnsPermissionUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI = this.f435675a;
        sayHiWithSnsPermissionUI.hideVKB();
        if (z16) {
            return;
        }
        String str2 = "https://" + com.tencent.mm.sdk.platformtools.w9.a(R.string.fyn) + "/cgi-bin/mmsupport-bin/newreadtemplate?t=contact/faq1&wechat_real_lang=" + com.tencent.mm.sdk.platformtools.k2.f(sayHiWithSnsPermissionUI);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str2);
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        oq4.l.j(sayHiWithSnsPermissionUI.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
