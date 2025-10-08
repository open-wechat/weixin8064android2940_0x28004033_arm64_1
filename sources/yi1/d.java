package yi1;

import android.view.ViewTreeObserver;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes3.dex */
public final class d implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMNeat7extView f437039d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f437040e;

    public d(MMNeat7extView mMNeat7extView, int i16) {
        this.f437039d = mMNeat7extView;
        this.f437040e = i16;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        MMNeat7extView mMNeat7extView = this.f437039d;
        ViewTreeObserver viewTreeObserver = mMNeat7extView.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnPreDrawListener(this);
        }
        mMNeat7extView.post(new c(this.f437040e, mMNeat7extView));
        return true;
    }
}
