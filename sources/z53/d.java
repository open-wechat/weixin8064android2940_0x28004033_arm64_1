package z53;

import a63.m;
import a63.n;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r1;
import java.lang.ref.WeakReference;
import java.util.Map;
import rg0.j1;
import tw4.e1;
import tw4.u7;
import wq4.al4;

/* loaded from: classes.dex */
public class d extends n implements u0 {

    /* renamed from: e, reason: collision with root package name */
    public ProgressDialog f441992e;

    /* renamed from: f, reason: collision with root package name */
    public x53.a f441993f;

    /* renamed from: g, reason: collision with root package name */
    public WeakReference f441994g;

    /* renamed from: h, reason: collision with root package name */
    public long f441995h;

    /* renamed from: i, reason: collision with root package name */
    public String f441996i;

    /* renamed from: m, reason: collision with root package name */
    public String f441997m;

    /* renamed from: n, reason: collision with root package name */
    public String f441998n;

    /* renamed from: o, reason: collision with root package name */
    public String f441999o;

    /* renamed from: p, reason: collision with root package name */
    public String f442000p;

    /* renamed from: q, reason: collision with root package name */
    public String f442001q;

    public d(m mVar) {
        super(mVar);
        this.f441992e = null;
        j1.d().a(3713, this);
    }

    @Override // a63.n
    public String a() {
        return "new_link_succeed_contact";
    }

    @Override // a63.n
    public CharSequence b(Map map, String str, Bundle bundle, WeakReference weakReference, WeakReference weakReference2) {
        if (map == null) {
            return null;
        }
        String string = bundle != null ? bundle.getString("conv_talker_username") : "";
        String str2 = (String) map.get(str + ".title");
        boolean z16 = x8.f182599a;
        String str3 = str2 == null ? "" : str2;
        SpannableString spannableString = new SpannableString(str3);
        spannableString.setSpan(new a(this, 1, null, bundle, map, str, weakReference, string, weakReference2), 0, str3.length(), 33);
        return spannableString;
    }

    @Override // a63.n
    public void c() {
        super.c();
        j1.d().s(3713, this);
    }

    public final void e(Context context) {
        ProgressDialog progressDialog = this.f441992e;
        if (progressDialog == null) {
            this.f441992e = e1.P(context, context.getString(R.string.f46545yv), context.getString(R.string.hfj), true, true, new b(this));
        } else {
            if (progressDialog.isShowing()) {
                return;
            }
            this.f441992e.show();
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.sysmsg.SysMsgHandlerNewLinkSucceedContact", "onSceneEnd errType = %d, errCode = %d, errMsg = %s, scenetype:%s", Integer.valueOf(i16), Integer.valueOf(i17), str, Integer.valueOf(n1Var.getType()));
        ProgressDialog progressDialog = this.f441992e;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f441992e.dismiss();
        }
        if (n1Var instanceof x53.a) {
            if (i17 == -3600) {
                r1 r1Var = new r1(a3.f181960a);
                r1Var.g(a3.f181960a.getString(R.string.hfe));
                r1Var.m(R.string.l_e);
                r1Var.l(null);
                r1Var.o();
                b63.n.o(this.f441995h, 7);
                return;
            }
            if (i16 == 0 && i17 == 0) {
                x53.a aVar = (x53.a) n1Var;
                al4 al4Var = aVar.f420875f;
                if (al4Var == null) {
                    al4Var = null;
                }
                if (al4Var != null) {
                    Integer numValueOf = Integer.valueOf(al4Var.BaseResponse.f403044d);
                    int i18 = aVar.f420876g;
                    m2.j("MicroMsg.sysmsg.SysMsgHandlerNewLinkSucceedContact", "NetSceneOpenImNotAutoSucceed ret:%s action:%s", numValueOf, Integer.valueOf(i18));
                    if (i18 == 1) {
                        WeakReference weakReference = this.f441994g;
                        if (weakReference == null || weakReference.get() == null) {
                            m2.e("MicroMsg.sysmsg.SysMsgHandlerNewLinkSucceedContact", "NOT_AUTO_SUCCEED_ACTION_PREPARE context == null", null);
                            return;
                        }
                        r1 r1Var2 = new r1((Context) this.f441994g.get());
                        r1Var2.a(false);
                        r1Var2.g(this.f441996i);
                        r1Var2.j(this.f441997m);
                        r1Var2.n(this.f441998n);
                        r1Var2.b(new c(this));
                        r1Var2.o();
                        b63.n.o(this.f441995h, 8);
                        return;
                    }
                    return;
                }
                m2.e("MicroMsg.sysmsg.SysMsgHandlerNewLinkSucceedContact", "notAutoSucceedResp is null", null);
            }
            Context context = a3.f181960a;
            if (x8.K0(str)) {
                str = a3.f181960a.getString(R.string.f46362to);
            }
            u7.makeText(context, str, 0).show();
            b63.n.o(this.f441995h, 6);
        }
    }
}
