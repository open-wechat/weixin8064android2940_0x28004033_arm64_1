package yw4;

import com.tencent.mm.ui.blur.BlurView;

/* loaded from: classes7.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f440159d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BlurView f440160e;

    public g(BlurView blurView, boolean z16) {
        this.f440160e = blurView;
        this.f440159d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f440160e.f186391d.c(this.f440159d);
    }
}
