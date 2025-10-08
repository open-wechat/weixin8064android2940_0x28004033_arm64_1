package yf3;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.PermissionSettingUI2;

/* loaded from: classes.dex */
public class na implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public final /* synthetic */ PermissionSettingUI2 f435776a;

    public na(PermissionSettingUI2 permissionSettingUI2) {
        this.f435776a = permissionSettingUI2;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        PermissionSettingUI2 permissionSettingUI2 = this.f435776a;
        permissionSettingUI2.hideVKB();
        if (z16) {
            return;
        }
        String str2 = "https://" + com.tencent.mm.sdk.platformtools.w9.a(R.string.fyn) + "/cgi-bin/mmsupport-bin/newreadtemplate?t=contact/faq1&wechat_real_lang=" + com.tencent.mm.sdk.platformtools.k2.f(permissionSettingUI2);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str2);
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        oq4.l.j(permissionSettingUI2.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
