package z74;

import com.tencent.mm.plugin.ting.media.TingMediaBrowserService;
import f74.v4;
import gf5.hc0;
import gf5.ic0;
import gf5.jc0;
import gf5.kc0;

/* loaded from: classes9.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f442503d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hc0 f442504e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ jc0 f442505f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kc0 f442506g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ic0 f442507h;

    public o(s sVar, hc0 hc0Var, jc0 jc0Var, kc0 kc0Var, ic0 ic0Var) {
        this.f442503d = sVar;
        this.f442504e = hc0Var;
        this.f442505f = jc0Var;
        this.f442506g = kc0Var;
        this.f442507h = ic0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (b1 b1Var : this.f442503d.f442543g) {
            ((TingMediaBrowserService) b1Var).o0(this.f442504e, this.f442505f, v4.k(this.f442506g), this.f442507h);
        }
    }
}
