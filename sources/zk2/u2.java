package zk2;

import android.content.Context;
import com.tencent.mm.plugin.finder.view.FinderLiveShoppingCouponView;
import com.tencent.mm.plugin.finder.view.gc;

/* loaded from: classes3.dex */
public final class u2 implements gc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m3 f445810a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f445811b;

    public u2(m3 m3Var, Context context) {
        this.f445810a = m3Var;
        this.f445811b = context;
    }

    @Override // com.tencent.mm.plugin.finder.view.gc
    public void a(qd2.k0 item, FinderLiveShoppingCouponView view) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(view, "view");
        this.f445810a.c(this.f445811b, item);
    }
}
