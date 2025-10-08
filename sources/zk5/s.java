package zk5;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public abstract class s {
    public static /* synthetic */ void a(t tVar, CancellationException cancellationException, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
        }
        if ((i16 & 1) != 0) {
            cancellationException = null;
        }
        tVar.b(cancellationException);
    }
}
