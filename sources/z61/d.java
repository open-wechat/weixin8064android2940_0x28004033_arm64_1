package z61;

import com.tencent.mm.plugin.appbrand.jsapi.l;

/* loaded from: classes8.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l f442048d;

    /* renamed from: e */
    public final /* synthetic */ int f442049e;

    /* renamed from: f */
    public final /* synthetic */ f f442050f;

    public d(f fVar, l lVar, int i16) {
        this.f442050f = fVar;
        this.f442048d = lVar;
        this.f442049e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f442050f.C(this.f442048d, this.f442049e);
    }
}
