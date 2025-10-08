package yj2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import wq4.ku1;
import wq4.ou1;

/* loaded from: classes2.dex */
public final class y0 extends wo.o {

    /* renamed from: a, reason: collision with root package name */
    public final Context f437381a;

    /* renamed from: b, reason: collision with root package name */
    public final String f437382b;

    public y0(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f437381a = context;
        this.f437382b = "ReplayTextDanmakuRender";
    }

    @Override // wo.o
    public int g(Object obj) {
        return 1;
    }

    @Override // wo.o
    public void i(int i16, wo.n viewHolder, uo.h danmaku) {
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        kotlin.jvm.internal.o.g(danmaku, "danmaku");
        x0 x0Var = (x0) viewHolder;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Object obj = danmaku.f374547y;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveMsgProxy");
        ku1 ku1Var = (ku1) ((ou1) obj).getCustom(0);
        String string = ku1Var != null ? ku1Var.getString(2) : null;
        ((w90.e) xVar).getClass();
        x0Var.f437380g.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(this.f437381a, string));
    }

    @Override // wo.o
    public wo.n j(int i16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        View viewInflate = LayoutInflater.from(this.f437381a).inflate(R.layout.ay7, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        x0 x0Var = new x0(viewInflate);
        oj.o0(x0Var.f437380g.getPaint(), 0.8f);
        m2.j(this.f437382b, "onCreateViewHolder: cost = " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        return x0Var;
    }
}
