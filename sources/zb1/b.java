package zb1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.share.widget.WxaShareMessagePage;
import vt0.m0;
import y45.u1;

/* loaded from: classes14.dex */
public class b implements u1 {

    /* renamed from: a */
    public final /* synthetic */ WxaShareMessagePage f443345a;

    public b(WxaShareMessagePage wxaShareMessagePage) {
        this.f443345a = wxaShareMessagePage;
    }

    @Override // y45.u1
    public void onStatusChange(boolean z16) {
        Boolean boolValueOf = Boolean.valueOf(z16);
        WxaShareMessagePage wxaShareMessagePage = this.f443345a;
        wxaShareMessagePage.setTag(R.id.a0m, boolValueOf);
        m0 m0Var = wxaShareMessagePage.f83666q;
        if (m0Var != null) {
            m0Var.a(z16);
        }
    }
}
