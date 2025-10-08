package yo1;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final d f438133a;

    /* renamed from: b, reason: collision with root package name */
    public final d f438134b;

    /* renamed from: c, reason: collision with root package name */
    public final d f438135c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f438136d;

    /* renamed from: e, reason: collision with root package name */
    public final ReentrantLock f438137e;

    /* renamed from: f, reason: collision with root package name */
    public xo1.g f438138f;

    public e(j jVar, String username, d yGLTextureObject, d uGLTextureObject, d vGLTextureObject) {
        o.g(username, "username");
        o.g(yGLTextureObject, "yGLTextureObject");
        o.g(uGLTextureObject, "uGLTextureObject");
        o.g(vGLTextureObject, "vGLTextureObject");
        this.f438133a = yGLTextureObject;
        this.f438134b = uGLTextureObject;
        this.f438135c = vGLTextureObject;
        this.f438136d = true;
        this.f438137e = new ReentrantLock();
    }
}
