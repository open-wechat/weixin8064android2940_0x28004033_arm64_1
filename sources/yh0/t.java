package yh0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f436931d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f436932e;

    public t(u uVar, di5.a aVar) {
        this.f436931d = uVar;
        this.f436932e = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u uVar = this.f436931d;
        try {
            b bVar = uVar.A;
            if (bVar != null) {
                bVar.k();
            }
        } catch (Exception e16) {
            m2.n(uVar.f436868d, e16, "CustomGLRenderImp initGLComponentWithoutSurface failed!", new Object[0]);
        }
        try {
            b bVar2 = uVar.A;
            if (bVar2 != null && !uVar.G) {
                int i16 = uVar.N;
                if (i16 != 2 && i16 == 1) {
                    bVar2.f();
                } else {
                    bVar2.e();
                }
                uVar.G = true;
            }
        } catch (Exception e17) {
            m2.n(uVar.f436868d, e17, "CustomGLRenderImp initProgram failed!", new Object[0]);
        }
        if (uVar.f436869e && uVar.N == 2 && uVar.f436884w == null) {
            try {
                uVar.f436884w = new xm4.c();
            } catch (Exception unused) {
                m2.e(uVar.f436868d, "create sharpen surface failed!", null);
                uVar.f436869e = false;
            }
        }
        this.f436932e.invoke();
    }
}
