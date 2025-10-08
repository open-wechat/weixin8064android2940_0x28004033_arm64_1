package z74;

import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import b94.p3;
import b94.q3;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.ic0;
import gf5.kc0;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes14.dex */
public final class a1 extends p3 {
    public volatile boolean A;

    /* renamed from: d, reason: collision with root package name */
    public AudioTrack f442394d;

    /* renamed from: e, reason: collision with root package name */
    public final List f442395e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final ReentrantLock f442396f;

    /* renamed from: g, reason: collision with root package name */
    public final Condition f442397g;

    /* renamed from: h, reason: collision with root package name */
    public int f442398h;

    /* renamed from: i, reason: collision with root package name */
    public int f442399i;

    /* renamed from: m, reason: collision with root package name */
    public int f442400m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f442401n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f442402o;

    /* renamed from: p, reason: collision with root package name */
    public byte[] f442403p;

    /* renamed from: q, reason: collision with root package name */
    public int f442404q;

    /* renamed from: r, reason: collision with root package name */
    public int f442405r;

    /* renamed from: s, reason: collision with root package name */
    public int f442406s;

    /* renamed from: t, reason: collision with root package name */
    public int f442407t;

    /* renamed from: u, reason: collision with root package name */
    public q3 f442408u;

    /* renamed from: v, reason: collision with root package name */
    public int f442409v;

    /* renamed from: w, reason: collision with root package name */
    public r0 f442410w;

    /* renamed from: x, reason: collision with root package name */
    public final List f442411x;

    /* renamed from: y, reason: collision with root package name */
    public final List f442412y;

    /* renamed from: z, reason: collision with root package name */
    public final String f442413z;

    public a1() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f442396f = reentrantLock;
        this.f442397g = reentrantLock.newCondition();
        r0 r0Var = r0.f442531d;
        this.f442410w = r0Var;
        ph5.p0 p0Var = ph5.p0.f327427d;
        this.f442411x = p0Var;
        this.f442412y = p0Var;
        this.f442413z = "MicroMsg.TingPlatformStreamPlayer";
        ic0 ic0Var = ic0.unknown;
        ic0 ic0Var2 = ic0.Error;
        ic0 ic0Var3 = ic0.Stop;
        this.f442411x = ph5.c0.i(ph5.c0.i(ic0Var, ic0Var, ic0Var2, ic0Var2, ic0Var2), ph5.c0.i(ic0Var3, ic0Var, ic0.PlayStart, ic0Var2, ic0Var2), ph5.c0.i(ic0Var3, ic0Var2, ic0Var, ic0.Pause, ic0.PlayEnd), ph5.c0.i(ic0Var3, ic0Var2, ic0.Resume, ic0Var, ic0Var2), ph5.c0.i(ic0Var3, ic0Var2, ic0Var, ic0Var, ic0Var));
        kc0 kc0Var = kc0.Idle;
        this.f442412y = ph5.c0.i(kc0Var, kc0Var, kc0.Playing, kc0.Paused, kc0Var);
        o0(r0Var);
        m2.j("MicroMsg.TingPlatformStreamPlayer", "TingPlatformStreamPlayer initialized", null);
    }

    public static final byte[] g0(a1 a1Var) {
        List list;
        ReentrantLock reentrantLock = a1Var.f442396f;
        reentrantLock.lock();
        while (true) {
            list = a1Var.f442395e;
            try {
                if (!((ArrayList) list).isEmpty() || a1Var.f442401n || !a1Var.f442402o || a1Var.f442403p != null) {
                    break;
                }
                a1Var.f442397g.await();
            } finally {
                reentrantLock.unlock();
            }
        }
        byte[] bArr = a1Var.f442403p;
        if (!a1Var.f442401n && bArr == null) {
            ArrayList arrayList = (ArrayList) list;
            if (!arrayList.isEmpty()) {
                bArr = (byte[]) arrayList.remove(0);
                m2.j(a1Var.f442413z, "dequeueBuffer " + bArr.length, null);
            }
        }
        return bArr;
    }

    public final void j0() {
        ReentrantLock reentrantLock;
        ((rd5.t0) rd5.t0.f344539d).g(new v0(this));
        this.f442396f.lock();
        try {
            this.f442401n = true;
            this.f442397g.signalAll();
            this.f442396f.unlock();
            this.f442398h = 0;
            this.f442399i = 0;
            this.f442400m = 0;
            this.f442403p = null;
            this.f442404q = 0;
            this.f442405r = 0;
            this.f442402o = false;
            reentrantLock = this.f442396f;
            reentrantLock.lock();
            try {
                ((ArrayList) this.f442395e).clear();
                reentrantLock.unlock();
                o0(r0.f442531d);
            } finally {
                reentrantLock.unlock();
            }
        } catch (Throwable th6) {
            reentrantLock = this.f442396f;
            throw th6;
        }
    }

    public final void o0(r0 r0Var) {
        r0 r0Var2 = this.f442410w;
        if (r0Var != r0Var2) {
            ic0 ic0Var = (ic0) ((List) this.f442411x.get(r0Var2.ordinal())).get(r0Var.ordinal());
            int i16 = ((kc0) this.f442412y.get(r0Var.ordinal())).f241619d;
            m2.j(this.f442413z, "setPlayerState from " + this.f442410w + " to " + r0Var + ", playEvent " + ic0Var, null);
            this.f442410w = r0Var;
            if (this.f442408u == null || ic0Var == ic0.unknown) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new x0(this, i16, ic0Var));
        }
    }
}
