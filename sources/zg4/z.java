package zg4;

import com.tencent.mm.plugin.walletlock.gesture.ui.GestureGuardLogicUI;

/* loaded from: classes10.dex */
public class z implements c0 {

    /* renamed from: a */
    public final /* synthetic */ d0 f444756a;

    /* renamed from: b */
    public final /* synthetic */ GestureGuardLogicUI f444757b;

    public z(GestureGuardLogicUI gestureGuardLogicUI, d0 d0Var) {
        this.f444757b = gestureGuardLogicUI;
        this.f444756a = d0Var;
    }

    @Override // zg4.c0
    public void onDone() {
        this.f444757b.f171288t.postDelayed(new y(this), 500L);
    }
}
