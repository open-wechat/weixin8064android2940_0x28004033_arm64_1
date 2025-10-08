package z22;

import android.view.View;

/* loaded from: classes3.dex */
public final class j0 extends View {
    @Override // android.view.View
    public void setAlpha(float f16) {
        super.setAlpha(Math.min(0.8f, f16));
    }
}
