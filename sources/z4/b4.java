package z4;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public abstract class b4 {

    /* renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArrayList f441415a = new CopyOnWriteArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f441416b = new AtomicBoolean(false);

    public abstract Object a(c4 c4Var);

    public abstract Object b(x3 x3Var, Continuation continuation);
}
