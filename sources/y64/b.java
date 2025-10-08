package y64;

import android.view.Surface;

/* loaded from: classes9.dex */
public interface b {
    static /* synthetic */ void b(b bVar, d74.v vVar, long j16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setProgressListener");
        }
        if ((i16 & 2) != 0) {
            j16 = 200;
        }
        ((v) bVar).I(vVar, j16);
    }

    static /* synthetic */ void e(b bVar, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: prepare");
        }
        if ((i16 & 1) != 0) {
            str = null;
        }
        bVar.d(str);
    }

    static /* synthetic */ void f(b bVar, Surface surface, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSurface");
        }
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        ((v) bVar).J(surface, z16);
    }

    static /* synthetic */ void g(b bVar, int i16, boolean z16, di5.l lVar, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: seekTo");
        }
        if ((i17 & 2) != 0) {
            z16 = false;
        }
        if ((i17 & 4) != 0) {
            lVar = null;
        }
        ((v) bVar).z(i16, z16, lVar);
    }

    static /* synthetic */ void h(b bVar, boolean z16, boolean z17, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pause");
        }
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        if ((i16 & 2) != 0) {
            z17 = false;
        }
        bVar.c(z16, z17);
    }

    static /* synthetic */ void i(b bVar, di5.a aVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stopCdnDownload");
        }
        if ((i16 & 1) != 0) {
            aVar = a.f432396d;
        }
        bVar.a(aVar);
    }

    void a(di5.a aVar);

    void c(boolean z16, boolean z17);

    void d(String str);

    void recycle();

    void stop();
}
