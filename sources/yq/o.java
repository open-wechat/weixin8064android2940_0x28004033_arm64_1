package yq;

import android.app.Activity;
import com.tencent.mm.ext.ui.SwipeBackActivity;
import com.tencent.mm.ext.ui.SwipeBackLayout;

/* loaded from: classes12.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f438420d;

    public o(t tVar) {
        this.f438420d = tVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        t tVar = this.f438420d;
        if (tVar.f438428c.E != null) {
            rc.c.c("MicroMsg.SwipeBackLayout", "ashutest:: on popOut", new Object[0]);
            if (tVar.f438428c.getContext() instanceof Activity) {
                SwipeBackLayout swipeBackLayout = tVar.f438428c;
                if (swipeBackLayout.A != null) {
                    if (swipeBackLayout.D) {
                        ((Activity) swipeBackLayout.getContext()).getWindow().getDecorView().setBackground(tVar.f438428c.A);
                    }
                    tVar.f438428c.A = null;
                }
            }
            ((SwipeBackActivity) tVar.f438428c.E).onSwipeBack();
        }
        tVar.f438428c.f61872w = false;
    }
}
