package zg4;

import com.tencent.mm.plugin.walletlock.gesture.ui.GestureGuardLogicUI;
import com.tencent.mm.plugin.walletlock.gesture.ui.widget.PatternLockView;

/* loaded from: classes10.dex */
public class a implements c0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PatternLockView f444719a;

    public a(GestureGuardLogicUI gestureGuardLogicUI, PatternLockView patternLockView) {
        this.f444719a = patternLockView;
    }

    @Override // zg4.c0
    public void onDone() {
        PatternLockView patternLockView = this.f444719a;
        patternLockView.b();
        patternLockView.setEnableInput(true);
    }
}
