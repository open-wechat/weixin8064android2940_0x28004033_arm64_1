package z74;

import com.tencent.mm.plugin.ting.media.TingMediaBrowserService;
import f74.v4;
import gf5.hc0;
import gf5.ic0;
import gf5.jc0;
import gf5.kc0;

/* loaded from: classes9.dex */
public final class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f442444d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hc0 f442445e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ jc0 f442446f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kc0 f442447g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ic0 f442448h;

    public e1(i1 i1Var, hc0 hc0Var, jc0 jc0Var, kc0 kc0Var, ic0 ic0Var) {
        this.f442444d = i1Var;
        this.f442445e = hc0Var;
        this.f442446f = jc0Var;
        this.f442447g = kc0Var;
        this.f442448h = ic0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (b1 b1Var : this.f442444d.f442475h) {
            ((TingMediaBrowserService) b1Var).o0(this.f442445e, this.f442446f, v4.k(this.f442447g), this.f442448h);
        }
    }
}
