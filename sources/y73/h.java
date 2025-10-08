package y73;

import a83.m;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.sdk.platformtools.m2;
import f83.j;
import java.io.Closeable;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.y0;
import oh5.n;
import th5.l;
import x73.k;

/* loaded from: classes13.dex */
public final class h implements Closeable {

    /* renamed from: d, reason: collision with root package name */
    public final Set f432778d = new LinkedHashSet();

    /* renamed from: e, reason: collision with root package name */
    public boolean f432779e = true;

    /* renamed from: f, reason: collision with root package name */
    public final a83.f f432780f;

    /* renamed from: g, reason: collision with root package name */
    public final j f432781g;

    /* renamed from: h, reason: collision with root package name */
    public final f83.b f432782h;

    /* renamed from: i, reason: collision with root package name */
    public final b83.j f432783i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f432784m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f432785n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f432786o;

    public h() {
        um0.h hVar;
        a83.f fVar = new a83.f();
        m2.j("MicroMsg.MTR.GLDispatcher", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        m2.j("MicroMsg.MTR.GLDispatcher", "create new worker", null);
        x73.f fVar2 = new x73.f(0, 1, null);
        x73.f fVar3 = fVar.f1582e;
        EGLContext eGLContext = (fVar3 == null || (hVar = fVar3.f421263e) == null || (eGLContext = hVar.f374258c) == null) ? EGL14.EGL_NO_CONTEXT : eGLContext;
        m2.j(fVar2.f421259a, "bindGLEnvironment", null);
        ((HandlerThread) ((n) fVar2.f421261c).getValue()).start();
        ((Handler) ((n) fVar2.f421262d).getValue()).post(new x73.b(fVar2, eGLContext));
        fVar.f1582e = fVar2;
        m2.j("MicroMsg.MTR.GLDispatcher", "create main GLThread", null);
        b(this, fVar, null, 1, 1, null);
        this.f432780f = fVar;
        j jVar = new j(fVar);
        b(this, jVar, fVar.plus(m.f1591f), 0, 2, null);
        this.f432781g = jVar;
        f83.b bVar = new f83.b();
        b(this, bVar, null, 0, 3, null);
        this.f432782h = bVar;
        b83.j jVar2 = new b83.j(y0.a(fVar.plus(r3.a(null, 1, null))));
        b(this, jVar2, null, 0, 3, null);
        this.f432783i = jVar2;
        this.f432784m = oh5.h.a(new e(this));
        this.f432785n = oh5.h.a(new g(this));
        this.f432786o = oh5.h.a(new f(this));
    }

    public static Object b(h hVar, Object obj, l lVar, int i16, int i17, Object obj2) {
        if ((i17 & 1) != 0) {
            lVar = null;
        }
        if ((i17 & 2) != 0) {
            i16 = 0;
        }
        hVar.getClass();
        if ((obj instanceof Closeable ? (Closeable) obj : null) != null) {
            m2.j("MicroMsg.MTR.MTRContext", "register " + obj, null);
            hVar.f432778d.add(new b((Closeable) obj, lVar, i16));
        }
        return obj;
    }

    public final k a() {
        return (k) ((n) this.f432785n).getValue();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m2.j("MicroMsg.MTR.MTRContext", "close", null);
        this.f432779e = false;
        kotlinx.coroutines.l.d(y0.b(), null, null, new d(this, null), 3, null);
    }
}
