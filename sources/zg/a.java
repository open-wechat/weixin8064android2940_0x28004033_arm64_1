package zg;

import android.os.Handler;
import f4.i;
import java.util.concurrent.atomic.AtomicReference;
import yg.c1;

/* loaded from: classes11.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f444624d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f444625e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f444626f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Handler f444627g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i f444628h;

    public a(c cVar, AtomicReference atomicReference, b bVar, long j16, Handler handler, i iVar) {
        this.f444624d = atomicReference;
        this.f444625e = bVar;
        this.f444626f = j16;
        this.f444627g = handler;
        this.f444628h = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        AtomicReference atomicReference = this.f444624d;
        c1 c1Var = (c1) atomicReference.get();
        i iVar = this.f444628h;
        Handler handler = this.f444627g;
        long j16 = this.f444626f;
        if (c1Var == null) {
            c1 c1Var2 = (c1) iVar.get();
            c1Var2.I();
            atomicReference.set(c1Var2);
            handler.postDelayed(this, j16);
            return;
        }
        atomicReference.set(null);
        c1Var.l();
        if (this.f444625e.a(c1Var, j16)) {
            handler.getLooper().quit();
            return;
        }
        c1 c1Var3 = (c1) iVar.get();
        c1Var3.I();
        atomicReference.set(c1Var3);
        handler.postDelayed(this, j16);
    }
}
