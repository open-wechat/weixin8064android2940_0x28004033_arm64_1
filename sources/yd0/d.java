package yd0;

import android.opengl.EGLDisplay;
import di5.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import lc0.y;
import um0.i;
import wm4.k4;

/* loaded from: classes13.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f434835d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f434836e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f434837f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f434838g;

    public d(h hVar, l lVar, String str, float f16) {
        this.f434835d = hVar;
        this.f434836e = lVar;
        this.f434837f = str;
        this.f434838g = f16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.f434835d;
        List list = hVar.f434853m;
        l lVar = this.f434836e;
        synchronized (list) {
            ((ArrayList) hVar.f434853m).add(lVar);
        }
        um0.g gVar = i.f374260a;
        gVar.f();
        h hVar2 = this.f434835d;
        y yVar = hVar2.f434850j;
        if (yVar != null) {
            ((k4) yVar).g(this.f434837f, this.f434838g);
            y.c(yVar, hVar2.f434848h, hVar2.f434849i, 0L, 0, false, false, false, 124, null);
        }
        h hVar3 = this.f434835d;
        synchronized (hVar3.f434853m) {
            if (((ArrayList) hVar3.f434853m).size() > 0) {
                ((l) ((ArrayList) hVar3.f434853m).remove(0)).invoke(gVar.t(hVar3.f434849i, hVar3.f434851k, hVar3.f434852l));
            }
        }
        um0.h hVar4 = this.f434835d.f434846f;
        if (hVar4 == null) {
            o.o("mEGLEnvironment");
            throw null;
        }
        EGLDisplay eGLDisplay = hVar4.f374256a;
        if (hVar4 != null) {
            gVar.v(eGLDisplay, hVar4.f374257b);
        } else {
            o.o("mEGLEnvironment");
            throw null;
        }
    }
}
