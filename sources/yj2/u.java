package yj2;

import android.os.Message;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import md2.k4;

/* loaded from: classes3.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final p f437368a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.p f437369b;

    /* renamed from: c, reason: collision with root package name */
    public final String f437370c;

    /* renamed from: d, reason: collision with root package name */
    public o f437371d;

    public u(tb2.e liveBuContext, p liveDanmakuView, e0 config, di5.p pVar) {
        kotlin.jvm.internal.o.g(liveBuContext, "liveBuContext");
        kotlin.jvm.internal.o.g(liveDanmakuView, "liveDanmakuView");
        kotlin.jvm.internal.o.g(config, "config");
        this.f437368a = liveDanmakuView;
        this.f437369b = pVar;
        this.f437370c = "LiveDanmakuAdapter";
        View view = liveDanmakuView.getView();
        StringBuilder sb6 = new StringBuilder("initManager,manager:");
        sb6.append(this.f437371d);
        sb6.append(",bulletView:");
        sb6.append(view.hashCode());
        sb6.append(",manager view:");
        o oVar = this.f437371d;
        View view2 = oVar != null ? ((e) oVar).f437295a : null;
        sb6.append(view2 != null ? view2.hashCode() : 0);
        m2.s("LiveDanmakuAdapter", sb6.toString(), null);
        o oVar2 = this.f437371d;
        if (oVar2 != null) {
            if (kotlin.jvm.internal.o.b(view, oVar2 != null ? ((e) oVar2).f437295a : null)) {
                return;
            }
        }
        h0 h0Var = new h0(view, liveBuContext, config);
        h0Var.f437302h = new r(this);
        this.f437371d = h0Var;
    }

    public final View a() {
        return this.f437368a.getF118017f();
    }

    public final void b(uo.h viewDanmaku) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(viewDanmaku, "viewDanmaku");
        o oVar = this.f437371d;
        if (oVar != null) {
            to.p pVarI = ((e) oVar).i();
            wo.n nVar = viewDanmaku.E;
            if (nVar != null) {
                pVarI.d(viewDanmaku, nVar);
                pVarI.e();
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.e(this.f437370c, "notifyItemChange viewDanmaku:" + viewDanmaku.hashCode() + " data:" + viewDanmaku.f374547y + " ,but it's viewHolder is null!", null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0161 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x003c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yj2.u.c(java.lang.Object):void");
    }

    public final void d(uo.h viewDanmaku) {
        kotlin.jvm.internal.o.g(viewDanmaku, "viewDanmaku");
        o oVar = this.f437371d;
        if (oVar != null) {
            to.p pVarI = ((e) oVar).i();
            viewDanmaku.f374546x = true;
            pVarI.e();
        }
    }

    public final void e(uo.e eVar) {
        k4.f304092a.M2(this.f437370c, "setMaskBitmap mask:" + eVar);
        o oVar = this.f437371d;
        if (oVar != null) {
            to.w wVar = ((e) oVar).i().f366092d.L;
            wVar.getClass();
            Message messageObtain = Message.obtain();
            messageObtain.what = 15;
            messageObtain.obj = eVar;
            if (wVar.a()) {
                wVar.f366104a.sendMessage(messageObtain);
            }
        }
    }
}
