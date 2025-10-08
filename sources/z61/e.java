package z61;

import android.view.View;
import android.view.Window;

/* loaded from: classes8.dex */
public class e implements View.OnSystemUiVisibilityChangeListener {

    /* renamed from: a */
    public final /* synthetic */ Window f442051a;

    /* renamed from: b */
    public final /* synthetic */ int f442052b;

    public e(f fVar, Window window, int i16) {
        this.f442051a = window;
        this.f442052b = i16;
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public void onSystemUiVisibilityChange(int i16) {
        if ((i16 & 4) == 0) {
            this.f442051a.getDecorView().setSystemUiVisibility(this.f442052b);
        }
    }
}
