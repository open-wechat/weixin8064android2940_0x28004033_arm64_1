package yd5;

import rd5.t0;

/* loaded from: classes.dex */
public class b implements j {
    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        ((t0) t0.f344539d).p(runnable);
    }

    @Override // yd5.j
    public String getTag() {
        return "IOScheduler@" + hashCode();
    }

    @Override // yd5.j
    public void j() {
    }
}
