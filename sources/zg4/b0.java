package zg4;

import com.tencent.mm.plugin.walletlock.gesture.ui.GestureGuardLogicUI;

/* loaded from: classes10.dex */
public class b0 implements c0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f444723a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GestureGuardLogicUI f444724b;

    public b0(GestureGuardLogicUI gestureGuardLogicUI, d0 d0Var) {
        this.f444724b = gestureGuardLogicUI;
        this.f444723a = d0Var;
    }

    @Override // zg4.c0
    public void onDone() {
        this.f444724b.f171278g = 0;
        d0 d0Var = this.f444723a;
        d0Var.f444730c.b();
        d0Var.f444730c.setEnableInput(true);
    }
}
