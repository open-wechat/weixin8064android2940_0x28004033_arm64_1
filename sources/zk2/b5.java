package zk2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveProductListOptionView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import qb2.dd;
import qb2.nc;
import wq4.bu1;
import wq4.en2;
import wq4.jn2;
import wq4.ms0;
import wq4.wx0;
import wq4.xt1;
import wq4.xx0;
import wq4.zk2;

/* loaded from: classes3.dex */
public final class b5 extends com.tencent.mm.plugin.finder.live.widget.f {
    public FinderLiveProductListOptionView A;
    public FinderLiveProductListOptionView B;
    public FinderLiveProductListOptionView C;
    public View D;
    public View E;
    public di5.a F;

    /* renamed from: h */
    public final MMActivity f445416h;

    /* renamed from: i */
    public final tb2.e f445417i;

    /* renamed from: m */
    public MMSwitchBtn f445418m;

    /* renamed from: n */
    public MMSwitchBtn f445419n;

    /* renamed from: o */
    public View f445420o;

    /* renamed from: p */
    public View f445421p;

    /* renamed from: q */
    public View f445422q;

    /* renamed from: r */
    public View f445423r;

    /* renamed from: s */
    public View f445424s;

    /* renamed from: t */
    public View f445425t;

    /* renamed from: u */
    public View f445426u;

    /* renamed from: v */
    public View f445427v;

    /* renamed from: w */
    public MMSwitchBtn f445428w;

    /* renamed from: x */
    public View f445429x;

    /* renamed from: y */
    public MMSwitchBtn f445430y;

    /* renamed from: z */
    public FinderLiveProductListOptionView f445431z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b5(MMActivity activity, tb2.e buContext, int i16) throws JSONException {
        super(activity, false, null, false, 14, null);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        this.f445416h = activity;
        this.f445417i = buContext;
        zk2 zk2Var = ((zd2.c6) buContext.a(zd2.c6.class)).D;
        if (zk2Var != null) {
            MMSwitchBtn mMSwitchBtn = this.f445418m;
            if (mMSwitchBtn == null) {
                kotlin.jvm.internal.o.o("productReplaySwitchBtn");
                throw null;
            }
            mMSwitchBtn.setCheck(zk2Var.getInteger(0) == 1);
            View view = this.f445421p;
            if (view == null) {
                kotlin.jvm.internal.o.o("optionParent");
                throw null;
            }
            int i17 = zk2Var.getInteger(0) == 1 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel", "initReplaySettings", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel", "initReplaySettings", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int integer = zk2Var.getInteger(1);
            if (integer == 0) {
                View view2 = this.f445422q;
                if (view2 == null) {
                    kotlin.jvm.internal.o.o("autoChooseIcon");
                    throw null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel", "initReplaySettings", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel", "initReplaySettings", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else if (integer == 1) {
                View view3 = this.f445423r;
                if (view3 == null) {
                    kotlin.jvm.internal.o.o("manualChooseIcon");
                    throw null;
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel", "initReplaySettings", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel", "initReplaySettings", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            MMSwitchBtn mMSwitchBtn2 = this.f445418m;
            if (mMSwitchBtn2 == null) {
                kotlin.jvm.internal.o.o("productReplaySwitchBtn");
                throw null;
            }
            mMSwitchBtn2.setSwitchListener(new r4(zk2Var, this));
            View view4 = this.f445424s;
            if (view4 == null) {
                kotlin.jvm.internal.o.o("autoOptionView");
                throw null;
            }
            view4.setOnClickListener(new t4(this));
            View view5 = this.f445425t;
            if (view5 == null) {
                kotlin.jvm.internal.o.o("manualOptionView");
                throw null;
            }
            view5.setOnClickListener(new v4(this));
        }
        xx0 xx0Var = ((zd2.c6) buContext.a(zd2.c6.class)).X;
        wx0 wx0Var = ((zd2.c6) buContext.a(zd2.c6.class)).Z;
        if (xx0Var != null && xx0Var.getInteger(0) == 1) {
            View view6 = this.f445427v;
            if (view6 == null) {
                kotlin.jvm.internal.o.o("flashSaleSwitchItem");
                throw null;
            }
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view6, arrayList4.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel", "initFlashSaleSettings", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel", "initFlashSaleSettings", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            A(rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FLASH_SALE_ENABLED_BOOLEAN_SYNC, true), wx0Var);
            MMSwitchBtn mMSwitchBtn3 = this.f445428w;
            if (mMSwitchBtn3 == null) {
                kotlin.jvm.internal.o.o("flashSaleSwitchBtn");
                throw null;
            }
            mMSwitchBtn3.setSwitchListener(new e4(this, wx0Var));
        } else {
            View view7 = this.f445427v;
            if (view7 == null) {
                kotlin.jvm.internal.o.o("flashSaleSwitchItem");
                throw null;
            }
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view7, arrayList5.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel", "initFlashSaleSettings", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel", "initFlashSaleSettings", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (wx0Var != null && wx0Var.getInteger(0) == 1) {
                View view8 = this.f445426u;
                if (view8 == null) {
                    kotlin.jvm.internal.o.o("flashSaleRecordBtn");
                    throw null;
                }
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(0);
                Collections.reverse(arrayList6);
                ie0.a.d(view8, arrayList6.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel", "initFlashSaleSettings", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view8.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view8, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel", "initFlashSaleSettings", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view9 = this.f445426u;
                if (view9 == null) {
                    kotlin.jvm.internal.o.o("flashSaleRecordBtn");
                    throw null;
                }
                ArrayList arrayList7 = new ArrayList();
                arrayList7.add(8);
                Collections.reverse(arrayList7);
                ie0.a.d(view9, arrayList7.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel", "initFlashSaleSettings", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view9.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(view9, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel", "initFlashSaleSettings", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        View view10 = this.f445426u;
        if (view10 == null) {
            kotlin.jvm.internal.o.o("flashSaleRecordBtn");
            throw null;
        }
        view10.setOnClickListener(new f4(this, wx0Var));
        jn2 jn2Var = ((zd2.c6) buContext.a(zd2.c6.class)).f443671x0;
        if (jn2Var != null) {
            View view11 = this.D;
            if (view11 == null) {
                kotlin.jvm.internal.o.o("productOrderContainer");
                throw null;
            }
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(0);
            Collections.reverse(arrayList8);
            ie0.a.d(view11, arrayList8.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel", "initOrderSettings", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view11.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view11, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel", "initOrderSettings", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view12 = this.E;
            if (view12 == null) {
                kotlin.jvm.internal.o.o("insertOrderContainer");
                throw null;
            }
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(0);
            Collections.reverse(arrayList9);
            ie0.a.d(view12, arrayList9.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel", "initOrderSettings", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view12.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view12, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel", "initOrderSettings", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            for (int i18 = 1; i18 < 5; i18++) {
                JSONObject jSONObject = new JSONObject();
                if (nc.f334681a.x()) {
                    jSONObject.put("type", 21);
                    jSONObject.put("func_type", i18);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "report 21054, " + jSONObject, null);
                    bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    qa.L6((qa) mVarC, yc2.i4.f434010o, jSONObject.toString(), null, 4, null);
                } else {
                    jSONObject.put("type", 10);
                    jSONObject.put("func_type", i18);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "report 21017, " + jSONObject, null);
                    bv4.m mVarC2 = bv4.n0.c(qa.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    qa qaVar = (qa) mVarC2;
                    yc2.a1 a1Var = yc2.a1.f433727e;
                    qa.wf(qaVar, 6L, jSONObject.toString(), null, 4, null);
                }
            }
            FinderLiveProductListOptionView finderLiveProductListOptionView = this.f445431z;
            if (finderLiveProductListOptionView == null) {
                kotlin.jvm.internal.o.o("ascendingOptionBtn");
                throw null;
            }
            finderLiveProductListOptionView.a(jn2Var.getInteger(0) == 1);
            FinderLiveProductListOptionView finderLiveProductListOptionView2 = this.A;
            if (finderLiveProductListOptionView2 == null) {
                kotlin.jvm.internal.o.o("descendingOptionBtn");
                throw null;
            }
            finderLiveProductListOptionView2.a(jn2Var.getInteger(0) == 0);
            FinderLiveProductListOptionView finderLiveProductListOptionView3 = this.C;
            if (finderLiveProductListOptionView3 == null) {
                kotlin.jvm.internal.o.o("addToBottomOptionBtn");
                throw null;
            }
            finderLiveProductListOptionView3.a(jn2Var.getInteger(1) == 1);
            FinderLiveProductListOptionView finderLiveProductListOptionView4 = this.B;
            if (finderLiveProductListOptionView4 == null) {
                kotlin.jvm.internal.o.o("addToTopOptionBtn");
                throw null;
            }
            finderLiveProductListOptionView4.a(jn2Var.getInteger(1) == 0);
            FinderLiveProductListOptionView finderLiveProductListOptionView5 = this.f445431z;
            if (finderLiveProductListOptionView5 == null) {
                kotlin.jvm.internal.o.o("ascendingOptionBtn");
                throw null;
            }
            finderLiveProductListOptionView5.setOnClickListener(new h4(this));
            FinderLiveProductListOptionView finderLiveProductListOptionView6 = this.A;
            if (finderLiveProductListOptionView6 == null) {
                kotlin.jvm.internal.o.o("descendingOptionBtn");
                throw null;
            }
            finderLiveProductListOptionView6.setOnClickListener(new j4(this));
            FinderLiveProductListOptionView finderLiveProductListOptionView7 = this.C;
            if (finderLiveProductListOptionView7 == null) {
                kotlin.jvm.internal.o.o("addToBottomOptionBtn");
                throw null;
            }
            finderLiveProductListOptionView7.setOnClickListener(new l4(this));
            FinderLiveProductListOptionView finderLiveProductListOptionView8 = this.B;
            if (finderLiveProductListOptionView8 == null) {
                kotlin.jvm.internal.o.o("addToTopOptionBtn");
                throw null;
            }
            finderLiveProductListOptionView8.setOnClickListener(new n4(this));
        }
        if (((zd2.c6) this.f445417i.a(zd2.c6.class)).f443661s1 == 1) {
            View view13 = this.f445429x;
            if (view13 == null) {
                kotlin.jvm.internal.o.o("prehotSwitchItem");
                throw null;
            }
            ArrayList arrayList10 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList10.add(0);
            Collections.reverse(arrayList10);
            ie0.a.d(view13, arrayList10.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel", "initPrehotSettings", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view13.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(view13, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel", "initPrehotSettings", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            boolean zO = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_PREHOT_ENABLED_BOOLEAN_SYNC, true);
            MMSwitchBtn mMSwitchBtn4 = this.f445430y;
            if (mMSwitchBtn4 == null) {
                kotlin.jvm.internal.o.o("prehotSwitchBtn");
                throw null;
            }
            mMSwitchBtn4.setCheck(zO);
            MMSwitchBtn mMSwitchBtn5 = this.f445430y;
            if (mMSwitchBtn5 == null) {
                kotlin.jvm.internal.o.o("prehotSwitchBtn");
                throw null;
            }
            mMSwitchBtn5.setSwitchListener(o4.f445710a);
        } else {
            View view14 = this.f445429x;
            if (view14 == null) {
                kotlin.jvm.internal.o.o("prehotSwitchItem");
                throw null;
            }
            ArrayList arrayList11 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList11.add(8);
            Collections.reverse(arrayList11);
            ie0.a.d(view14, arrayList11.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel", "initPrehotSettings", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view14.setVisibility(((Integer) arrayList11.get(0)).intValue());
            ie0.a.f(view14, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel", "initPrehotSettings", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        en2 en2Var = ((zd2.c6) this.f445417i.a(zd2.c6.class)).E;
        if (en2Var != null) {
            MMSwitchBtn mMSwitchBtn6 = this.f445419n;
            if (mMSwitchBtn6 == null) {
                kotlin.jvm.internal.o.o("askForPromoteSwitchBtn");
                throw null;
            }
            mMSwitchBtn6.setCheck(en2Var.getInteger(0) == 1);
            MMSwitchBtn mMSwitchBtn7 = this.f445419n;
            if (mMSwitchBtn7 == null) {
                kotlin.jvm.internal.o.o("askForPromoteSwitchBtn");
                throw null;
            }
            mMSwitchBtn7.setSwitchListener(new c4(this));
        }
    }

    public static final void w(b5 b5Var, int i16, di5.a aVar) {
        jn2 jn2Var = ((zd2.c6) b5Var.f445417i.a(zd2.c6.class)).f443671x0;
        if (jn2Var == null || jn2Var.getInteger(1) == i16) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "mod insert to " + i16, null);
        ms0 ms0Var = new ms0();
        xt1 xt1Var = new xt1();
        xt1Var.set(0, Integer.valueOf(jn2Var.getInteger(0)));
        xt1Var.set(1, Integer.valueOf(i16));
        ms0Var.set(1, j42.b.a(xt1Var));
        ms0Var.set(0, 108);
        b5Var.B(ms0Var, aVar);
    }

    public static final void x(b5 b5Var, int i16, di5.a aVar) {
        jn2 jn2Var = ((zd2.c6) b5Var.f445417i.a(zd2.c6.class)).f443671x0;
        if (jn2Var == null || jn2Var.getInteger(0) == i16) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "mod order to " + i16, null);
        ms0 ms0Var = new ms0();
        xt1 xt1Var = new xt1();
        xt1Var.set(0, Integer.valueOf(i16));
        xt1Var.set(1, Integer.valueOf(jn2Var.getInteger(1)));
        ms0Var.set(1, j42.b.a(xt1Var));
        ms0Var.set(0, 108);
        b5Var.B(ms0Var, aVar);
    }

    public static final void y(b5 b5Var, int i16, int i17, di5.q qVar) {
        b5Var.getClass();
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        kotlinx.coroutines.h2 h2Var = kotlinx.coroutines.h2.f293122d;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.q2 q2VarD = kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.internal.b0.f293133a, null, new a5(h0Var, b5Var, null), 2, null);
        nc ncVar = nc.f334681a;
        tb2.e eVar = b5Var.f445417i;
        dd ddVarK = ncVar.k(eVar);
        if (ddVarK != null) {
            MMActivity mMActivity = b5Var.f445416h;
            long j16 = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0);
            long j17 = ((zd2.x0) eVar.a(zd2.x0.class)).f444313m;
            String str = ((zd2.v0) eVar.a(zd2.v0.class)).f444185n;
            ms0 ms0Var = new ms0();
            bu1 bu1Var = new bu1();
            bu1Var.set(0, Integer.valueOf(i16));
            bu1Var.set(1, Integer.valueOf(i17));
            ms0Var.set(1, j42.b.a(bu1Var));
            ms0Var.set(0, 104);
            ((qb2.e4) ddVarK).W(mMActivity, j16, j17, str, ms0Var, new z4(q2VarD, h0Var, qVar, i16, i17));
        }
    }

    public static final void z(b5 b5Var, int i16) throws JSONException {
        b5Var.getClass();
        JSONObject jSONObject = new JSONObject();
        if (nc.f334681a.x()) {
            jSONObject.put("type", 22);
            jSONObject.put("func_type", i16);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "report 21054, " + jSONObject, null);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.L6((qa) mVarC, yc2.i4.f434010o, jSONObject.toString(), null, 4, null);
            return;
        }
        jSONObject.put("type", 11);
        jSONObject.put("func_type", i16);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "report 21017, " + jSONObject, null);
        bv4.m mVarC2 = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        qa qaVar = (qa) mVarC2;
        yc2.a1 a1Var = yc2.a1.f433727e;
        qa.wf(qaVar, 6L, jSONObject.toString(), null, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void A(boolean r22, wq4.wx0 r23) {
        /*
            r21 = this;
            r0 = r21
            r1 = r22
            r2 = r23
            com.tencent.mm.ui.widget.MMSwitchBtn r3 = r0.f445428w
            r4 = 0
            if (r3 == 0) goto Lb8
            r3.setCheck(r1)
            java.lang.String r3 = "flashSaleRecordBtn"
            r5 = 0
            if (r1 == 0) goto L6b
            if (r2 == 0) goto L1d
            int r1 = r2.getInteger(r5)
            r2 = 1
            if (r1 != r2) goto L1d
            goto L1e
        L1d:
            r2 = r5
        L1e:
            if (r2 == 0) goto L6b
            android.view.View r1 = r0.f445426u
            if (r1 == 0) goto L67
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.ThreadLocal r3 = je0.c.f279565a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            r2.add(r3)
            java.util.Collections.reverse(r2)
            java.lang.Object[] r7 = r2.toArray()
            java.lang.String r8 = "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel"
            java.lang.String r9 = "enableFlashSale"
            java.lang.String r10 = "(ZLcom/tencent/mm/protocal/protobuf/FinderFlashSaleOrderSetting;)V"
            java.lang.String r11 = "android/view/View_EXEC_"
            java.lang.String r12 = "setVisibility"
            java.lang.String r13 = "(I)V"
            r6 = r1
            ie0.a.d(r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.Object r2 = r2.get(r5)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r1.setVisibility(r2)
            java.lang.String r7 = "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel"
            java.lang.String r8 = "enableFlashSale"
            java.lang.String r9 = "(ZLcom/tencent/mm/protocal/protobuf/FinderFlashSaleOrderSetting;)V"
            java.lang.String r10 = "android/view/View_EXEC_"
            java.lang.String r11 = "setVisibility"
            java.lang.String r12 = "(I)V"
            r6 = r1
            ie0.a.f(r6, r7, r8, r9, r10, r11, r12)
            goto Lb3
        L67:
            kotlin.jvm.internal.o.o(r3)
            throw r4
        L6b:
            android.view.View r1 = r0.f445426u
            if (r1 == 0) goto Lb4
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.ThreadLocal r3 = je0.c.f279565a
            r3 = 8
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.add(r3)
            java.util.Collections.reverse(r2)
            java.lang.Object[] r14 = r2.toArray()
            java.lang.String r15 = "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel"
            java.lang.String r16 = "enableFlashSale"
            java.lang.String r17 = "(ZLcom/tencent/mm/protocal/protobuf/FinderFlashSaleOrderSetting;)V"
            java.lang.String r18 = "android/view/View_EXEC_"
            java.lang.String r19 = "setVisibility"
            java.lang.String r20 = "(I)V"
            r13 = r1
            ie0.a.d(r13, r14, r15, r16, r17, r18, r19, r20)
            java.lang.Object r2 = r2.get(r5)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r1.setVisibility(r2)
            java.lang.String r14 = "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel"
            java.lang.String r15 = "enableFlashSale"
            java.lang.String r16 = "(ZLcom/tencent/mm/protocal/protobuf/FinderFlashSaleOrderSetting;)V"
            java.lang.String r17 = "android/view/View_EXEC_"
            java.lang.String r18 = "setVisibility"
            java.lang.String r19 = "(I)V"
            r13 = r1
            ie0.a.f(r13, r14, r15, r16, r17, r18, r19)
        Lb3:
            return
        Lb4:
            kotlin.jvm.internal.o.o(r3)
            throw r4
        Lb8:
            java.lang.String r1 = "flashSaleSwitchBtn"
            kotlin.jvm.internal.o.o(r1)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: zk2.b5.A(boolean, wq4.wx0):void");
    }

    public final void B(ms0 ms0Var, di5.a aVar) {
        String str;
        nc ncVar = nc.f334681a;
        zd2.x0 x0Var = (zd2.x0) ncVar.i(zd2.x0.class);
        if (x0Var != null) {
            qp2.c cVar = qp2.f.f338740d;
            MMActivity mMActivity = this.f445416h;
            qp2.f fVarA = qp2.c.a(cVar, mMActivity, mMActivity.getString(R.string.zq), 500L, null, 8, null);
            fVarA.a();
            dd ddVarK = ncVar.k(this.f445417i);
            if (ddVarK != null) {
                MMActivity mMActivity2 = this.f445416h;
                long j16 = x0Var.f444317q.getLong(0);
                long j17 = x0Var.f444313m;
                zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
                if (v0Var == null || (str = v0Var.f444185n) == null) {
                    str = "";
                }
                ((qb2.e4) ddVarK).W(mMActivity2, j16, j17, str, ms0Var, new y4(fVarA, this, aVar, ms0Var));
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.axe;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        rootView.findViewById(R.id.yf);
        oj.o0(((TextView) rootView.findViewById(R.id.fhn)).getPaint(), 0.8f);
        View viewFindViewById = rootView.findViewById(R.id.fho);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f445418m = (MMSwitchBtn) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.rlj);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f445419n = (MMSwitchBtn) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.flg);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f445420o = viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R.id.fhm);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f445421p = viewFindViewById4;
        View viewFindViewById5 = rootView.findViewById(R.id.fh9);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f445422q = viewFindViewById5;
        View viewFindViewById6 = rootView.findViewById(R.id.fha);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f445423r = viewFindViewById6;
        View viewFindViewById7 = rootView.findViewById(R.id.fhk);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f445424s = viewFindViewById7;
        View viewFindViewById8 = rootView.findViewById(R.id.fhl);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f445425t = viewFindViewById8;
        View viewFindViewById9 = rootView.findViewById(R.id.g86);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f445426u = viewFindViewById9;
        View viewFindViewById10 = rootView.findViewById(R.id.qfp);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f445427v = viewFindViewById10;
        View viewFindViewById11 = rootView.findViewById(R.id.qfq);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f445428w = (MMSwitchBtn) viewFindViewById11;
        View viewFindViewById12 = rootView.findViewById(R.id.r47);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.f445429x = viewFindViewById12;
        View viewFindViewById13 = rootView.findViewById(R.id.r48);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.f445430y = (MMSwitchBtn) viewFindViewById13;
        View viewFindViewById14 = rootView.findViewById(R.id.a5a);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        this.f445431z = (FinderLiveProductListOptionView) viewFindViewById14;
        View viewFindViewById15 = rootView.findViewById(R.id.cuy);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        this.A = (FinderLiveProductListOptionView) viewFindViewById15;
        View viewFindViewById16 = rootView.findViewById(R.id.m2);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        this.B = (FinderLiveProductListOptionView) viewFindViewById16;
        View viewFindViewById17 = rootView.findViewById(R.id.lz);
        kotlin.jvm.internal.o.f(viewFindViewById17, "findViewById(...)");
        this.C = (FinderLiveProductListOptionView) viewFindViewById17;
        View viewFindViewById18 = rootView.findViewById(R.id.l7c);
        kotlin.jvm.internal.o.f(viewFindViewById18, "findViewById(...)");
        this.D = viewFindViewById18;
        View viewFindViewById19 = rootView.findViewById(R.id.hdw);
        kotlin.jvm.internal.o.f(viewFindViewById19, "findViewById(...)");
        this.E = viewFindViewById19;
        View view = this.f445420o;
        if (view != null) {
            view.setOnClickListener(new d4(this));
        } else {
            kotlin.jvm.internal.o.o("closeBtn");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void r() {
        di5.a aVar = this.F;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
