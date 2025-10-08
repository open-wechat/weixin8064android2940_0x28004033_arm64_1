package z31;

import android.view.View;

/* loaded from: classes8.dex */
public final class r implements View.OnLayoutChangeListener {

    /* renamed from: d */
    public final /* synthetic */ u f441346d;

    public r(u uVar) {
        this.f441346d = uVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        int iAbs = Math.abs(i19 - i17);
        u uVar = this.f441346d;
        int i36 = uVar.f441352g;
        if (iAbs <= i36 || i36 < uVar.f441351f) {
            return;
        }
        uVar.f441355m.post(new q(uVar));
    }
}
