package zk5;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public interface t0 {
    void b(CancellationException cancellationException);

    kotlinx.coroutines.selects.g h();

    Object i();

    boolean isEmpty();

    y iterator();

    Object j(Continuation continuation);

    boolean l();

    Object n(Continuation continuation);
}
