package zg4;

import com.tencent.mm.plugin.walletlock.gesture.ui.GestureGuardLogicUI;

/* loaded from: classes10.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f444755d;

    public y(z zVar) {
        this.f444755d = zVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        z zVar = this.f444755d;
        zVar.f444757b.f171288t.removeCallbacks(this);
        zVar.f444756a.f444730c.b();
        GestureGuardLogicUI gestureGuardLogicUI = zVar.f444757b;
        gestureGuardLogicUI.f171278g = 16;
        gestureGuardLogicUI.S6(1, true);
        zVar.f444757b.P6();
    }
}
