package yd0;

import android.os.HandlerThread;
import kotlin.jvm.internal.o;
import lc0.y;
import um0.i;
import wm4.k4;

/* loaded from: classes13.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f434840d;

    public g(h hVar) {
        this.f434840d = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        um0.g gVar = i.f374260a;
        h hVar = this.f434840d;
        um0.h hVar2 = hVar.f434846f;
        if (hVar2 == null) {
            o.o("mEGLEnvironment");
            throw null;
        }
        gVar.s(hVar2);
        hVar.f434842b.quit();
        HandlerThread handlerThread = hVar.f434844d;
        if (handlerThread == null) {
            o.o("callbackThread");
            throw null;
        }
        handlerThread.quit();
        y yVar = hVar.f434850j;
        if (yVar != null) {
            ((k4) yVar).o();
        }
        hVar.f434850j = null;
    }
}
