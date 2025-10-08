package z61;

import com.tencent.mm.plugin.appbrand.jsapi.l;

/* loaded from: classes8.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l f442053d;

    /* renamed from: e */
    public final /* synthetic */ int f442054e;

    /* renamed from: f */
    public final /* synthetic */ i f442055f;

    public h(i iVar, l lVar, int i16) {
        this.f442055f = iVar;
        this.f442053d = lVar;
        this.f442054e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f442055f.C(this.f442053d, this.f442054e);
    }
}
