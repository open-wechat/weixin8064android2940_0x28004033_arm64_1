package yf3;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI3;
import com.tencent.mm.ui.base.MMLimitedClearEditText;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Map;
import wq4.dp3;
import xp4.a;

/* loaded from: classes13.dex */
public class jg implements gr.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f435677a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f435678b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f435679c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f435680d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f435681e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dp3 f435682f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LinkedList f435683g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SayHiWithSnsPermissionUI3 f435684h;

    public jg(SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3, String str, String str2, String str3, Map map, LinkedList linkedList, dp3 dp3Var, LinkedList linkedList2) {
        this.f435684h = sayHiWithSnsPermissionUI3;
        this.f435677a = str;
        this.f435678b = str2;
        this.f435679c = str3;
        this.f435680d = map;
        this.f435681e = linkedList;
        this.f435682f = dp3Var;
        this.f435683g = linkedList2;
    }

    @Override // gr.f
    public boolean a(String str, String str2, String str3, int i16, String str4) {
        LinkedList linkedList = this.f435681e;
        Map map = this.f435680d;
        String str5 = this.f435677a;
        SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3 = this.f435684h;
        if (i16 == -4000) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiWithSnsPermissionUI3", "addTextOptionMenu:send addcontact.", null);
            a aVar = new a(sayHiWithSnsPermissionUI3, null);
            if (sayHiWithSnsPermissionUI3.W) {
                str5 = "";
            }
            aVar.H = str5;
            aVar.f425875t = this.f435678b;
            aVar.f425876u = this.f435679c;
            aVar.I = map;
            aVar.f425874s = sayHiWithSnsPermissionUI3.f145106v;
            aVar.f425863e = new fg(this);
            aVar.f425878w = false;
            aVar.G = new gg(this);
            aVar.L = str4;
            rg0.j1.i();
            aVar.k(sayHiWithSnsPermissionUI3, ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(sayHiWithSnsPermissionUI3.f145108w, true), sayHiWithSnsPermissionUI3.f145108w, linkedList);
            sayHiWithSnsPermissionUI3.P6();
            sayHiWithSnsPermissionUI3.f145104u = tw4.e1.P(sayHiWithSnsPermissionUI3.getContext(), sayHiWithSnsPermissionUI3.getString(R.string.f46545yv), sayHiWithSnsPermissionUI3.getString(R.string.iin), true, true, new hg(this, aVar));
        } else if (sayHiWithSnsPermissionUI3.W) {
            sayHiWithSnsPermissionUI3.getClass();
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(sayHiWithSnsPermissionUI3.f145108w, true);
            if (d3VarN != null) {
                sayHiWithSnsPermissionUI3.I1 = sayHiWithSnsPermissionUI3.getResources().getString(R.string.bj9, d3VarN.S0());
            } else {
                sayHiWithSnsPermissionUI3.I1 = sayHiWithSnsPermissionUI3.getResources().getString(R.string.bj_);
            }
            sayHiWithSnsPermissionUI3.G1 = View.inflate(sayHiWithSnsPermissionUI3, R.layout.ckf, null);
            Object[] objArr = new Object[3];
            objArr[0] = Boolean.valueOf(sayHiWithSnsPermissionUI3.I1 == null);
            String str6 = sayHiWithSnsPermissionUI3.I1;
            objArr[1] = Integer.valueOf(str6 == null ? 0 : str6.length());
            objArr[2] = sayHiWithSnsPermissionUI3.I1;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiWithSnsPermissionUI3", "verifyTip is null: %b, length : %d, value : [%s]", objArr);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(sayHiWithSnsPermissionUI3.I1)) {
                ((TextView) sayHiWithSnsPermissionUI3.G1.findViewById(R.id.mmq)).setText(sayHiWithSnsPermissionUI3.I1);
            }
            sayHiWithSnsPermissionUI3.J1 = sayHiWithSnsPermissionUI3.G1.findViewById(R.id.d9b);
            MMLimitedClearEditText mMLimitedClearEditText = (MMLimitedClearEditText) sayHiWithSnsPermissionUI3.G1.findViewById(R.id.mmp);
            sayHiWithSnsPermissionUI3.H1 = mMLimitedClearEditText;
            mMLimitedClearEditText.setText((String) null);
            sayHiWithSnsPermissionUI3.H1.setVisibility(8);
            View view = sayHiWithSnsPermissionUI3.J1;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3", "gotoSelfPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3", "gotoSelfPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            com.tencent.mm.ui.widget.dialog.g0 g0VarY = tw4.e1.y(sayHiWithSnsPermissionUI3, "", null, sayHiWithSnsPermissionUI3.getString(R.string.bj7), sayHiWithSnsPermissionUI3.G1, new tf(sayHiWithSnsPermissionUI3), new uf(sayHiWithSnsPermissionUI3));
            sayHiWithSnsPermissionUI3.F1 = g0VarY;
            if (g0VarY == null) {
                sayHiWithSnsPermissionUI3.onStop();
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiWithSnsPermissionUI3", "dealAddContactError, resend request ver.", null);
            String stringExtra = sayHiWithSnsPermissionUI3.getIntent().getStringExtra("source_from_user_name");
            String stringExtra2 = sayHiWithSnsPermissionUI3.getIntent().getStringExtra("source_from_nick_name");
            xp4.d4 d4Var = new xp4.d4(sayHiWithSnsPermissionUI3, null);
            d4Var.f425932q = str5;
            d4Var.f425934s = stringExtra;
            d4Var.f425935t = stringExtra2;
            d4Var.f425933r = map;
            d4Var.f425936u = sayHiWithSnsPermissionUI3.f145106v;
            d4Var.f425941z = this.f435682f;
            d4Var.g(this.f435683g, linkedList);
            sayHiWithSnsPermissionUI3.P6();
            sayHiWithSnsPermissionUI3.f145104u = tw4.e1.P(sayHiWithSnsPermissionUI3.getContext(), sayHiWithSnsPermissionUI3.getString(R.string.f46545yv), sayHiWithSnsPermissionUI3.getString(R.string.iin), true, true, new ig(this, d4Var));
        }
        return true;
    }
}
