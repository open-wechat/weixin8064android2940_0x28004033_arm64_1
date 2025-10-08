package yi5;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import lj5.x;

/* loaded from: classes14.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final x f437105a;

    /* renamed from: b, reason: collision with root package name */
    public final h f437106b;

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f437107c;

    public a(x resolver, h kotlinClassFinder) {
        o.g(resolver, "resolver");
        o.g(kotlinClassFinder, "kotlinClassFinder");
        this.f437105a = resolver;
        this.f437106b = kotlinClassFinder;
        this.f437107c = new ConcurrentHashMap();
    }
}
