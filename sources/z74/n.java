package z74;

import com.tencent.mm.plugin.ting.media.TingMediaBrowserService;
import gf5.hc0;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f442499d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hc0 f442500e;

    public n(s sVar, hc0 hc0Var) {
        this.f442499d = sVar;
        this.f442500e = hc0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.f442499d.f442543g.iterator();
        while (it.hasNext()) {
            ((TingMediaBrowserService) ((b1) it.next())).R0(this.f442500e);
        }
    }
}
