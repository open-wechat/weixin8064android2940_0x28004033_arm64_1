package yf3;

import android.app.ProgressDialog;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI;
import ie0.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import wq4.dp3;

/* loaded from: classes13.dex */
public class te implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f435973d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SayHiWithSnsPermissionUI f435974e;

    public te(SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI, String str) {
        this.f435974e = sayHiWithSnsPermissionUI;
        this.f435973d = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
        final SayHiWithSnsPermissionUI activity = this.f435974e;
        xf3.c.f423002a.c("view_clk", activity.f145061q, o3VarFa.n(activity.f145063r, true), "RelationAddRequestSend");
        ProgressDialog progressDialog = activity.f145058p;
        if (progressDialog != null && progressDialog.isShowing()) {
            a.h(this, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        boolean[] zArr = activity.f145070u1;
        boolean z16 = zArr[0];
        String str = this.f435973d;
        xc3.r rVar = xc3.r.INSTANCE;
        if (z16) {
            zArr[0] = false;
        } else {
            rVar.ia("ce_ver_usr", "<VerifyUsr>", str);
            rVar.r2("ce_ver_usr", MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 65535));
            rVar.G9("ce_ver_usr");
        }
        rVar.Q1(str, 3);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiWithSnsPermissionUI", "mCommitBtn onClick() called needVerify:%s", Boolean.valueOf(activity.f145073w));
        if (((sz2.m) activity.component(sz2.m.class)).D3()) {
            ((sz2.m) activity.component(sz2.m.class)).F3();
        }
        if (activity.f145073w) {
            ((ud) activity.component(ud.class)).D3(new di5.l() { // from class: yf3.ge$$f
                @Override // di5.l
                public final Object invoke(Object obj) {
                    dp3 dp3Var = (dp3) obj;
                    int i16 = SayHiWithSnsPermissionUI.H1;
                    SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI = activity;
                    sayHiWithSnsPermissionUI.getClass();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiWithSnsPermissionUI", "invoke() commitVerify called with: imgInfoList = [" + dp3Var + "]", null);
                    LinkedList linkedList = new LinkedList();
                    linkedList.add(sayHiWithSnsPermissionUI.f145063r);
                    LinkedList linkedList2 = new LinkedList();
                    linkedList2.add(Integer.valueOf(sayHiWithSnsPermissionUI.f145071v));
                    String strU6 = sayHiWithSnsPermissionUI.U6();
                    HashMap map = new HashMap();
                    int iB3 = ((og3.d) d05.z.f207384a.a(sayHiWithSnsPermissionUI).a(og3.d.class)).B3();
                    sayHiWithSnsPermissionUI.f145077x1 = iB3;
                    map.put(sayHiWithSnsPermissionUI.f145063r, Integer.valueOf(iB3));
                    if (sayHiWithSnsPermissionUI.H) {
                        ox0.f0 f0Var = new ox0.f0(sayHiWithSnsPermissionUI.f145063r, strU6, sayHiWithSnsPermissionUI.getIntent().getStringExtra("AntispamTicket"), iB3);
                        nt0.n8.e().g(f0Var);
                        sayHiWithSnsPermissionUI.f145058p = tw4.e1.P(sayHiWithSnsPermissionUI.getContext(), sayHiWithSnsPermissionUI.getString(R.string.f46545yv), sayHiWithSnsPermissionUI.getString(R.string.iin), true, true, new xe(sayHiWithSnsPermissionUI, f0Var));
                        return null;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiWithSnsPermissionUI", "addTextOptionMenu:send addcontact.", null);
                    String stringExtra = sayHiWithSnsPermissionUI.getIntent().getStringExtra("source_from_user_name");
                    String stringExtra2 = sayHiWithSnsPermissionUI.getIntent().getStringExtra("source_from_nick_name");
                    xp4.a aVar = new xp4.a(sayHiWithSnsPermissionUI, null);
                    aVar.H = sayHiWithSnsPermissionUI.I ? "" : strU6;
                    aVar.f425875t = stringExtra;
                    aVar.f425876u = stringExtra2;
                    aVar.I = map;
                    List listS6 = sayHiWithSnsPermissionUI.S6(sayHiWithSnsPermissionUI.M);
                    if (!com.tencent.mm.sdk.platformtools.x8.L0(listS6)) {
                        ((LinkedList) aVar.f425861J).add(listS6);
                    }
                    aVar.f425874s = sayHiWithSnsPermissionUI.f145061q;
                    aVar.f425863e = new cf(sayHiWithSnsPermissionUI, strU6, stringExtra, stringExtra2, map, linkedList2, dp3Var, linkedList);
                    aVar.f425878w = false;
                    aVar.E = dp3Var;
                    aVar.G = new df(sayHiWithSnsPermissionUI);
                    rg0.j1.i();
                    com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(sayHiWithSnsPermissionUI.f145063r, true);
                    boolean zU2 = d3VarN.u2();
                    sayHiWithSnsPermissionUI.f145064r1 = zU2;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiWithSnsPermissionUI", "isContactBeforeSendVerify:%s", Boolean.valueOf(zU2));
                    aVar.k(sayHiWithSnsPermissionUI, d3VarN, sayHiWithSnsPermissionUI.f145063r, linkedList2);
                    sayHiWithSnsPermissionUI.Q6();
                    sayHiWithSnsPermissionUI.f145058p = tw4.e1.P(sayHiWithSnsPermissionUI.getContext(), sayHiWithSnsPermissionUI.getString(R.string.f46545yv), sayHiWithSnsPermissionUI.getString(R.string.iin), true, true, new he(sayHiWithSnsPermissionUI, aVar));
                    return null;
                }
            });
        } else if (activity.f145078y) {
            String stringExtra = activity.getIntent().getStringExtra("Verify_ticket");
            kotlin.jvm.internal.o.g(activity, "activity");
            int iB3 = ((og3.d) d05.z.f207384a.a(activity).a(og3.d.class)).B3();
            activity.f145077x1 = iB3;
            if (activity.H) {
                ox0.h0 h0Var = new ox0.h0(activity.f145063r, stringExtra, iB3);
                nt0.n8.e().g(h0Var);
                activity.f145058p = tw4.e1.P(activity.getContext(), activity.getString(R.string.f46545yv), activity.getString(R.string.f46927bd4), true, true, new re(this, h0Var));
            } else {
                kotlin.jvm.internal.o.g(activity, "activity");
                com.tencent.mm.pluginsdk.model.a3 a3Var = new com.tencent.mm.pluginsdk.model.a3(3, activity.f145063r, stringExtra, activity.f145071v, activity.f145061q, iB3, activity.M, ((qb) d05.z.f207384a.a(activity).a(qb.class)).E3());
                nt0.n8.e().g(a3Var);
                activity.f145058p = tw4.e1.P(activity.getContext(), activity.getString(R.string.f46545yv), activity.getString(R.string.f46927bd4), true, true, new se(this, a3Var));
            }
        }
        long longExtra = activity.getIntent().getLongExtra("key_msg_id", 0L);
        if (b63.n.l(longExtra)) {
            b63.n.o(longExtra, 4);
        }
        a.h(this, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
