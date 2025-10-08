package yc1;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import cb1.h;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeContainerWC;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.widget.f0;
import com.tencent.mm.plugin.appbrand.widget.halfscreen.j0;
import com.tencent.mm.plugin.appbrand.widget.halfscreen.n;
import com.tencent.mm.plugin.appbrand.widget.input.g1;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import s35.m;

/* loaded from: classes8.dex */
public final class e extends FrameLayout {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f433703h = 0;

    /* renamed from: d, reason: collision with root package name */
    public final String f433704d;

    /* renamed from: e, reason: collision with root package name */
    public AppBrandRuntimeContainerWC f433705e;

    /* renamed from: f, reason: collision with root package name */
    public ViewGroup f433706f;

    /* renamed from: g, reason: collision with root package name */
    public View f433707g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context) {
        super(context);
        o.g(context, "context");
        this.f433704d = "MicroMsg.AppBrandActivityContainerView";
    }

    private final k6 getRuntime() {
        AppBrandRuntime activeRuntime = getRuntimeContainer().getActiveRuntime();
        if (activeRuntime instanceof k6) {
            return (k6) activeRuntime;
        }
        return null;
    }

    public final void a(View view, ViewGroup.LayoutParams layoutParams) {
        ViewGroup viewGroup = this.f433706f;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        if (layoutParams != null) {
            ViewGroup viewGroup2 = this.f433706f;
            if (viewGroup2 != null) {
                viewGroup2.addView(view, layoutParams);
                return;
            }
            return;
        }
        ViewGroup viewGroup3 = this.f433706f;
        if (viewGroup3 != null) {
            viewGroup3.addView(view);
        }
    }

    public final void b(ViewGroup container, ViewGroup.LayoutParams layoutParams) {
        Activity activityU;
        o.g(container, "container");
        ViewGroup viewGroup = this.f433706f;
        if (viewGroup != null) {
            removeView(viewGroup);
        }
        this.f433706f = container;
        container.setOnClickListener(b.f433700d);
        k6 runtime = getRuntime();
        if (runtime != null && (activityU = runtime.U()) != null && (this.f433706f instanceof h)) {
            m mVarB = m.b(activityU);
            ViewGroup viewGroup2 = this.f433706f;
            o.e(viewGroup2, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.page.capsulebar.AppBrandCapsuleBarContainerLayout");
            mVarB.d((h) viewGroup2);
        }
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        addView(this.f433706f, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f433705e != null) {
            g1 g1VarD = g1.d(this);
            if (g1VarD != null && g1VarD.dispatchTouchEvent(motionEvent)) {
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j16) {
        k6 runtime;
        j0 j0Var;
        o.g(canvas, "canvas");
        if (view != null && (runtime = getRuntime()) != null && (j0Var = runtime.f79175w2) != null) {
            j0Var.i(canvas, view, n.f85949d);
        }
        return super.drawChild(canvas, view, j16);
    }

    public final AppBrandRuntimeContainerWC getRuntimeContainer() {
        AppBrandRuntimeContainerWC appBrandRuntimeContainerWC = this.f433705e;
        if (appBrandRuntimeContainerWC != null) {
            return appBrandRuntimeContainerWC;
        }
        o.o("runtimeContainer");
        throw null;
    }

    public final String getTAG() {
        return this.f433704d;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev5) {
        j0 j0Var;
        f0 f0Var;
        o.g(ev5, "ev");
        if (this.f433705e != null) {
            k6 runtime = getRuntime();
            boolean z16 = false;
            if (runtime != null && (j0Var = runtime.f79175w2) != null && (f0Var = j0Var.f85928d) != null && f0Var.t(ev5)) {
                z16 = true;
            }
            if (z16) {
                return true;
            }
        }
        return super.onInterceptTouchEvent(ev5);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        try {
            super.onLayout(z16, i16, i17, i18, i19);
            View view = this.f433707g;
            if (!o.b(view != null ? view.getParent() : null, this) || this.f433706f == null) {
                return;
            }
            View view2 = this.f433707g;
            o.d(view2);
            int left = view2.getLeft();
            View view3 = this.f433707g;
            o.d(view3);
            int top = view3.getTop();
            View view4 = this.f433707g;
            o.d(view4);
            int right = view4.getRight();
            ViewGroup viewGroup = this.f433706f;
            o.d(viewGroup);
            ViewGroup viewGroup2 = this.f433706f;
            o.d(viewGroup2);
            viewGroup.layout(left, top - viewGroup2.getMeasuredHeight(), right, top);
        } catch (Exception e16) {
            m2.n(this.f433704d, e16, "", "");
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        j0 j0Var;
        f0 f0Var;
        o.g(event, "event");
        if (this.f433705e != null) {
            k6 runtime = getRuntime();
            boolean z16 = false;
            if (runtime != null && (j0Var = runtime.f79175w2) != null && (f0Var = j0Var.f85928d) != null && f0Var.n(event)) {
                z16 = true;
            }
            if (z16) {
                return true;
            }
        }
        return super.onTouchEvent(event);
    }

    public final void setExternalHeaderAnchor(View view) {
        this.f433707g = view;
    }

    public final void setExternalHeaderVisibility(int i16) {
        ViewGroup viewGroup = this.f433706f;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(i16);
    }

    public final void setExternalHeaderVisibilityWithAnimation(int i16) {
        if (i16 != 0) {
            ViewGroup viewGroup = this.f433706f;
            if (viewGroup != null && viewGroup.getVisibility() == 8) {
                return;
            }
            ViewGroup viewGroup2 = this.f433706f;
            if (viewGroup2 != null ? o.b(viewGroup2.getTag(), Boolean.TRUE) : false) {
                return;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f433706f, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(100L);
            objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            objectAnimatorOfFloat.addListener(new d(this));
            objectAnimatorOfFloat.start();
            return;
        }
        ViewGroup viewGroup3 = this.f433706f;
        if (viewGroup3 != null && viewGroup3.getVisibility() == 0) {
            return;
        }
        ViewGroup viewGroup4 = this.f433706f;
        if (viewGroup4 != null ? o.b(viewGroup4.getTag(), Boolean.TRUE) : false) {
            return;
        }
        ViewGroup viewGroup5 = this.f433706f;
        if (viewGroup5 != null) {
            viewGroup5.setVisibility(0);
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f433706f, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(100L);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat2.addListener(new c(this));
        objectAnimatorOfFloat2.start();
    }

    public final void setRuntimeContainer(AppBrandRuntimeContainerWC appBrandRuntimeContainerWC) {
        o.g(appBrandRuntimeContainerWC, "<set-?>");
        this.f433705e = appBrandRuntimeContainerWC;
    }
}
