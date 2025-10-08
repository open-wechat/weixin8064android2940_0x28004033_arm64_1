package yi5;

import gk5.c0;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final class j implements c0 {

    /* renamed from: b, reason: collision with root package name */
    public static final j f437117b = new j();

    @Override // gk5.c0
    public void a(ti5.g descriptor, List unresolvedSuperClasses) {
        o.g(descriptor, "descriptor");
        o.g(unresolvedSuperClasses, "unresolvedSuperClasses");
        throw new IllegalStateException("Incomplete hierarchy for class " + descriptor.getName() + ", unresolved classes " + unresolvedSuperClasses);
    }

    @Override // gk5.c0
    public void b(ti5.d descriptor) {
        o.g(descriptor, "descriptor");
        throw new IllegalStateException("Cannot infer visibility for " + descriptor);
    }
}
