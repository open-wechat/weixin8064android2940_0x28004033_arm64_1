package yv2;

import com.tencent.mm.plugin.game.ui.tab.GameTabWidget;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f440016d;

    public d(e eVar) {
        this.f440016d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        e eVar = this.f440016d;
        m2.j("MicroMsg.GameTabBridgeUI", "load tools process, web page load time:%d", Long.valueOf(jCurrentTimeMillis - eVar.f440017d));
        if (GameTabWidget.f133318f == eVar.f440019f.hashCode()) {
            GameTabWidget.d(eVar.f440019f, eVar.f440018e, false, true, true, false);
        } else {
            m2.j("MicroMsg.GameTabBridgeUI", "GameTabWidget.mHashCode(%d) != hashCode(%d), dont need turn page!", Integer.valueOf(GameTabWidget.f133318f), Integer.valueOf(eVar.f440019f.hashCode()));
        }
    }
}
