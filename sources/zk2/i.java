package zk2;

import android.widget.ImageView;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public final class i implements s65.v1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f445550d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f445551e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ us4.n f445552f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ImageView f445553g;

    public i(l lVar, kotlin.jvm.internal.h0 h0Var, us4.n nVar, ImageView imageView) {
        this.f445550d = lVar;
        this.f445551e = h0Var;
        this.f445552f = nVar;
        this.f445553g = imageView;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
        if (mMPAGView != null) {
            mMPAGView.i(this);
            this.f445553g.setVisibility(0);
            mMPAGView.setVisibility(8);
        }
        String str = this.f445550d.f445635m;
        String str2 = "play animate cancel " + ((String) this.f445551e.f292782d);
        int i16 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j(str, str2, null);
        this.f445552f.a(null);
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        String str = this.f445550d.f445635m;
        String str2 = "play animate start " + ((String) this.f445551e.f292782d);
        int i16 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j(str, str2, null);
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        if (mMPAGView != null) {
            mMPAGView.i(this);
            this.f445553g.setVisibility(0);
            mMPAGView.setVisibility(8);
        }
        String str = this.f445550d.f445635m;
        String str2 = "play animate end " + ((String) this.f445551e.f292782d);
        int i16 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j(str, str2, null);
        this.f445552f.a(null);
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
    }
}
