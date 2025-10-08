package y62;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.StrokeTextView;
import com.tencent.mm.view.MMPAGView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class y4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k5 f432220d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f432221e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f432222f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f432223g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f432224h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f432225i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ float f432226m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f432227n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f432228o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f432229p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4(k5 k5Var, String str, String str2, float f16, float f17, float f18, float f19, float f26, String str3, String str4, Continuation continuation) {
        super(2, continuation);
        this.f432220d = k5Var;
        this.f432221e = str;
        this.f432222f = str2;
        this.f432223g = f16;
        this.f432224h = f17;
        this.f432225i = f18;
        this.f432226m = f19;
        this.f432227n = f26;
        this.f432228o = str3;
        this.f432229p = str4;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y4(this.f432220d, this.f432221e, this.f432222f, this.f432223g, this.f432224h, this.f432225i, this.f432226m, this.f432227n, this.f432228o, this.f432229p, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        v4 v4Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        k5 k5Var = this.f432220d;
        ViewGroup viewGroup = k5Var.f431081m;
        Context context = viewGroup != null ? viewGroup.getContext() : null;
        if (context == null) {
            v4Var = null;
        } else {
            String str = this.f432221e;
            String strT3 = k5Var.T3(str);
            if (strT3.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.GestureEffectPagController", "#getStreamWidgetForSdkId sdkId not found in business:".concat(str), null);
                v4Var = null;
            } else {
                Map map = k5Var.f431088t;
                v4Var = (v4) ((LinkedHashMap) map).get(str);
                if (v4Var == null) {
                    FrameLayout frameLayout = new FrameLayout(context);
                    ViewGroup viewGroup2 = k5Var.f431081m;
                    if (viewGroup2 != null) {
                        viewGroup2.addView(frameLayout);
                    }
                    ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                    if (layoutParams != null && (layoutParams instanceof FrameLayout.LayoutParams)) {
                        layoutParams.width = -1;
                        layoutParams.height = -1;
                        frameLayout.requestLayout();
                    }
                    FrameLayout frameLayout2 = new FrameLayout(context);
                    frameLayout.addView(frameLayout2);
                    ViewGroup.LayoutParams layoutParams2 = frameLayout2.getLayoutParams();
                    if (layoutParams2 != null && (layoutParams2 instanceof FrameLayout.LayoutParams)) {
                        layoutParams2.width = -1;
                        layoutParams2.height = -1;
                        ((FrameLayout.LayoutParams) layoutParams2).gravity = 17;
                        frameLayout2.requestLayout();
                    }
                    MMPAGView mMPAGView = new MMPAGView(context);
                    s65.k2 k2Var = s65.k2.f352543a;
                    s65.i2[] i2VarArr = s65.i2.f352507d;
                    mMPAGView.o(x52.nl.f420402a.a(s65.x5.C1));
                    frameLayout2.addView(mMPAGView, new FrameLayout.LayoutParams(-1, -1));
                    StrokeTextView strokeTextView = new StrokeTextView(context);
                    strokeTextView.setMaxWidth(com.tencent.mm.ui.lk.a(context, CdnLogic.kAppTypeNewLife));
                    strokeTextView.setMaxLines(1);
                    strokeTextView.setTextColor(context.getResources().getColor(R.color.f35940q6));
                    strokeTextView.setVisibility(8);
                    strokeTextView.setStrokeColor(Color.parseColor("#FF99B4"));
                    strokeTextView.setStrokeWidth(4.0f);
                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams3.gravity = 17;
                    frameLayout2.addView(strokeTextView, layoutParams3);
                    v4 v4Var2 = new v4(frameLayout, frameLayout2, mMPAGView, strokeTextView, null, null);
                    map.put(str, v4Var2);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.GestureEffectPagController", "#getStreamWidgetForSdkId now widgetBucket.count=" + map.size(), null);
                    v4Var = v4Var2;
                }
                v4Var.f431963e = (Rect) ((LinkedHashMap) k5Var.f431089u).get(strT3);
            }
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (v4Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.GestureEffectPagController", "#executeAnimationCommand streamWidget is null", null);
            return f0Var;
        }
        kotlinx.coroutines.q2 q2Var = v4Var.f431964f;
        if (!(q2Var != null && q2Var.a()) && !v4Var.f431961c.f()) {
            k5 k5Var2 = this.f432220d;
            v4Var.f431964f = ld2.u.d(k5Var2, null, null, new x4(this.f432222f, k5Var2, this.f432223g, this.f432224h, this.f432225i, this.f432226m, this.f432227n, this.f432228o, v4Var, this.f432229p, null), 3, null);
        }
        return f0Var;
    }
}
