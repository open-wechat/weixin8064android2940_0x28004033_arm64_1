package yp1;

import android.view.View;

/* loaded from: classes13.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f438306d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f438307e;

    public g(q qVar, View view, boolean z16) {
        this.f438306d = view;
        this.f438307e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f438306d.setPressed(this.f438307e);
    }
}
