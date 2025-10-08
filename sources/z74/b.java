package z74;

import b94.e2;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    public static final a f442414b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    public static boolean f442415c;

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f442416a = new ConcurrentHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized e2 a(String taskId, g74.a tingBizType, boolean z16) {
        b0 b0VarA;
        kotlin.jvm.internal.o.g(taskId, "taskId");
        kotlin.jvm.internal.o.g(tingBizType, "tingBizType");
        a aVar = f442414b;
        synchronized (aVar) {
            b0VarA = aVar.a(tingBizType, null);
        }
        e2 e2VarJ0 = b0VarA.j0();
        if (e2VarJ0 == 0) {
            return null;
        }
        if (z16) {
            this.f442416a.put(((do5.n) e2VarJ0).g0(), b0VarA);
        }
        return e2VarJ0;
    }
}
