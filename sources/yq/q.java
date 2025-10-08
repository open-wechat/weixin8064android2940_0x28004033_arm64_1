package yq;

import android.app.Activity;
import com.tencent.mm.ext.ui.SwipeBackActivity;
import com.tencent.mm.ext.ui.SwipeBackLayout;

/* loaded from: classes12.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f438422d;

    public q(r rVar) {
        this.f438422d = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        r rVar = this.f438422d;
        SwipeBackLayout swipeBackLayout = rVar.f438423a.f438425e.f438428c;
        if (swipeBackLayout.E != null) {
            if (swipeBackLayout.getContext() instanceof Activity) {
                SwipeBackLayout swipeBackLayout2 = rVar.f438423a.f438425e.f438428c;
                if (swipeBackLayout2.A != null) {
                    if (swipeBackLayout2.D) {
                        ((Activity) swipeBackLayout2.getContext()).getWindow().getDecorView().setBackground(rVar.f438423a.f438425e.f438428c.A);
                    }
                    rVar.f438423a.f438425e.f438428c.A = null;
                }
            }
            ((SwipeBackActivity) rVar.f438423a.f438425e.f438428c.E).onSwipeBack();
            rc.c.a("MicroMsg.SwipeBackLayout", "ashutest:: on onSwipeBack", new Object[0]);
        }
        k.b(1.0f);
        rVar.f438423a.f438425e.f438428c.f61872w = false;
    }
}
