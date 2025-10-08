package yj2;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.DanmakuStrokeTextView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import md2.j4;
import qb2.fd;
import zd2.b2;
import zd2.q1;

/* loaded from: classes3.dex */
public class m0 extends wo.o {

    /* renamed from: a, reason: collision with root package name */
    public final Context f437343a;

    /* renamed from: b, reason: collision with root package name */
    public final tb2.e f437344b;

    /* renamed from: c, reason: collision with root package name */
    public final String f437345c;

    public m0(Context context, tb2.e buContext) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        this.f437343a = context;
        this.f437344b = buContext;
        this.f437345c = "LiveDanmakuRender";
    }

    @Override // wo.o, wo.a
    public boolean a(uo.a aVar) {
        return aVar instanceof n0;
    }

    @Override // wo.o
    public int g(Object obj) {
        return 2;
    }

    @Override // wo.o
    public void i(int i16, wo.n nVar, uo.h hVar) throws Resources.NotFoundException, IOException {
        boolean z16 = nVar instanceof l0;
        String str = this.f437345c;
        if (!z16) {
            StringBuilder sb6 = new StringBuilder("viewHolder:");
            sb6.append(nVar);
            sb6.append(" error,data:");
            sb6.append(hVar != null ? hVar.f374547y : null);
            m2.e(str, sb6.toString(), null);
            return;
        }
        tb2.e eVar = this.f437344b;
        q1 q1VarE3 = ((b2) eVar.a(b2.class)).E3();
        if (q1VarE3 != null) {
            int iOrdinal = q1VarE3.f444008a.ordinal();
            oh5.f0 f0Var = oh5.f0.f319900a;
            if (iOrdinal == 0) {
                l0 l0Var = (l0) nVar;
                View view = l0Var.f437330d;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/replay/bullet/LiveDanmakuRender", "onBindViewHolder", "(ILcom/tencent/mm/danmaku/render/ViewDanmakuRender$ViewHolder;Lcom/tencent/mm/danmaku/data/ViewDanmaku;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/replay/bullet/LiveDanmakuRender", "onBindViewHolder", "(ILcom/tencent/mm/danmaku/render/ViewDanmakuRender$ViewHolder;Lcom/tencent/mm/danmaku/data/ViewDanmaku;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                l0Var.f437334h.setTextColor(l0Var.f437330d.getContext().getResources().getColor(R.color.f35393an));
                if (q1VarE3.f444009b) {
                    Object obj = hVar != null ? hVar.f374547y : null;
                    fd fdVar = obj instanceof fd ? (fd) obj : null;
                    if (fdVar != null) {
                        o("case1_NormalComment_" + fdVar.j());
                        if (fdVar.k()) {
                            n(eVar, l0Var, hVar, fdVar);
                        } else {
                            m2.e(str, "bind view holder wrong msg type!", null);
                        }
                    } else {
                        f0Var = null;
                    }
                    if (f0Var == null) {
                        m2.e(str, "bind view holder wrong mode and privilege config!", null);
                        return;
                    }
                    return;
                }
                Object obj2 = hVar != null ? hVar.f374547y : null;
                fd fdVar2 = obj2 instanceof fd ? (fd) obj2 : null;
                if (fdVar2 != null && fdVar2.o() == 4) {
                    Object obj3 = hVar.f374547y;
                    kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.model.IFinderLiveMsg");
                    fd fdVar3 = (fd) obj3;
                    o("case1.1_NormalComment_" + fdVar3.j());
                    n(eVar, l0Var, hVar, fdVar3);
                    return;
                }
                Object obj4 = hVar != null ? hVar.f374547y : null;
                fd fdVar4 = obj4 instanceof fd ? (fd) obj4 : null;
                if (!(fdVar4 != null && fdVar4.o() == 7)) {
                    m2.e(str, "bind view holder wrong mode and privilege config!", null);
                    return;
                }
                Object obj5 = hVar != null ? hVar.f374547y : null;
                fd fdVar5 = obj5 instanceof fd ? (fd) obj5 : null;
                if (fdVar5 != null) {
                    o("case1.2_FreeFloat_" + fdVar5.j());
                    n(eVar, l0Var, hVar, fdVar5);
                    return;
                }
                return;
            }
            if (iOrdinal != 1) {
                throw new oh5.j();
            }
            l0 l0Var2 = (l0) nVar;
            View view2 = l0Var2.f437330d;
            float f16 = ((b2) eVar.a(b2.class)).f443588g;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Float.valueOf(f16));
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/replay/bullet/LiveDanmakuRender", "onBindViewHolder", "(ILcom/tencent/mm/danmaku/render/ViewDanmakuRender$ViewHolder;Lcom/tencent/mm/danmaku/data/ViewDanmaku;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/replay/bullet/LiveDanmakuRender", "onBindViewHolder", "(ILcom/tencent/mm/danmaku/render/ViewDanmakuRender$ViewHolder;Lcom/tencent/mm/danmaku/data/ViewDanmaku;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            View view3 = l0Var2.f437330d;
            boolean z17 = view3.getAlpha() == 1.0f;
            DanmakuStrokeTextView danmakuStrokeTextView = l0Var2.f437334h;
            if (z17) {
                danmakuStrokeTextView.setTextColor(view3.getContext().getResources().getColor(R.color.f35393an));
            } else {
                danmakuStrokeTextView.setTextColor(view3.getContext().getResources().getColor(R.color.BW_100_Alpha_0_8));
            }
            if (q1VarE3.f444009b) {
                Object obj6 = hVar != null ? hVar.f374547y : null;
                fd fdVar6 = obj6 instanceof fd ? (fd) obj6 : null;
                if (fdVar6 == null) {
                    Object obj7 = hVar != null ? hVar.f374547y : null;
                    yd2.c cVar = obj7 instanceof yd2.c ? (yd2.c) obj7 : null;
                    if (cVar != null) {
                        StringBuilder sb7 = new StringBuilder("case_4_Danmaku_Box_");
                        sb7.append(hVar.f374525c);
                        sb7.append('_');
                        sb7.append(cVar.j());
                        o(sb7.toString());
                    } else {
                        f0Var = null;
                    }
                } else if (fdVar6.k()) {
                    StringBuilder sb8 = new StringBuilder("case_2_Danmaku_privilege_");
                    sb8.append(hVar.f374525c);
                    sb8.append('_');
                    sb8.append(fdVar6.j());
                    o(sb8.toString());
                    n(eVar, l0Var2, hVar, fdVar6);
                } else {
                    StringBuilder sb9 = new StringBuilder("case_3_Danmaku_comment_");
                    sb9.append(hVar.f374525c);
                    sb9.append('_');
                    sb9.append(fdVar6.j());
                    o(sb9.toString());
                    m(eVar, l0Var2, hVar, fdVar6);
                }
                if (f0Var == null) {
                    StringBuilder sb10 = new StringBuilder("bind view holder with privilege error,");
                    sb10.append(hVar != null ? Long.valueOf(hVar.f374525c) : null);
                    sb10.append(",data:");
                    sb10.append(hVar != null ? hVar.f374547y : null);
                    m2.e(str, sb10.toString(), null);
                    return;
                }
                return;
            }
            Object obj8 = hVar != null ? hVar.f374547y : null;
            fd fdVar7 = obj8 instanceof fd ? (fd) obj8 : null;
            if (fdVar7 == null) {
                Object obj9 = hVar != null ? hVar.f374547y : null;
                yd2.c cVar2 = obj9 instanceof yd2.c ? (yd2.c) obj9 : null;
                if (cVar2 != null) {
                    StringBuilder sb11 = new StringBuilder("case_5_Danmaku_normalBox_");
                    sb11.append(hVar.f374525c);
                    sb11.append('_');
                    sb11.append(cVar2.j());
                    o(sb11.toString());
                } else {
                    f0Var = null;
                }
            } else if (fdVar7.o() == 4) {
                StringBuilder sb12 = new StringBuilder("case_4.1_Danmaku_normalComment_");
                sb12.append(hVar.f374525c);
                sb12.append('_');
                sb12.append(fdVar7.j());
                o(sb12.toString());
                n(eVar, l0Var2, hVar, fdVar7);
            } else {
                StringBuilder sb13 = new StringBuilder("case_4.2_Danmaku_normalComment_");
                sb13.append(hVar.f374525c);
                sb13.append('_');
                sb13.append(fdVar7.j());
                o(sb13.toString());
                m(eVar, l0Var2, hVar, fdVar7);
            }
            if (f0Var == null) {
                StringBuilder sb14 = new StringBuilder("bind view holder error,");
                sb14.append(hVar != null ? Long.valueOf(hVar.f374525c) : null);
                sb14.append(",data:");
                sb14.append(hVar != null ? hVar.f374547y : null);
                m2.e(str, sb14.toString(), null);
            }
        }
    }

    @Override // wo.o
    public wo.n j(int i16) {
        View viewInflate = LayoutInflater.from(this.f437343a).inflate(R.layout.apb, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new l0(viewInflate);
    }

    @Override // wo.o
    public void k(uo.h hVar, vo.d dVar) {
        Object obj = hVar != null ? hVar.E : null;
        l0 l0Var = obj instanceof l0 ? (l0) obj : null;
        if (l0Var != null) {
            MMPAGView mMPAGView = l0Var.f437338l;
            if (mMPAGView != null && mMPAGView.getVisibility() == 0) {
                mMPAGView.d();
                mMPAGView.g();
            }
            MMPAGView mMPAGView2 = l0Var.f437339m;
            if (mMPAGView2 != null && mMPAGView2.getVisibility() == 0) {
                mMPAGView2.d();
                mMPAGView2.g();
            }
        }
    }

    @Override // wo.o, wo.a
    /* renamed from: l */
    public void f(uo.h hVar) {
        Object obj = hVar != null ? hVar.E : null;
        l0 l0Var = obj instanceof l0 ? (l0) obj : null;
        if (l0Var != null) {
            MMPAGView mMPAGView = l0Var.f437338l;
            if (mMPAGView != null && mMPAGView.f()) {
                mMPAGView.n();
            }
            MMPAGView mMPAGView2 = l0Var.f437339m;
            if (mMPAGView2 != null && mMPAGView2.f()) {
                mMPAGView2.n();
            }
            View view = l0Var.f437336j;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -2;
            }
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = -2;
            }
            View view2 = l0Var.f437335i;
            ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.width = -2;
            }
            ViewGroup.LayoutParams layoutParams4 = view2.getLayoutParams();
            if (layoutParams4 != null) {
                layoutParams4.height = -2;
            }
            DanmakuStrokeTextView danmakuStrokeTextView = l0Var.f437334h;
            ViewGroup.LayoutParams layoutParams5 = danmakuStrokeTextView.getLayoutParams();
            if (layoutParams5 != null) {
                layoutParams5.width = -2;
            }
            ViewGroup.LayoutParams layoutParams6 = danmakuStrokeTextView.getLayoutParams();
            if (layoutParams6 != null) {
                layoutParams6.height = -2;
            }
            View view3 = l0Var.f437330d;
            ViewGroup.LayoutParams layoutParams7 = view3.getLayoutParams();
            if (layoutParams7 != null) {
                layoutParams7.width = -2;
            }
            ViewGroup.LayoutParams layoutParams8 = view3.getLayoutParams();
            if (layoutParams8 != null) {
                layoutParams8.height = -2;
            }
        }
        super.f(hVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0735  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0738  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x073a  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x075f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0762  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x08b6  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x08b9  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x08bb  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x08be  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x08de  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x090a  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0914  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0937  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x093a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0286  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m(tb2.e r45, yj2.l0 r46, uo.h r47, qb2.fd r48) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2576
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yj2.m0.m(tb2.e, yj2.l0, uo.h, qb2.fd):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0253  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n(tb2.e r41, yj2.l0 r42, uo.h r43, qb2.fd r44) throws android.content.res.Resources.NotFoundException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 1149
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yj2.m0.n(tb2.e, yj2.l0, uo.h, qb2.fd):void");
    }

    public final void o(String str) {
        if (j4.f304079a.E()) {
            StringBuilder sb6 = new StringBuilder("bind view holder curThread:");
            sb6.append(Thread.currentThread().getName());
            sb6.append(",commentMode:");
            tb2.e eVar = this.f437344b;
            q1 q1VarE3 = ((b2) eVar.a(b2.class)).E3();
            sb6.append(q1VarE3 != null ? q1VarE3.f444008a : null);
            sb6.append(',');
            sb6.append(str);
            sb6.append(",alphaValue:");
            sb6.append(((b2) eVar.a(b2.class)).f443588g);
            sb6.append(",showPrivilegeDanmaku:");
            q1 q1VarE32 = ((b2) eVar.a(b2.class)).E3();
            sb6.append(q1VarE32 != null ? Boolean.valueOf(q1VarE32.f444009b) : null);
            sb6.append('!');
            m2.j(this.f437345c, sb6.toString(), null);
        }
    }
}
