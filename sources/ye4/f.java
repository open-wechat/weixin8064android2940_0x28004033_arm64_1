package ye4;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.plugin.wallet.ui.WXPayJsApiKindaEntranceUI;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes7.dex */
public class f implements r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WXPayJsApiKindaEntranceUI f435254d;

    public f(WXPayJsApiKindaEntranceUI wXPayJsApiKindaEntranceUI) {
        this.f435254d = wXPayJsApiKindaEntranceUI;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        ((t0) t0.f344539d).A("WXPayJsApiKindaEntranceUIObserver");
        m2.j("MicroMsg.WXPayJsApiKindaEntranceUI", "callback ret is\uff1a%s", bundle.getString("ret", "fail"));
        Intent intent = new Intent();
        intent.putExtras(bundle);
        this.f435254d.setResult(-1, intent);
        this.f435254d.finish();
    }
}
