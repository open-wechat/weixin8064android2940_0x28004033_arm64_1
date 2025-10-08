package zk2;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShoppingPriceView;
import wq4.b15;
import wq4.cu2;

/* loaded from: classes3.dex */
public final class j3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m3 f445575d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qd2.m0 f445576e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ cu2 f445577f;

    public j3(m3 m3Var, qd2.m0 m0Var, cu2 cu2Var) {
        this.f445575d = m3Var;
        this.f445576e = m0Var;
        this.f445577f = cu2Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        m3 m3Var = this.f445575d;
        int iF = is4.a.f(m3Var.getContext(), R.dimen.f36462bl);
        int iF2 = is4.a.f(m3Var.getContext(), R.dimen.f36550dv);
        qd2.m0 m0Var = this.f445576e;
        int width = ((m3Var.f445668s.getWidth() - (((b15) m0Var.f335606v.getCustom(71)) != null ? m3Var.getActionBtnNew() : m3Var.getActionBtn()).getWidth()) - iF) - iF2;
        FinderLiveShoppingPriceView finderLiveShoppingPriceView = m3Var.f445672w;
        Context context = m3Var.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        qd2.m0 m0Var2 = this.f445576e;
        float f16 = width;
        cu2 cu2Var = this.f445577f;
        boolean z16 = cu2Var.getInteger(32) != 0;
        boolean z17 = cu2Var.getInteger(37) != 0;
        String string = cu2Var.getString(44);
        j5 j5VarA = finderLiveShoppingPriceView.a(context, m0Var2, f16, true, true, z16, z17, !(string == null || string.length() == 0), is4.a.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 17.0f));
        FinderLiveShoppingPriceView finderLiveShoppingPriceView2 = m3Var.f445672w;
        int i16 = vb5.w.f380897c1;
        finderLiveShoppingPriceView2.b(1, m0Var, j5VarA);
    }
}
