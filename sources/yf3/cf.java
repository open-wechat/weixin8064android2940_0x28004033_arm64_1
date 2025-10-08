package yf3;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI;
import com.tencent.mm.ui.base.MMLimitedClearEditText;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Map;
import wq4.dp3;
import xp4.a;

/* loaded from: classes13.dex */
public class cf implements gr.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f435463a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f435464b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f435465c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f435466d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f435467e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dp3 f435468f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LinkedList f435469g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SayHiWithSnsPermissionUI f435470h;

    public cf(SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI, String str, String str2, String str3, Map map, LinkedList linkedList, dp3 dp3Var, LinkedList linkedList2) {
        this.f435470h = sayHiWithSnsPermissionUI;
        this.f435463a = str;
        this.f435464b = str2;
        this.f435465c = str3;
        this.f435466d = map;
        this.f435467e = linkedList;
        this.f435468f = dp3Var;
        this.f435469g = linkedList2;
    }

    @Override // gr.f
    public boolean a(String str, String str2, String str3, int i16, String str4) {
        SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI = this.f435470h;
        boolean z16 = sayHiWithSnsPermissionUI.I;
        LinkedList linkedList = this.f435467e;
        Map map = this.f435466d;
        String str5 = this.f435463a;
        if (i16 == -4000) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiWithSnsPermissionUI", "addTextOptionMenu:send addcontact.", null);
            a aVar = new a(sayHiWithSnsPermissionUI, null);
            if (sayHiWithSnsPermissionUI.I) {
                str5 = "";
            }
            aVar.H = str5;
            aVar.f425875t = this.f435464b;
            aVar.f425876u = this.f435465c;
            aVar.I = map;
            aVar.f425874s = sayHiWithSnsPermissionUI.f145061q;
            aVar.f425863e = new ye(this);
            aVar.f425878w = false;
            aVar.G = new ze(this);
            aVar.L = str4;
            rg0.j1.i();
            aVar.k(sayHiWithSnsPermissionUI, ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(sayHiWithSnsPermissionUI.f145063r, true), sayHiWithSnsPermissionUI.f145063r, linkedList);
            sayHiWithSnsPermissionUI.Q6();
            sayHiWithSnsPermissionUI.f145058p = tw4.e1.P(sayHiWithSnsPermissionUI.getContext(), sayHiWithSnsPermissionUI.getString(R.string.f46545yv), sayHiWithSnsPermissionUI.getString(R.string.iin), true, true, new af(this, aVar));
        } else if (sayHiWithSnsPermissionUI.I) {
            sayHiWithSnsPermissionUI.getClass();
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(sayHiWithSnsPermissionUI.f145063r, true);
            if (d3VarN != null) {
                sayHiWithSnsPermissionUI.F1 = sayHiWithSnsPermissionUI.getResources().getString(R.string.bj9, d3VarN.S0());
            } else {
                sayHiWithSnsPermissionUI.F1 = sayHiWithSnsPermissionUI.getResources().getString(R.string.bj_);
            }
            sayHiWithSnsPermissionUI.D1 = View.inflate(sayHiWithSnsPermissionUI, R.layout.ckf, null);
            Object[] objArr = new Object[3];
            objArr[0] = Boolean.valueOf(sayHiWithSnsPermissionUI.F1 == null);
            String str6 = sayHiWithSnsPermissionUI.F1;
            objArr[1] = Integer.valueOf(str6 == null ? 0 : str6.length());
            objArr[2] = sayHiWithSnsPermissionUI.F1;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiWithSnsPermissionUI", "verifyTip is null: %b, length : %d, value : [%s]", objArr);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(sayHiWithSnsPermissionUI.F1)) {
                ((TextView) sayHiWithSnsPermissionUI.D1.findViewById(R.id.mmq)).setText(sayHiWithSnsPermissionUI.F1);
            }
            sayHiWithSnsPermissionUI.G1 = sayHiWithSnsPermissionUI.D1.findViewById(R.id.d9b);
            MMLimitedClearEditText mMLimitedClearEditText = (MMLimitedClearEditText) sayHiWithSnsPermissionUI.D1.findViewById(R.id.mmp);
            sayHiWithSnsPermissionUI.E1 = mMLimitedClearEditText;
            mMLimitedClearEditText.setText((String) null);
            sayHiWithSnsPermissionUI.E1.setVisibility(8);
            View view = sayHiWithSnsPermissionUI.G1;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI", "gotoSelfPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI", "gotoSelfPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            com.tencent.mm.ui.widget.dialog.g0 g0VarY = tw4.e1.y(sayHiWithSnsPermissionUI, "", null, sayHiWithSnsPermissionUI.getString(R.string.bj7), sayHiWithSnsPermissionUI.D1, new me(sayHiWithSnsPermissionUI), new ne(sayHiWithSnsPermissionUI));
            sayHiWithSnsPermissionUI.C1 = g0VarY;
            if (g0VarY == null) {
                sayHiWithSnsPermissionUI.onStop();
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiWithSnsPermissionUI", "dealAddContactError, resend request ver.", null);
            String stringExtra = sayHiWithSnsPermissionUI.getIntent().getStringExtra("source_from_user_name");
            String stringExtra2 = sayHiWithSnsPermissionUI.getIntent().getStringExtra("source_from_nick_name");
            xp4.d4 d4Var = new xp4.d4(sayHiWithSnsPermissionUI, null);
            d4Var.f425932q = str5;
            d4Var.f425934s = stringExtra;
            d4Var.f425935t = stringExtra2;
            d4Var.f425933r = map;
            d4Var.f425936u = sayHiWithSnsPermissionUI.f145061q;
            LinkedList linkedList2 = new LinkedList();
            linkedList2.add(sayHiWithSnsPermissionUI.S6(sayHiWithSnsPermissionUI.M));
            d4Var.f425929n = linkedList2;
            d4Var.f425941z = this.f435468f;
            d4Var.g(this.f435469g, linkedList);
            sayHiWithSnsPermissionUI.Q6();
            sayHiWithSnsPermissionUI.f145058p = tw4.e1.P(sayHiWithSnsPermissionUI.getContext(), sayHiWithSnsPermissionUI.getString(R.string.f46545yv), sayHiWithSnsPermissionUI.getString(R.string.iin), true, true, new bf(this, d4Var));
        }
        return true;
    }
}
