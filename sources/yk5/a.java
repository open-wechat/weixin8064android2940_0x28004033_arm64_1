package yk5;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.h3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q;
import kotlinx.coroutines.r;
import kotlinx.coroutines.r1;
import kotlinx.coroutines.u2;
import th5.l;

/* loaded from: classes12.dex */
public final class a extends d {
    private volatile a _immediate;

    /* renamed from: e */
    public final Handler f437511e;

    /* renamed from: f */
    public final String f437512f;

    /* renamed from: g */
    public final boolean f437513g;

    /* renamed from: h */
    public final a f437514h;

    public a(Handler handler, String str, boolean z16) {
        super(null);
        this.f437511e = handler;
        this.f437512f = str;
        this.f437513g = z16;
        this._immediate = z16 ? this : null;
        a aVar = this._immediate;
        if (aVar == null) {
            aVar = new a(handler, str, true);
            this._immediate = aVar;
        }
        this.f437514h = aVar;
    }

    public boolean equals(Object obj) {
        return (obj instanceof a) && ((a) obj).f437511e == this.f437511e;
    }

    public int hashCode() {
        return System.identityHashCode(this.f437511e);
    }

    @Override // kotlinx.coroutines.h1
    public r1 k(long j16, final Runnable runnable, l lVar) {
        if (j16 > 4611686018427387903L) {
            j16 = 4611686018427387903L;
        }
        if (this.f437511e.postDelayed(runnable, j16)) {
            return new r1() { // from class: yk5.a$$a
                @Override // kotlinx.coroutines.r1
                public final void dispose() {
                    this.f437515d.f437511e.removeCallbacks(runnable);
                }
            };
        }
        z(lVar, runnable);
        return h3.f293123d;
    }

    @Override // kotlinx.coroutines.h1
    public void n(long j16, q qVar) {
        b bVar = new b(qVar, this);
        if (j16 > 4611686018427387903L) {
            j16 = 4611686018427387903L;
        }
        if (!this.f437511e.postDelayed(bVar, j16)) {
            z(((r) qVar).f293222e, bVar);
        } else {
            ((r) qVar).l(new c(this, bVar));
        }
    }

    @Override // kotlinx.coroutines.o0
    public void t(l lVar, Runnable runnable) {
        if (this.f437511e.post(runnable)) {
            return;
        }
        z(lVar, runnable);
    }

    @Override // kotlinx.coroutines.o0
    public String toString() {
        a aVar;
        String str;
        o0 o0Var = p1.f293214a;
        f3 f3Var = b0.f293133a;
        if (this == f3Var) {
            str = "Dispatchers.Main";
        } else {
            try {
                aVar = ((a) f3Var).f437514h;
            } catch (UnsupportedOperationException unused) {
                aVar = null;
            }
            str = this == aVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.f437512f;
        if (string == null) {
            string = this.f437511e.toString();
        }
        if (!this.f437513g) {
            return string;
        }
        return string + ".immediate";
    }

    @Override // kotlinx.coroutines.o0
    public boolean v(l lVar) {
        return (this.f437513g && o.b(Looper.myLooper(), this.f437511e.getLooper())) ? false : true;
    }

    public final void z(l lVar, Runnable runnable) {
        u2.b(lVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        p1.f293216c.t(lVar, runnable);
    }

    public a(Handler handler, String str, int i16, i iVar) {
        this(handler, (i16 & 2) != 0 ? null : str, false);
    }
}
