package z74;

import com.tencent.mm.plugin.ting.media.TingMediaBrowserService;
import gf5.hc0;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f442440d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hc0 f442441e;

    public d1(i1 i1Var, hc0 hc0Var) {
        this.f442440d = i1Var;
        this.f442441e = hc0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.f442440d.f442475h.iterator();
        while (it.hasNext()) {
            ((TingMediaBrowserService) ((b1) it.next())).R0(this.f442441e);
        }
    }
}
