package yq;

import android.view.View;
import com.tencent.mm.ext.ui.SwipeBackLayout;
import y45.v2;

/* loaded from: classes12.dex */
public class t extends w implements b {

    /* renamed from: a */
    public int f438426a = 0;

    /* renamed from: b */
    public int f438427b = 0;

    /* renamed from: c */
    public final /* synthetic */ SwipeBackLayout f438428c;

    public t(SwipeBackLayout swipeBackLayout, l lVar) {
        this.f438428c = swipeBackLayout;
    }

    @Override // yq.w
    public void a(View view, int i16, int i17, int i18, int i19) {
        SwipeBackLayout swipeBackLayout = this.f438428c;
        if (!swipeBackLayout.f61870u) {
            rc.c.e("MicroMsg.SwipeBackLayout", "[onViewPositionChanged] mHasTranslucent is false", new Object[0]);
            return;
        }
        swipeBackLayout.f61864o = Math.abs(i16 / (swipeBackLayout.f61862m.getWidth() + swipeBackLayout.f61865p.getIntrinsicWidth()));
        swipeBackLayout.f61858f = i16;
        swipeBackLayout.f61859g = i17;
        swipeBackLayout.invalidate();
        n nVar = swipeBackLayout.f61875z;
        if (nVar != null) {
            float f16 = swipeBackLayout.f61864o;
            v2 v2Var = ((q03.q) nVar).f332074a.f353838g;
            kotlin.jvm.internal.o.d(v2Var);
            ((s83.h) v2Var).E(i16, i17, i18, i19, f16);
        }
        if (Float.compare(swipeBackLayout.f61864o, 1.0f) >= 0 && !swipeBackLayout.f61871v) {
            swipeBackLayout.f61871v = true;
            swipeBackLayout.B.post(new o(this));
        } else if (Float.compare(swipeBackLayout.f61864o, 0.01f) <= 0) {
            swipeBackLayout.f61872w = false;
            rc.c.e("MicroMsg.SwipeBackLayout", "[onViewPositionChanged] mScrollPercent:%s mHasCallPopOut:%s", Float.valueOf(swipeBackLayout.f61864o), Boolean.valueOf(swipeBackLayout.f61871v));
        }
        if (swipeBackLayout.f61863n.f438438a == 1) {
            k.b(swipeBackLayout.f61864o);
        }
    }
}
