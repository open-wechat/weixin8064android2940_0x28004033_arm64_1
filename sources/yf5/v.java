package yf5;

import java.util.TimerTask;

/* loaded from: classes14.dex */
public class v extends TimerTask {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f436269d;

    public v(a1 a1Var) {
        this.f436269d = a1Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        a1 a1Var = this.f436269d;
        a1Var.getClass();
        a1Var.w(new x(a1Var));
    }
}
