package yb1;

import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.share.widget.WxaShareMessagePage;
import vt0.l0;

/* loaded from: classes14.dex */
public class h implements i {

    /* renamed from: a */
    public final /* synthetic */ WxaShareMessagePage f433593a;

    /* renamed from: b */
    public final /* synthetic */ l0 f433594b;

    /* renamed from: c */
    public final /* synthetic */ j f433595c;

    public h(j jVar, WxaShareMessagePage wxaShareMessagePage, l0 l0Var) {
        this.f433595c = jVar;
        this.f433593a = wxaShareMessagePage;
        this.f433594b = l0Var;
    }

    @Override // yb1.i
    public void a(Bundle bundle) {
        iv4.a.b(true, new g(this, bundle));
    }
}
