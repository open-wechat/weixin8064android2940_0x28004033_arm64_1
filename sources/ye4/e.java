package ye4;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.plugin.wallet.ui.WXPayJsApiKindaEntranceUI;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes7.dex */
public class e implements r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WXPayJsApiKindaEntranceUI f435253d;

    public e(WXPayJsApiKindaEntranceUI wXPayJsApiKindaEntranceUI) {
        this.f435253d = wXPayJsApiKindaEntranceUI;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        ((t0) t0.f344539d).A("WXPayJsApiKindaEntranceUIObserver");
        String string = ((Bundle) obj).getString("ret", "fail");
        m2.j("MicroMsg.WXPayJsApiKindaEntranceUI", "callback ret is\uff1a%s", string);
        if (string.contains("ok")) {
            this.f435253d.setResult(-1);
        } else if (string.contains("cancel")) {
            this.f435253d.setResult(0);
        } else {
            this.f435253d.setResult(-1000);
        }
        this.f435253d.finish();
    }
}
