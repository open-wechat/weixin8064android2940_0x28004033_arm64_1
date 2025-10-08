package yf3;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.ProgressDialog;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI3;
import com.tencent.mm.ui.vj;
import ie0.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import wq4.dp3;

/* loaded from: classes13.dex */
public class bg implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f435435d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SayHiWithSnsPermissionUI3 f435436e;

    public bg(SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3, String str) {
        this.f435436e = sayHiWithSnsPermissionUI3;
        this.f435435d = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        rg0.j1.i();
        com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
        final SayHiWithSnsPermissionUI3 activity = this.f435436e;
        xf3.c.f423002a.c("view_clk", activity.f145106v, o3VarFa.n(activity.f145108w, true), "RelationAddRequestSend");
        ProgressDialog progressDialog = activity.f145104u;
        if (progressDialog != null && progressDialog.isShowing()) {
            a.h(this, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        boolean[] zArr = activity.f145117z1;
        int i16 = 0;
        boolean z16 = zArr[0];
        String str = this.f435435d;
        xc3.r rVar = xc3.r.INSTANCE;
        if (z16) {
            zArr[0] = false;
        } else {
            rVar.ia("ce_ver_usr", "<VerifyUsr>", str);
            rVar.r2("ce_ver_usr", MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 65535));
            rVar.G9("ce_ver_usr");
        }
        if (!activity.X6() && !activity.W6() && activity.H) {
            TextView textView = (TextView) activity.findViewById(R.id.nxx);
            textView.setText(R.string.hmw);
            ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.nxw);
            int color = activity.getResources().getColor(R.color.f35552f5);
            int color2 = activity.getResources().getColor(R.color.Brand_100);
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "translationX", 0.0f, -20.0f, 0.0f, 20.0f, 0.0f);
            objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            if (activity.D1 == 0) {
                ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(color), Integer.valueOf(color2));
                valueAnimatorOfObject.addUpdateListener(new qf(activity, textView));
                valueAnimatorOfObject.addListener(new rf(activity, null));
                animatorSet.play(valueAnimatorOfObject).with(objectAnimatorOfFloat);
            } else {
                textView.setTextColor(color2);
                animatorSet.play(objectAnimatorOfFloat);
            }
            animatorSet.setDuration(300);
            animatorSet.start();
            vj.a();
            activity.D1++;
            a.h(this, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        rVar.Q1(str, 3);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiWithSnsPermissionUI3", "mCommitBtn onClick() called needVerify:%s", Boolean.valueOf(activity.B));
        if (((sz2.m) activity.component(sz2.m.class)).D3()) {
            ((sz2.m) activity.component(sz2.m.class)).F3();
        }
        if (activity.B) {
            ((ud) activity.component(ud.class)).D3(new di5.l() { // from class: yf3.gf$$g
                /* JADX WARN: Multi-variable type inference failed */
                @Override // di5.l
                public final Object invoke(Object obj) {
                    int i17;
                    dp3 dp3Var = (dp3) obj;
                    int i18 = SayHiWithSnsPermissionUI3.K1;
                    SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3 = activity;
                    sayHiWithSnsPermissionUI3.getClass();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiWithSnsPermissionUI3", "invoke() commitVerify called with: imgInfoList = [" + dp3Var + "]", null);
                    LinkedList linkedList = new LinkedList();
                    linkedList.add(sayHiWithSnsPermissionUI3.f145108w);
                    LinkedList linkedList2 = new LinkedList();
                    linkedList2.add(Integer.valueOf(sayHiWithSnsPermissionUI3.A));
                    String strS6 = sayHiWithSnsPermissionUI3.S6();
                    HashMap map = new HashMap();
                    if (sayHiWithSnsPermissionUI3.X6()) {
                        i17 = 0;
                    } else {
                        boolean z17 = sayHiWithSnsPermissionUI3.f145093p.f197967x;
                        i17 = z17;
                        if (sayHiWithSnsPermissionUI3.f145096q.f197967x) {
                            i17 = (z17 ? 1 : 0) | 2;
                        }
                    }
                    int i19 = i17;
                    if (sayHiWithSnsPermissionUI3.X6()) {
                        i19 = (i17 == true ? 1 : 0) | 8;
                    }
                    sayHiWithSnsPermissionUI3.C1 = i19;
                    map.put(sayHiWithSnsPermissionUI3.f145108w, Integer.valueOf(i19));
                    if (sayHiWithSnsPermissionUI3.L) {
                        ox0.f0 f0Var = new ox0.f0(sayHiWithSnsPermissionUI3.f145108w, strS6, sayHiWithSnsPermissionUI3.getIntent().getStringExtra("AntispamTicket"), i19);
                        nt0.n8.e().g(f0Var);
                        sayHiWithSnsPermissionUI3.f145104u = tw4.e1.P(sayHiWithSnsPermissionUI3.getContext(), sayHiWithSnsPermissionUI3.getString(R.string.f46545yv), sayHiWithSnsPermissionUI3.getString(R.string.iin), true, true, new eg(sayHiWithSnsPermissionUI3, f0Var));
                        return null;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiWithSnsPermissionUI3", "addTextOptionMenu:send addcontact.", null);
                    String stringExtra = sayHiWithSnsPermissionUI3.getIntent().getStringExtra("source_from_user_name");
                    String stringExtra2 = sayHiWithSnsPermissionUI3.getIntent().getStringExtra("source_from_nick_name");
                    xp4.a aVar = new xp4.a(sayHiWithSnsPermissionUI3, null);
                    aVar.H = sayHiWithSnsPermissionUI3.W ? "" : strS6;
                    aVar.f425875t = stringExtra;
                    aVar.f425876u = stringExtra2;
                    aVar.I = map;
                    aVar.f425874s = sayHiWithSnsPermissionUI3.f145106v;
                    aVar.f425863e = new jg(sayHiWithSnsPermissionUI3, strS6, stringExtra, stringExtra2, map, linkedList2, dp3Var, linkedList);
                    aVar.f425878w = false;
                    aVar.E = dp3Var;
                    aVar.G = new hf(sayHiWithSnsPermissionUI3);
                    rg0.j1.i();
                    com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(sayHiWithSnsPermissionUI3.f145108w, true);
                    boolean zU2 = d3VarN.u2();
                    sayHiWithSnsPermissionUI3.f145109w1 = zU2;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiWithSnsPermissionUI3", "isContactBeforeSendVerify:%s", Boolean.valueOf(zU2));
                    aVar.k(sayHiWithSnsPermissionUI3, d3VarN, sayHiWithSnsPermissionUI3.f145108w, linkedList2);
                    sayHiWithSnsPermissionUI3.P6();
                    sayHiWithSnsPermissionUI3.f145104u = tw4.e1.P(sayHiWithSnsPermissionUI3.getContext(), sayHiWithSnsPermissionUI3.getString(R.string.f46545yv), sayHiWithSnsPermissionUI3.getString(R.string.iin), true, true, new Cif(sayHiWithSnsPermissionUI3, aVar));
                    return null;
                }
            });
        } else if (activity.D) {
            String stringExtra = activity.getIntent().getStringExtra("Verify_ticket");
            if (!activity.X6()) {
                boolean z17 = activity.f145093p.f197967x;
                i16 = z17;
                if (activity.f145096q.f197967x) {
                    i16 = (z17 ? 1 : 0) | 2;
                }
            }
            int i17 = activity.X6() ? i16 | 8 : i16;
            activity.C1 = i17;
            if (activity.L) {
                ox0.h0 h0Var = new ox0.h0(activity.f145108w, stringExtra, i17);
                nt0.n8.e().g(h0Var);
                activity.f145104u = tw4.e1.P(activity.getContext(), activity.getString(R.string.f46545yv), activity.getString(R.string.f46927bd4), true, true, new zf(this, h0Var));
            } else {
                kotlin.jvm.internal.o.g(activity, "activity");
                com.tencent.mm.pluginsdk.model.a3 a3Var = new com.tencent.mm.pluginsdk.model.a3(3, activity.f145108w, stringExtra, activity.A, activity.f145106v, i17, activity.P, ((qb) d05.z.f207384a.a(activity).a(qb.class)).E3());
                nt0.n8.e().g(a3Var);
                activity.f145104u = tw4.e1.P(activity.getContext(), activity.getString(R.string.f46545yv), activity.getString(R.string.f46927bd4), true, true, new ag(this, a3Var));
            }
        }
        a.h(this, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
