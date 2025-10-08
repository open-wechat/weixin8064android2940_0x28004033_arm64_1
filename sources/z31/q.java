package z31;

import android.widget.LinearLayout;

/* loaded from: classes8.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f441345d;

    public q(u uVar) {
        this.f441345d = uVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u uVar = this.f441345d;
        uVar.f441355m.setLayoutParams(new LinearLayout.LayoutParams(-1, uVar.f441352g));
    }
}
