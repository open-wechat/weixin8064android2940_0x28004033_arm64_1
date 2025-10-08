package y64;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayerListener;

/* loaded from: classes14.dex */
public final class e0 implements ITPPlayerListener.IOnStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f432405d;

    public e0(f0 f0Var) {
        this.f432405d = f0Var;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnStateChangeListener
    public final void onStateChange(int i16, int i17) {
        f0 f0Var = this.f432405d;
        m2.j(f0Var.e(), "state from:" + i16 + " to:" + i17 + " id:" + f0Var.f432414i, null);
        if (i17 == 4) {
            f0Var.f432413h = System.currentTimeMillis() - f0Var.f432412g;
            m2.j(f0Var.e(), "prepared cost:" + f0Var.f432413h + " id:" + f0Var.f432414i, null);
        }
        ITPPlayerListener.IOnStateChangeListener iOnStateChangeListener = f0Var.f432422q;
        if (iOnStateChangeListener != null) {
            iOnStateChangeListener.onStateChange(i16, i17);
        }
    }
}
