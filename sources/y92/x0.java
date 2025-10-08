package y92;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import tw4.u7;
import wq4.by1;
import wq4.k35;
import wq4.l35;
import yc2.i4;
import zd2.c5;
import zd2.d4;

/* loaded from: classes3.dex */
public final class x0 extends com.tencent.mm.plugin.finder.live.widget.d0 implements View.OnClickListener {
    public final aj0.c H;
    public final com.tencent.mm.plugin.finder.live.plugin.i I;

    /* renamed from: J */
    public final r2 f433217J;
    public final n92.c K;
    public final di5.q L;
    public int M;
    public int N;
    public l35 P;
    public final oh5.g Q;
    public final s0 R;
    public final oh5.g S;
    public View T;
    public View U;
    public View V;
    public View W;
    public View X;
    public TextView Y;
    public TextView Z;

    /* renamed from: l1 */
    public View f433218l1;

    /* renamed from: p0 */
    public View f433219p0;

    /* renamed from: x0 */
    public View f433220x0;

    /* renamed from: y0 */
    public View f433221y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(Context context, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i pluginLayout, r2 service, n92.c cVar, di5.q settingInvoke) {
        super(context, false, null, 0.6f, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        kotlin.jvm.internal.o.g(service, "service");
        kotlin.jvm.internal.o.g(settingInvoke, "settingInvoke");
        this.H = statusMonitor;
        this.I = pluginLayout;
        this.f433217J = service;
        this.K = cVar;
        this.L = settingInvoke;
        this.Q = oh5.h.a(new r0(context, this));
        this.R = new s0(this, context);
        this.S = oh5.h.a(new v0(context, this));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        View viewFindViewById = rootView.findViewById(R.id.pzc);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.T = viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.rzp);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.V = viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.rzr);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.X = viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R.id.rxs);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.Y = (TextView) viewFindViewById4;
        View viewFindViewById5 = rootView.findViewById(R.id.rxt);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.Z = (TextView) viewFindViewById5;
        View viewFindViewById6 = rootView.findViewById(R.id.rry);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f433219p0 = viewFindViewById6;
        View viewFindViewById7 = rootView.findViewById(R.id.bzi);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f433221y0 = viewFindViewById7;
        View viewFindViewById8 = rootView.findViewById(R.id.s59);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.U = viewFindViewById8;
        View viewFindViewById9 = rootView.findViewById(R.id.s5a);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.W = viewFindViewById9;
        View viewFindViewById10 = rootView.findViewById(R.id.s57);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f433220x0 = viewFindViewById10;
        View viewFindViewById11 = rootView.findViewById(R.id.s4a);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f433218l1 = viewFindViewById11;
        View view = this.T;
        if (view == null) {
            kotlin.jvm.internal.o.o("normalModeLayout");
            throw null;
        }
        view.setOnClickListener(this);
        View view2 = this.V;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("payModeLayout");
            throw null;
        }
        view2.setOnClickListener(this);
        View view3 = this.f433219p0;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("micIntercomLayout");
            throw null;
        }
        view3.setOnClickListener(this);
        View view4 = this.f433221y0;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("closeLayout");
            throw null;
        }
        view4.setOnClickListener(this);
        TextView textView = this.Y;
        if (textView == null) {
            kotlin.jvm.internal.o.o("payModSettingText");
            throw null;
        }
        textView.setOnClickListener(this);
        R();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void H() throws JSONException {
        l35 l35Var;
        JSONObject jSONObject = new JSONObject();
        r2 r2Var = this.f433217J;
        y62.n2 n2Var = (y62.n2) r2Var;
        jSONObject.put("element", ((zd2.v0) n2Var.a().a(zd2.v0.class)).W4() ? 12 : 9);
        int i16 = 1;
        jSONObject.put("sub_element", 1);
        JSONObject jSONObject2 = new JSONObject();
        View view = this.U;
        if (view == null) {
            kotlin.jvm.internal.o.o("normalSelectIcon");
            throw null;
        }
        if (view.getVisibility() != 0) {
            View view2 = this.W;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("payModeSelectIcon");
                throw null;
            }
            if (view2.getVisibility() == 0) {
                i16 = 2;
            } else {
                View view3 = this.f433220x0;
                if (view3 == null) {
                    kotlin.jvm.internal.o.o("micIntercomSelectIcon");
                    throw null;
                }
                if (view3.getVisibility() == 0) {
                    i16 = 3;
                } else {
                    View view4 = this.f433218l1;
                    if (view4 == null) {
                        kotlin.jvm.internal.o.o("closeSelectIcon");
                        throw null;
                    }
                    view4.getVisibility();
                    i16 = 0;
                }
            }
        }
        jSONObject2.put("lianmai_mode", i16);
        View view5 = this.W;
        if (view5 == null) {
            kotlin.jvm.internal.o.o("payModeSelectIcon");
            throw null;
        }
        if (view5.getVisibility() == 0 && (l35Var = this.P) != null) {
            jSONObject2.put("pay_lianmai_duration", l35Var.f403718d);
            jSONObject2.put("pay_lianmai_close_type", l35Var.f403719e);
            jSONObject2.put("pay_lianmai_price", l35Var.f403720f);
            jSONObject2.put("pay_lianmai_is_allow_markup", l35Var.f403721g ? 1 : 0);
            jSONObject2.put("pay_lianmai_markup_price", l35Var.f403722h);
            jSONObject2.put("pay_lianmai_is_prominent", l35Var.f403724m ? 1 : 0);
        }
        jSONObject.put("extra", jSONObject2.toString());
        if (((zd2.v0) n2Var.a().a(zd2.v0.class)).W4()) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.L6((qa) mVarC, i4.f434030x1, jSONObject.toString(), null, 4, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa qaVar = (qa) mVarC2;
            yc2.a1 a1Var = yc2.a1.f433727e;
            qa.wf(qaVar, 37L, jSONObject.toString(), null, 4, null);
        }
        int i17 = this.M;
        l35 l35Var2 = this.P;
        t0 t0Var = new t0(this);
        y62.n2 n2Var2 = (y62.n2) r2Var;
        n2Var2.getClass();
        boolean z16 = n2Var2.f431306b;
        y62.q2 q2Var = n2Var2.f431305a;
        ((d4) q2Var.business(d4.class)).T.f405538g = l35Var2;
        ld2.u.d(q2Var, null, null, new y62.p2(q2Var, i17, z16, t0Var, null), 3, null);
    }

    public final void R() {
        int i16 = this.M;
        Pattern pattern = ah0.v.f3296a;
        this.M = i16 & (-65) & (-16385) & (-16777217);
        View view = this.U;
        if (view == null) {
            kotlin.jvm.internal.o.o("normalSelectIcon");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.W;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("payModeSelectIcon");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f433220x0;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("micIntercomSelectIcon");
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(4);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f433218l1;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("closeSelectIcon");
            throw null;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = this.X;
        if (view5 == null) {
            kotlin.jvm.internal.o.o("payModSettingLayout");
            throw null;
        }
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void S() {
        int i16 = this.M;
        Pattern pattern = ah0.v.f3296a;
        this.M = ((i16 & (-65)) | 16384) & (-16777217);
        View view = this.X;
        if (view == null) {
            kotlin.jvm.internal.o.o("payModSettingLayout");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToMicIntercom", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToMicIntercom", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.U;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("normalSelectIcon");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToMicIntercom", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToMicIntercom", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.W;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("payModeSelectIcon");
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(4);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToMicIntercom", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToMicIntercom", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f433220x0;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("micIntercomSelectIcon");
            throw null;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToMicIntercom", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToMicIntercom", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = this.f433218l1;
        if (view5 == null) {
            kotlin.jvm.internal.o.o("closeSelectIcon");
            throw null;
        }
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(4);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToMicIntercom", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToMicIntercom", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void T() {
        int i16 = this.M;
        Pattern pattern = ah0.v.f3296a;
        this.M = (i16 | 64) & (-16385) & (-16777217);
        View view = this.X;
        if (view == null) {
            kotlin.jvm.internal.o.o("payModSettingLayout");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToNormalLinkMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToNormalLinkMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.U;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("normalSelectIcon");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToNormalLinkMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToNormalLinkMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.W;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("payModeSelectIcon");
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(4);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToNormalLinkMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToNormalLinkMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f433220x0;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("micIntercomSelectIcon");
            throw null;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(4);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToNormalLinkMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToNormalLinkMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = this.f433218l1;
        if (view5 == null) {
            kotlin.jvm.internal.o.o("closeSelectIcon");
            throw null;
        }
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(4);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToNormalLinkMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToNormalLinkMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void U() {
        int i16 = this.M;
        Pattern pattern = ah0.v.f3296a;
        this.M = ((i16 | 64) & (-16385)) | TPMediaCodecProfileLevel.HEVCMainTierLevel62;
        View view = this.U;
        if (view == null) {
            kotlin.jvm.internal.o.o("normalSelectIcon");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToPayMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToPayMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.W;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("payModeSelectIcon");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToPayMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToPayMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f433220x0;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("micIntercomSelectIcon");
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(4);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToPayMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToPayMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f433218l1;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("closeSelectIcon");
            throw null;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(4);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToPayMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToPayMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = this.X;
        if (view5 == null) {
            kotlin.jvm.internal.o.o("payModSettingLayout");
            throw null;
        }
        int i17 = this.P == null ? 8 : 0;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(Integer.valueOf(i17));
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToPayMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "changeToPayMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        l35 l35Var = this.P;
        if (l35Var != null) {
            TextView textView = this.Z;
            if (textView != null) {
                textView.setText(this.f111497e.getResources().getString(R.string.mmw, Integer.valueOf(l35Var.f403720f), Integer.valueOf(l35Var.f403718d)));
            } else {
                kotlin.jvm.internal.o.o("paySettingText");
                throw null;
            }
        }
    }

    public final boolean V() {
        ei0.v0 v0VarH;
        vh0.p pVar;
        r2 r2Var = this.f433217J;
        int iC4 = ((d4) ((y62.n2) r2Var).a().a(d4.class)).c4();
        Context context = this.f111497e;
        if (iC4 > 0 || ((d4) ((y62.n2) r2Var).a().a(d4.class)).a4() > 0) {
            u7.makeText(context, context.getResources().getString(R.string.mmu), 0).show();
            return false;
        }
        n92.c cVar = this.K;
        if (!((cVar == null || (v0VarH = cVar.h()) == null || (pVar = v0VarH.D) == null || !pVar.f381735i) ? false : true)) {
            return true;
        }
        u7.makeText(context, context.getResources().getString(R.string.mlm), 0).show();
        return false;
    }

    public final void W() {
        View viewT = t();
        if (viewT == null) {
            return;
        }
        viewT.setEnabled(this.N != this.M);
    }

    public final void X() throws Resources.NotFoundException {
        oh5.f0 f0Var;
        Object next;
        Object next2;
        Object next3;
        LinkedList linkedList;
        l92.a aVar;
        LinkedList list;
        Object next4;
        com.tencent.mm.plugin.finder.live.widget.d0.h(this, false, 1, null);
        aa2.q0 q0Var = (aa2.q0) ((oh5.n) this.S).getValue();
        l35 l35Var = ((d4) ((y62.n2) this.f433217J).a().a(d4.class)).T.f405538g;
        q0Var.getClass();
        com.tencent.mm.plugin.finder.live.widget.d0.J(q0Var, null, false, 0, 7, null);
        if (l35Var != null) {
            int i16 = l35Var.f403718d;
            String string = q0Var.f111497e.getResources().getString(R.string.lzf, Integer.valueOf(l35Var.f403718d));
            kotlin.jvm.internal.o.f(string, "getString(...)");
            q0Var.V(i16, string);
            by1 by1Var = ((c5) q0Var.H.a(c5.class)).f443640g;
            if (by1Var != null && (list = by1Var.getList(1)) != null) {
                synchronized (list) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next4 = null;
                            break;
                        } else {
                            next4 = it.next();
                            if (((k35) next4).getInteger(0) == l35Var.f403719e) {
                                break;
                            }
                        }
                    }
                }
                k35 k35Var = (k35) next4;
                if (k35Var != null) {
                    String string2 = k35Var.getString(1);
                    if (string2 == null) {
                        string2 = "";
                    }
                    q0Var.S(k35Var, string2);
                }
            }
            int i17 = l35Var.f403720f;
            q0Var.T(i17, String.valueOf(i17));
            int i18 = l35Var.f403722h;
            q0Var.U(i18, String.valueOf(i18));
            v72.j1 j1Var = q0Var.X;
            if (j1Var == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            j1Var.f379780e.setCheck(l35Var.f403721g);
            v72.j1 j1Var2 = q0Var.X;
            if (j1Var2 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            j1Var2.f379793r.setVisibility(l35Var.f403721g ? 0 : 8);
            boolean z16 = l35Var.f403724m;
            l92.c cVar = (l92.c) ((d4) q0Var.I.m().a(d4.class)).B.getValue();
            q0Var.R(z16, (cVar == null || (linkedList = cVar.f296817a) == null || (aVar = (l92.a) ph5.n0.X(linkedList)) == null) ? "" : aVar.b());
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            v72.j1 j1Var3 = q0Var.X;
            if (j1Var3 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            j1Var3.f379780e.setCheck(false);
            v72.j1 j1Var4 = q0Var.X;
            if (j1Var4 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            j1Var4.f379793r.setVisibility(8);
            by1 by1Var2 = ((c5) q0Var.H.a(c5.class)).f443640g;
            if (by1Var2 != null) {
                LinkedList list2 = by1Var2.getList(0);
                kotlin.jvm.internal.o.f(list2, "getMic_duration_list(...)");
                Iterator it5 = list2.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it5.next();
                    Integer num = (Integer) next;
                    if (num != null && num.intValue() == 10) {
                        break;
                    }
                }
                Integer num2 = (Integer) next;
                if (num2 == null) {
                    LinkedList list3 = by1Var2.getList(0);
                    kotlin.jvm.internal.o.f(list3, "getMic_duration_list(...)");
                    num2 = (Integer) ph5.n0.X(list3);
                }
                if (num2 != null) {
                    int iIntValue = num2.intValue();
                    String string3 = q0Var.f111497e.getResources().getString(R.string.lzf, Integer.valueOf(iIntValue));
                    kotlin.jvm.internal.o.f(string3, "getString(...)");
                    q0Var.V(iIntValue, string3);
                }
                LinkedList list4 = by1Var2.getList(2);
                kotlin.jvm.internal.o.f(list4, "getPurchase_mic_price_list(...)");
                Iterator it6 = list4.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it6.next();
                    Integer num3 = (Integer) next2;
                    if (num3 != null && num3.intValue() == 20) {
                        break;
                    }
                }
                Integer num4 = (Integer) next2;
                if (num4 == null) {
                    LinkedList list5 = by1Var2.getList(2);
                    kotlin.jvm.internal.o.f(list5, "getPurchase_mic_price_list(...)");
                    num4 = (Integer) ph5.n0.X(list5);
                }
                if (num4 != null) {
                    int iIntValue2 = num4.intValue();
                    q0Var.T(iIntValue2, String.valueOf(iIntValue2));
                }
                LinkedList list6 = by1Var2.getList(1);
                kotlin.jvm.internal.o.f(list6, "getMic_break_list(...)");
                Iterator it7 = list6.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        next3 = null;
                        break;
                    } else {
                        next3 = it7.next();
                        if (((k35) next3).getInteger(0) == 2) {
                            break;
                        }
                    }
                }
                k35 k35Var2 = (k35) next3;
                if (k35Var2 != null) {
                    String string4 = k35Var2.getString(1);
                    if (string4 == null) {
                        string4 = "";
                    }
                    q0Var.S(k35Var2, string4);
                }
            }
        }
        q0Var.Q();
        if (((c5) q0Var.H.a(c5.class)).f443639f == 0.0d) {
            v72.j1 j1Var5 = q0Var.X;
            if (j1Var5 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            j1Var5.f379779d.setVisibility(0);
            v72.j1 j1Var6 = q0Var.X;
            if (j1Var6 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            j1Var6.f379795t.setVisibility(8);
        } else {
            v72.j1 j1Var7 = q0Var.X;
            if (j1Var7 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            j1Var7.f379779d.setVisibility(8);
            v72.j1 j1Var8 = q0Var.X;
            if (j1Var8 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            j1Var8.f379795t.setVisibility(0);
        }
        View viewT = q0Var.t();
        if (viewT == null) {
            return;
        }
        int i19 = ((c5) q0Var.H.a(c5.class)).f443641h != null ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i19));
        Collections.reverse(arrayList);
        ie0.a.d(viewT, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pay/panel/FinderLivePayMicSettingPanel", "openPanel", "(Lcom/tencent/mm/protocal/protobuf/PurchaseMicSetting;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewT.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewT, "com/tencent/mm/plugin/finder/live/mic/pay/panel/FinderLivePayMicSettingPanel", "openPanel", "(Lcom/tencent/mm/protocal/protobuf/PurchaseMicSetting;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public View i() {
        WeImageView weImageView = new WeImageView(this.f111497e);
        weImageView.setImageResource(R.raw.icons_filled_close);
        weImageView.setIconColor(weImageView.getContext().getResources().getColor(R.color.FG_0));
        weImageView.setLayoutParams(new ViewGroup.LayoutParams(is4.a.b(weImageView.getContext(), 24), is4.a.b(weImageView.getContext(), 24)));
        return weImageView;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public View j() {
        return l();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.drz;
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x00c8  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(android.view.View r13) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 380
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y92.x0.onClick(android.view.View):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public String y() throws Resources.NotFoundException {
        String string = this.f111497e.getResources().getString(R.string.mlh);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
