package zk5;

import java.util.concurrent.CancellationException;
import kotlinx.coroutines.d2;

/* loaded from: classes11.dex */
public abstract class d0 {
    public static final void a(t0 t0Var, Throwable th6) {
        if (th6 != null) {
            cancellationExceptionA = th6 instanceof CancellationException ? (CancellationException) th6 : null;
            if (cancellationExceptionA == null) {
                cancellationExceptionA = d2.a("Channel was consumed, consumer had failed", th6);
            }
        }
        t0Var.b(cancellationExceptionA);
    }
}
