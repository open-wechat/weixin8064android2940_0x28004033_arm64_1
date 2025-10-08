package yd5;

import android.os.Handler;
import android.os.Looper;
import ee5.o;

/* loaded from: classes11.dex */
public class h implements j {

    /* renamed from: d, reason: collision with root package name */
    public final xd5.a f435036d;

    public h(i iVar) {
        this.f435036d = ee5.b.d() == null ? new xd5.b(new Handler(Looper.myLooper())) : new o(ee5.b.d(), null);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f435036d.post(runnable);
    }

    @Override // yd5.j
    public String getTag() {
        xd5.a aVar = this.f435036d;
        return aVar instanceof o ? aVar.getSerialTag() : ee5.b.c(aVar.getLooper());
    }

    @Override // yd5.j
    public void j() {
        this.f435036d.removeCallbacksAndMessages(null);
    }
}
