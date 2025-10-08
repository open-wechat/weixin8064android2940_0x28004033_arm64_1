package z74;

import b94.x2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.WeakPtr;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes9.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a84.c f442436d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f442437e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f442438f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f442439g;

    public d0(a84.c cVar, q0 q0Var, long j16, long j17) {
        this.f442436d = cVar;
        this.f442437e = q0Var;
        this.f442438f = j16;
        this.f442439g = j17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q0 q0Var = this.f442437e;
        if (!kotlin.jvm.internal.o.b(this.f442436d, q0Var.f442518f) || q0Var.f442519g || q0Var.f442521i) {
            return;
        }
        if (q0Var.f442524o == null) {
            m2.e(q0Var.f442529t, "onEventChanged contextBytes is null, can not call onPlayEvent", null);
            return;
        }
        CopyOnWriteArraySet copyOnWriteArraySet = q0Var.f442517e;
        long j16 = this.f442438f;
        long j17 = this.f442439g;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            x2 x2Var = (x2) ((WeakPtr) it.next()).lock();
            if (x2Var != null) {
                x2Var.m(j16, j16, j17);
            }
        }
    }
}
