package ze2;

import ah0.v;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.megavideo.topstory.DoubleLayerView;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import dl2.w;
import fk2.f3;
import oh5.f0;
import we2.u0;
import wq4.kg2;
import wq4.q04;
import xm2.j7;
import ye2.p0;

/* loaded from: classes2.dex */
public final class m extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.megavideo.topstory.flow.e f444441e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f444442f = oh5.h.a(k.f444439d);

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f444443g = oh5.h.a(l.f444440d);

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f444444h = oh5.h.a(new f(this));

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f444445i = oh5.h.a(new e(this));

    /* renamed from: m, reason: collision with root package name */
    public final boolean f444446m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f444447n;

    /* renamed from: o, reason: collision with root package name */
    public RecyclerView f444448o;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public m(com.tencent.mm.plugin.finder.megavideo.topstory.flow.e r5) {
        /*
            r4 = this;
            r4.<init>()
            r4.f444441e = r5
            ze2.k r0 = ze2.k.f444439d
            oh5.g r0 = oh5.h.a(r0)
            r4.f444442f = r0
            ze2.l r0 = ze2.l.f444440d
            oh5.g r0 = oh5.h.a(r0)
            r4.f444443g = r0
            ze2.f r0 = new ze2.f
            r0.<init>(r4)
            oh5.g r0 = oh5.h.a(r0)
            r4.f444444h = r0
            ze2.e r0 = new ze2.e
            r0.<init>(r4)
            oh5.g r0 = oh5.h.a(r0)
            r4.f444445i = r0
            r0 = 0
            if (r5 == 0) goto L5c
            r1 = r5
            ye2.p0 r1 = (ye2.p0) r1
            java.lang.Boolean r2 = r1.C
            if (r2 != 0) goto L57
            com.tencent.mm.plugin.finder.storage.a20 r2 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            oh5.g r2 = com.tencent.mm.plugin.finder.storage.a20.W5
            oh5.n r2 = (oh5.n) r2
            java.lang.Object r2 = r2.getValue()
            o32.g r2 = (o32.g) r2
            java.lang.Object r2 = r2.p()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r3 = 2
            if (r2 != r3) goto L50
            r2 = 1
            goto L51
        L50:
            r2 = r0
        L51:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.C = r2
        L57:
            boolean r1 = r2.booleanValue()
            goto L5d
        L5c:
            r1 = r0
        L5d:
            r4.f444446m = r1
            if (r5 == 0) goto L68
            r0 = r5
            ye2.p0 r0 = (ye2.p0) r0
            boolean r0 = r0.h()
        L68:
            r4.f444447n = r0
            r0 = 0
            if (r5 == 0) goto La6
            ye2.p0 r5 = (ye2.p0) r5
            android.app.Activity r5 = r5.f435180a
            if (r5 == 0) goto La6
            d05.z r1 = d05.z.f207384a
            boolean r2 = r5 instanceof androidx.appcompat.app.AppCompatActivity
            if (r2 == 0) goto L9a
            androidx.appcompat.app.AppCompatActivity r5 = (androidx.appcompat.app.AppCompatActivity) r5
            d05.v r5 = r1.a(r5)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.jz> r1 = com.tencent.mm.plugin.finder.viewmodel.component.jz.class
            androidx.lifecycle.c1 r5 = r5.a(r1)
            com.tencent.mm.plugin.finder.viewmodel.component.jz r5 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) r5
            r1 = 9
            h42.c r5 = r5.L3(r1)
            if (r5 == 0) goto La6
            ze2.a r1 = new ze2.a
            r1.<init>(r4)
            r5.a(r1)
            oh5.f0 r5 = oh5.f0.f319900a
            goto La7
        L9a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
        La6:
            r5 = r0
        La7:
            if (r5 != 0) goto Lb0
            java.lang.String r5 = "init fail, context is null!"
            java.lang.String r1 = "Finder.MegaVideoCardConvert"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r5, r0)
        Lb0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ze2.m.<init>(com.tencent.mm.plugin.finder.megavideo.topstory.flow.e):void");
    }

    public static final void n(m mVar, s0 s0Var, View view, af2.a aVar, MotionEvent motionEvent) {
        com.tencent.mm.plugin.finder.megavideo.topstory.flow.e eVar;
        mVar.getClass();
        m2.j("Finder.MegaVideoCardConvert", "[onMediaLongClick] feedId=".concat(v.t(aVar.getItemId())), null);
        if (aVar.getIsPreview() || (eVar = mVar.f444441e) == null) {
            return;
        }
        i1 i1Var = new i1(s0Var.f20431e, 1, false);
        p0 p0Var = (p0) eVar;
        i1Var.f198461i = new ye2.o(aVar, p0Var);
        i1Var.f198469q = new ye2.p(p0Var, aVar);
        ((f3) n0.c(f3.class)).ga(s0Var, aVar.getItemId(), aVar.getFeedObject());
        view.performHapticFeedback(0, 2);
        i1Var.u();
    }

    @Override // c75.r
    public int e() {
        return R.layout.dk9;
    }

    @Override // c75.r
    public void g(RecyclerView recyclerView, WxRecyclerAdapter adapter) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(adapter, "adapter");
        super.g(recyclerView, adapter);
        this.f444448o = recyclerView;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0870  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x08a7  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x08dc  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x08fb  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x090c  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x090e  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x094b  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0951  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0963  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x096e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013b  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r55, c75.c r56, int r57, int r58, boolean r59, java.util.List r60) {
        /*
            Method dump skipped, instructions count: 2424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ze2.m.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        FrameLayout frameLayout;
        f0 f0Var;
        j7 j7Var;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        DoubleLayerView doubleLayerView = (DoubleLayerView) holder.n(R.id.hqu);
        ViewGroup.LayoutParams layoutParams = doubleLayerView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.height = fi5.d.b((o() / 16.0f) * 9.0f);
            marginLayoutParams.width = o();
        }
        u0 u0Var = u0.f391426a;
        if (u0Var.g() && (frameLayout = (FrameLayout) holder.n(R.id.iqf)) != null) {
            View viewInflate = ad.b(holder.f20431e).inflate(R.layout.b2j, (ViewGroup) null, false);
            kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.video.FinderVideoLayout");
            FinderVideoLayout finderVideoLayout = (FinderVideoLayout) viewInflate;
            com.tencent.mm.plugin.finder.megavideo.topstory.flow.e eVar = this.f444441e;
            if (eVar == null || (j7Var = ((p0) eVar).f435187h) == null) {
                f0Var = null;
            } else {
                finderVideoLayout.setVideoCore(j7Var);
                f0Var = f0.f319900a;
            }
            if (f0Var == null) {
                m2.e("Finder.MegaVideoCardConvert", "create video layout fail,video core is null!", null);
            }
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams2.gravity = 17;
            frameLayout.addView(finderVideoLayout, 0, layoutParams2);
        }
        TextView textView = (TextView) holder.n(R.id.hih);
        if (textView != null) {
            sj.a(textView);
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(holder.hashCode());
        sb6.append(" MegaVideoCreateViewHolder screenWidth=");
        sb6.append(((Number) ((oh5.n) this.f444442f).getValue()).intValue());
        sb6.append(",cover size=(");
        ViewGroup.LayoutParams layoutParams3 = doubleLayerView.getLayoutParams();
        sb6.append(layoutParams3 != null ? Integer.valueOf(layoutParams3.width) : null);
        sb6.append(" * ");
        ViewGroup.LayoutParams layoutParams4 = doubleLayerView.getLayoutParams();
        sb6.append(layoutParams4 != null ? Integer.valueOf(layoutParams4.height) : null);
        sb6.append(')');
        u0Var.l("Finder.MegaVideoCardConvert", sb6.toString());
    }

    @Override // c75.r
    public void j(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.j(recyclerView);
        this.f444448o = null;
    }

    @Override // c75.r
    public void k(s0 holder) {
        boolean z16;
        kotlin.jvm.internal.o.g(holder, "holder");
        boolean z17 = false;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str2 = z.f182616a;
        }
        if (z17) {
            m2.j("Finder.MegaVideoCardConvert", "Debug " + holder.hashCode() + " onViewDetachedFromWindow", null);
        }
    }

    @Override // c75.r
    public void l(s0 holder) {
        boolean z16;
        kotlin.jvm.internal.o.g(holder, "holder");
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) holder.n(R.id.e_k);
        if (finderVideoLayout != null) {
            finderVideoLayout.R();
            finderVideoLayout.setMuteListener(null);
            finderVideoLayout.U();
        }
        boolean z17 = false;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str2 = z.f182616a;
        }
        if (z17) {
            m2.j("Finder.MegaVideoCardConvert", "Debug " + holder.hashCode() + " onViewRecycled", null);
        }
    }

    public final int o() {
        return ((Number) this.f444444h.getValue()).intValue();
    }

    public final float p(long j16, BaseFinderFeed baseFinderFeed, q04 q04Var) {
        float f16;
        String str;
        boolean z16;
        if (j16 <= 0 || q04Var.getLong(24) <= 0) {
            String strM = ej2.h.f221756a.c(baseFinderFeed.getItemId(), q04Var, false).m();
            float f17 = w.c(w.f214876a, strM, false, false, false, 14, null).field_playProgress;
            if (f17 > 0.0f) {
                str = strM;
                f16 = f17;
            } else {
                kg2 playhistory_info = baseFinderFeed.getFeedObject().getFeedObject().getPlayhistory_info();
                int integer = playhistory_info != null ? playhistory_info.getInteger(0) : 0;
                f16 = (integer <= 0 || q04Var.getLong(24) <= 0) ? 0.0f : (integer * 1.0f) / q04Var.getLong(24);
                str = strM;
            }
        } else {
            f16 = (j16 * 1.0f) / q04Var.getLong(24);
            str = "";
        }
        boolean z17 = true;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str2 = z.f182616a;
            z16 = false;
        }
        if (!z16 && !vs4.c.a()) {
            String str3 = z.f182616a;
            z17 = false;
        }
        if (z17) {
            StringBuilder sb6 = new StringBuilder("Debug setPlayProgress lastPlayTimeMs=");
            sb6.append(j16);
            sb6.append(",cachePlayProgress=");
            sb6.append(w.c(w.f214876a, str, false, false, false, 14, null).field_playProgress);
            sb6.append(",breakPointTimeMs=");
            kg2 playhistory_info2 = baseFinderFeed.getFeedObject().getFeedObject().getPlayhistory_info();
            sb6.append(playhistory_info2 != null ? Integer.valueOf(playhistory_info2.getInteger(0)) : null);
            sb6.append(",videoDuration=");
            sb6.append(q04Var.getLong(24));
            m2.j("Finder.MegaVideoCardConvert", sb6.toString(), null);
        }
        return f16;
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0526  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q(c75.s0 r27, int r28, af2.a r29) {
        /*
            Method dump skipped, instructions count: 1329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ze2.m.q(c75.s0, int, af2.a):void");
    }
}
