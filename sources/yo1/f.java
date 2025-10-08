package yo1;

import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f438139a;

    /* renamed from: b, reason: collision with root package name */
    public final d f438140b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f438141c;

    public f(j jVar, String username, d textureWrapper) {
        o.g(username, "username");
        o.g(textureWrapper, "textureWrapper");
        this.f438139a = username;
        this.f438140b = textureWrapper;
        this.f438141c = textureWrapper.f438131b;
        new ReentrantReadWriteLock();
    }
}
