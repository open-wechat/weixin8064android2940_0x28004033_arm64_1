package yg;

import android.os.Process;

/* loaded from: classes11.dex */
public class e2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h2 f436361d;

    public e2(h2 h2Var) {
        this.f436361d = h2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f436361d.f436398b = Process.myTid();
    }
}
