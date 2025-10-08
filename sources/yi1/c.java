package yi1;

import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes3.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f437037d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMNeat7extView f437038e;

    public c(int i16, MMNeat7extView mMNeat7extView) {
        this.f437037d = i16;
        this.f437038e = mMNeat7extView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = e.f437041a;
        int width = this.f437038e.getWidth();
        e.f437042b.put(Integer.valueOf(this.f437037d), Integer.valueOf(width));
    }
}
