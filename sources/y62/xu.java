package y62;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.plugin.ld0;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.kp1;
import wq4.n85;
import wq4.v61;

/* loaded from: classes.dex */
public final class xu extends d72.b implements d72.e, h72.v {

    /* renamed from: m */
    public d72.c0 f432194m;

    /* renamed from: n */
    public View f432195n;

    /* renamed from: o */
    public View f432196o;

    /* renamed from: p */
    public WeImageView f432197p;

    /* renamed from: q */
    public cc2.p8 f432198q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xu(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    @Override // h72.v
    public void J() {
        cc2.p8 p8Var = this.f432198q;
        if (p8Var != null) {
            cc2.a9.a(p8Var, true);
        }
    }

    public final void N3(Intent intent) {
        Intent intent2;
        Integer numValueOf = intent != null ? Integer.valueOf(intent.getIntExtra("KEY_PARAMS_DO_ACTION", 0)) : null;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.MoreActionController", "checkAutoShow, doAction:" + numValueOf + ", isLiveStarted:" + ((zd2.v0) business(zd2.v0.class)).W4(), null);
        if (numValueOf != null && numValueOf.intValue() == 1 && ((zd2.v0) business(zd2.v0.class)).W4()) {
            MMActivity mMActivityA3 = A3();
            if (mMActivityA3 != null && (intent2 = mMActivityA3.getIntent()) != null) {
                intent2.putExtra("KEY_PARAMS_DO_ACTION", 0);
            }
            ah0.v.T(1000L, new uu(this));
        }
    }

    public final void O3() {
        rc2.j2 j2Var;
        oh5.f0 f0Var;
        View reddotView = this.f432196o;
        if (((zd2.v0) business(zd2.v0.class)).Q) {
            WeImageView weImageView = this.f432197p;
            if (weImageView != null) {
                weImageView.setImageDrawable(com.tencent.mm.ui.gk.e(B3(), R.raw.icons_filled_more, -1));
            }
        } else if (md2.k4.f304092a.A1()) {
            WeImageView weImageView2 = this.f432197p;
            if (weImageView2 != null) {
                weImageView2.setImageDrawable(com.tencent.mm.ui.gk.e(B3(), R.raw.finder_full_share_new, -1));
            }
        } else {
            View view = this.f432195n;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/MoreActionController", "enableBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/MoreActionController", "enableBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ld0 ld0Var = (ld0) E3(ld0.class);
            if (ld0Var == null || (j2Var = ld0Var.G) == null) {
                reddotView = this.f432196o;
            } else {
                reddotView = j2Var.f344232h;
                kotlin.jvm.internal.o.f(reddotView, "reddotView");
            }
        }
        d72.c0 c0Var = this.f432194m;
        if (c0Var != null) {
            c0Var.c(0);
        }
        StringBuilder sb6 = new StringBuilder("enableBtn moreActionBtn:");
        View view2 = this.f432195n;
        sb6.append(view2 != null ? view2.hashCode() : 0);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.MoreActionController", sb6.toString(), null);
        View view3 = this.f432195n;
        if (view3 != null) {
            view3.setOnClickListener(new vu(this));
        }
        MMActivity mMActivityA3 = A3();
        if (mMActivityA3 != null) {
            cc2.p8 p8Var = new cc2.p8(this, mMActivityA3);
            this.f432198q = p8Var;
            boolean zA1 = md2.k4.f304092a.A1();
            cc2.e8 e8Var = p8Var.f22525f;
            if (zA1) {
                dc2.a aVar = new dc2.a(p8Var, this.f432196o);
                if (e8Var != null) {
                    cc2.p8 p8Var2 = e8Var.f22221v;
                    p8Var2.f22529h = aVar;
                    e8Var.d(new cc2.x6(p8Var2, 0));
                    e8Var.d(new cc2.z6(p8Var2, 0));
                    e8Var.d(new cc2.n6(p8Var2, 0));
                    e8Var.d(new cc2.p6(p8Var2, 0));
                    aVar.b();
                    aVar.n();
                }
            } else if (((zd2.v0) business(zd2.v0.class)).Q) {
                dc2.b bVar = new dc2.b(p8Var, this.f432196o);
                if (e8Var != null) {
                    cc2.p8 p8Var3 = e8Var.f22221v;
                    p8Var3.f22529h = bVar;
                    e8Var.d(new cc2.x6(p8Var3, 3));
                    e8Var.d(new cc2.z6(p8Var3, 3));
                    e8Var.d(new cc2.m6(p8Var3, 3));
                    e8Var.b(new cc2.j2(p8Var3, 3));
                    e8Var.c(new cc2.f1(p8Var3, 3));
                    e8Var.c(new cc2.n5(p8Var3, 3));
                    e8Var.c(new cc2.q5(p8Var3, 3));
                    bVar.b();
                    bVar.n();
                }
            } else {
                dc2.h hVar = new dc2.h(p8Var, reddotView);
                if (e8Var != null) {
                    cc2.p8 p8Var4 = e8Var.f22221v;
                    p8Var4.f22529h = hVar;
                    e8Var.b(new cc2.x6(p8Var4, 2));
                    e8Var.b(new cc2.z6(p8Var4, 2));
                    e8Var.b(new cc2.m6(p8Var4, 2));
                    e8Var.b(new cc2.ea(p8Var4, 2));
                    e8Var.b(new cc2.n6(p8Var4, 2));
                    e8Var.b(new cc2.r8(p8Var4, 2));
                    e8Var.c(new cc2.s8(p8Var4, 2));
                    e8Var.c(new cc2.j9(p8Var4, 2));
                    e8Var.c(new cc2.z8(p8Var4, 2));
                    e8Var.c(new cc2.fa(p8Var4, 2));
                    e8Var.c(new cc2.ha(p8Var4, 2));
                    e8Var.c(new cc2.z9(p8Var4, 2));
                    e8Var.c(new cc2.ca(p8Var4, 2));
                    e8Var.c(new cc2.q9(p8Var4, 2));
                    e8Var.c(new cc2.h9(p8Var4, 2));
                    e8Var.c(new cc2.la(p8Var4, 2));
                    hVar.b();
                    hVar.n();
                }
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            this.f432198q = null;
            com.tencent.mm.sdk.platformtools.m2.e("Finder.MoreActionController", "enbleBtn but activity is null", null);
        }
    }

    public final d72.c0 P3() {
        return this.f432194m;
    }

    public final void Q3() {
        cc2.e8 e8Var;
        cc2.e8 e8Var2;
        TextView textView;
        if (!md2.k4.f304092a.A1()) {
            cc2.p8 p8Var = this.f432198q;
            if (p8Var == null || (e8Var = p8Var.f22525f) == null) {
                return;
            }
            e8Var.e();
            return;
        }
        cc2.p8 p8Var2 = this.f432198q;
        if (p8Var2 == null || (e8Var2 = p8Var2.f22525f) == null) {
            return;
        }
        cc2.p8 p8Var3 = e8Var2.f22221v;
        MMActivity mMActivity = p8Var3.f22521d;
        if (e8Var2.f22203d == null) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) mMActivity, 0, true);
            e8Var2.f22203d = i1Var;
            i1Var.O1 = p8Var3.h();
            com.tencent.mm.ui.widget.dialog.i1 i1Var2 = e8Var2.f22203d;
            if (i1Var2 != null) {
                i1Var2.L1 = true;
            }
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var3 = e8Var2.f22203d;
        if (i1Var3 != null) {
            i1Var3.f198464n = new cc2.h7(e8Var2, p8Var3);
        }
        if (e8Var2.f22210k == null) {
            ((com.tencent.mm.pluginsdk.forward.m) ((qo4.w1) bv4.n0.c(qo4.w1.class))).getClass();
            e8Var2.f22210k = new com.tencent.mm.pluginsdk.forward.m();
            n85 n85Var = (n85) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).da(mMActivity, 14, n85.class);
            if (n85Var != null) {
                n85Var.f405505i = 8;
            }
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var4 = e8Var2.f22203d;
        if (i1Var4 != null) {
            int color = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.n5);
            if (i1Var4.U != null && (textView = i1Var4.Z) != null) {
                textView.setTextColor(color);
            }
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var5 = e8Var2.f22203d;
        if (i1Var5 != null) {
            i1Var5.f198461i = new cc2.q7(e8Var2);
        }
        if (i1Var5 != null) {
            i1Var5.f198477u = e8Var2.f22218s;
        }
        if (i1Var5 != null) {
            i1Var5.f198469q = e8Var2.f22217r;
        }
        if (i1Var5 != null) {
            i1Var5.p(new cc2.i7(e8Var2, p8Var3));
        }
        cc2.u6.a(p8Var3);
        com.tencent.mm.ui.widget.dialog.i1 i1Var6 = e8Var2.f22203d;
        if (i1Var6 != null) {
            i1Var6.u();
        }
    }

    @Override // d72.e
    public void onActivityResult(int i16, int i17, Intent intent) throws JSONException {
        if (i16 == 1009) {
            boolean booleanExtra = intent != null ? intent.getBooleanExtra("KEY_IS_FROM_SETTING", false) : false;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.MoreActionController", "REQUEST_FINDER_LIVE_ROLE fromUserGuide:" + booleanExtra, null);
            zb zbVar = (zb) controller(zb.class);
            if (zbVar != null) {
                zbVar.f432327n = null;
                zbVar.f432328o = null;
                zbVar.f432329p = null;
                zbVar.f432330q = null;
            }
            if (i17 != -1 || booleanExtra) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.MoreActionController", "REQUEST_FINDER_LIVE_ROLE resultCode:" + i17 + ",data:" + intent, null);
            } else {
                qb2.dd ddVarC3 = C3();
                if (ddVarC3 != null) {
                    ((qb2.e4) ddVarC3).p(intent);
                }
            }
            int integer = k12.b.f285577e.u1().getInteger(4);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element", 2);
            jSONObject.put("type", 2);
            jSONObject.put("sub_element", integer);
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0.Ma((yc2.p0) mVarC, yc2.q3.J1, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        qb2.nc ncVar = qb2.nc.f334681a;
        qb2.nc.f334695h.f(23);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveEnd() {
        super.onLiveEnd();
        cc2.p8 p8Var = this.f432198q;
        if (p8Var != null) {
            cc2.e8 e8Var = p8Var.f22525f;
        }
        d72.c0 c0Var = this.f432194m;
        if (c0Var != null) {
            c0Var.c(4);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        ((zd2.v0) business(zd2.v0.class)).E5 = v61Var != null ? (kp1) v61Var.getCustom(70) : null;
        O3();
        MMActivity mMActivityA3 = A3();
        N3(mMActivityA3 != null ? mMActivityA3.getIntent() : null);
    }

    @Override // d72.e
    public void onNewIntent(Intent intent) {
        N3(intent);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        ViewGroup viewGroup = (ViewGroup) pluginLayout.findViewById(R.id.fbg);
        kotlin.jvm.internal.o.d(viewGroup);
        this.f432194m = new d72.c0(viewGroup, this);
        this.f208505i = new wu(this);
        this.f432195n = viewGroup.findViewById(R.id.fbf);
        this.f432197p = (WeImageView) viewGroup.findViewById(R.id.fbe);
        View viewFindViewById = viewGroup.findViewById(R.id.lqe);
        this.f432196o = viewFindViewById;
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/MoreActionController", "onViewMount", "(Landroid/view/ViewGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/controller/MoreActionController", "onViewMount", "(Landroid/view/ViewGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        md2.k4 k4Var = md2.k4.f304092a;
        if (!k4Var.A1()) {
            View viewFindViewById2 = pluginLayout.findViewById(R.id.fbg);
            kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
            k4Var.d((ViewGroup) viewFindViewById2, I3());
        }
        if (((zd2.v0) business(zd2.v0.class)).Q) {
            WeImageView weImageView = this.f432197p;
            if (weImageView != null) {
                weImageView.setImageDrawable(com.tencent.mm.ui.gk.e(pluginLayout.getContext(), R.raw.icons_filled_more, -1));
            }
        } else if (k4Var.A1()) {
            WeImageView weImageView2 = this.f432197p;
            if (weImageView2 != null) {
                weImageView2.setImageDrawable(com.tencent.mm.ui.gk.e(pluginLayout.getContext(), R.raw.finder_full_share_new, -1));
            }
        } else {
            x52.nl nlVar = x52.nl.f420402a;
            if (((Number) ((o32.g) ((oh5.n) x52.nl.f420606z3).getValue()).p()).intValue() == 0) {
                WeImageView weImageView3 = this.f432197p;
                if (weImageView3 != null) {
                    weImageView3.setImageDrawable(com.tencent.mm.ui.gk.e(pluginLayout.getContext(), R.raw.finder_full_share_new, -1));
                }
            } else {
                WeImageView weImageView4 = this.f432197p;
                if (weImageView4 != null) {
                    weImageView4.setImageDrawable(com.tencent.mm.ui.gk.e(pluginLayout.getContext(), R.raw.icons_filled_more, -1));
                }
            }
        }
        d72.c0 c0Var = this.f432194m;
        if (c0Var != null) {
            c0Var.c(8);
        }
        if (((zd2.v0) business(zd2.v0.class)).W4()) {
            O3();
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        d72.c0 c0Var;
        cc2.e8 e8Var;
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        cc2.p8 p8Var = this.f432198q;
        if (p8Var != null && (e8Var = p8Var.f22525f) != null) {
            e8Var.h();
        }
        this.f432198q = null;
        if (!md2.k4.f304092a.A1() && (c0Var = this.f432194m) != null) {
            c0Var.c(8);
        }
        this.f432194m = null;
        this.f432195n = null;
        this.f432196o = null;
        this.f432197p = null;
    }

    @Override // d72.e
    public void resume() {
        MMActivity mMActivityA3 = A3();
        N3(mMActivityA3 != null ? mMActivityA3.getIntent() : null);
    }

    @Override // h72.v
    public void v3(int i16, Bundle bundle) {
        cc2.p8 p8Var;
        if (i16 == 22) {
            cc2.p8 p8Var2 = this.f432198q;
            if (p8Var2 != null) {
                cc2.a9.a(p8Var2, true);
                return;
            }
            return;
        }
        if (i16 != 23 || (p8Var = this.f432198q) == null) {
            return;
        }
        cc2.a9.a(p8Var, false);
    }
}
