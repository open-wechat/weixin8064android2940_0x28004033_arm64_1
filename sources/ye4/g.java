package ye4;

import com.tencent.mm.plugin.wallet.ui.WXPayJsApiKindaEntranceUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f435255d;

    public g(h hVar) {
        this.f435255d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f435255d;
        m2.j("MicroMsg.WXPayJsApiKindaEntranceUI", "execute finish logic if in font page\uff1a%s", Boolean.valueOf(hVar.f435256d.f169113e));
        WXPayJsApiKindaEntranceUI wXPayJsApiKindaEntranceUI = hVar.f435256d;
        if (!wXPayJsApiKindaEntranceUI.f169113e || wXPayJsApiKindaEntranceUI.isFinishing() || hVar.f435256d.isDestroyed()) {
            return;
        }
        hVar.f435256d.setResult(0);
        hVar.f435256d.finish();
    }
}
