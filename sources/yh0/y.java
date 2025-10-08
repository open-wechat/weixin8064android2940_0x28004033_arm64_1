package yh0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f436937d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f436938e;

    public y(z zVar, di5.a aVar) {
        this.f436937d = zVar;
        this.f436938e = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z zVar = this.f436937d;
        try {
            b bVar = zVar.f436922r;
            if (bVar != null) {
                bVar.k();
            }
        } catch (Exception e16) {
            m2.n(zVar.f436911d, e16, "CustomGLRenderImp initGLComponentWithoutSurface failed!", new Object[0]);
        }
        try {
            b bVar2 = zVar.f436922r;
            if (bVar2 != null && !zVar.f436926v) {
                int i16 = zVar.A;
                if (i16 != 2 && i16 == 1) {
                    bVar2.f();
                } else {
                    bVar2.e();
                }
                zVar.f436926v = true;
            }
        } catch (Exception e17) {
            m2.n(zVar.f436911d, e17, "CustomGLRenderImp initProgram failed!", new Object[0]);
        }
        if (zVar.f436912e && zVar.A == 2 && zVar.f436920p == null) {
            try {
                zVar.f436920p = new xm4.c();
            } catch (Exception unused) {
                m2.e(zVar.f436911d, "create sharpen surface failed!", null);
                zVar.f436912e = false;
            }
        }
        this.f436938e.invoke();
    }
}
