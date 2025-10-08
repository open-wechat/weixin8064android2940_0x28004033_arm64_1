package zc1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d f443478d;

    public c(d dVar) {
        this.f443478d = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        e eVar = this.f443478d.f443482e;
        synchronized (eVar) {
            m2.j("MicroMsg.AppBrandHistoryListLogic", "done", null);
            eVar.f443486g = true;
            eVar.f443485f = false;
            Iterator it = eVar.f443484e.iterator();
            while (it.hasNext()) {
                x xVar = (x) it.next();
                if (xVar != null) {
                    ((com.tencent.mm.ui.chatting.presenter.b) xVar).a(eVar.f443483d);
                }
            }
            eVar.f443484e.clear();
        }
    }
}
