package z22;

import android.app.Activity;
import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.autogen.events.FinderLiveBgPositionChangeEvent;
import com.tencent.mm.plugin.finder.live.viewmodel.component.FinderLiveExitAnimateOpUIC;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.HeadFooterLayout;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import dl.ob;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class n0 extends FrameLayout implements GestureDetector.OnGestureListener {

    /* renamed from: d */
    public final oh5.g f441215d;

    /* renamed from: e */
    public final View f441216e;

    /* renamed from: f */
    public View f441217f;

    /* renamed from: g */
    public View f441218g;

    /* renamed from: h */
    public boolean f441219h;

    /* renamed from: i */
    public b0 f441220i;

    /* renamed from: m */
    public int f441221m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        setBackgroundColor(0);
        this.f441215d = oh5.h.a(new m0(context, this));
        j0 j0Var = new j0(context);
        j0Var.setBackgroundColor(-16777216);
        j0Var.setAlpha(0.0f);
        addView(j0Var, new FrameLayout.LayoutParams(-1, -1));
        this.f441216e = j0Var;
        oh5.g gVarA = oh5.h.a(new k0(context));
        setTag("GestureFrameLayout");
        if (((Boolean) ((oh5.n) gVarA).getValue()).booleanValue()) {
            post(new i0(this));
        }
    }

    private final GestureDetector getTouchDetector() {
        return (GestureDetector) ((oh5.n) this.f441215d).getValue();
    }

    public final HeadFooterLayout a(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = viewGroup.getChildAt(i16);
            kotlin.jvm.internal.o.f(childAt, "getChildAt(...)");
            if ((childAt instanceof ViewGroup) && !(childAt instanceof HeadFooterLayout)) {
                HeadFooterLayout headFooterLayoutA = a((ViewGroup) childAt);
                if (headFooterLayoutA != null) {
                    return headFooterLayoutA;
                }
            } else if (childAt instanceof HeadFooterLayout) {
                HeadFooterLayout headFooterLayout = (HeadFooterLayout) childAt;
                if (viewGroup.getHeight() <= headFooterLayout.getHeight()) {
                    return headFooterLayout;
                }
            } else {
                continue;
            }
        }
        return null;
    }

    public final WxRefreshLayout b(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = viewGroup.getChildAt(i16);
            kotlin.jvm.internal.o.f(childAt, "getChildAt(...)");
            if ((childAt instanceof ViewGroup) && !(childAt instanceof WxRefreshLayout)) {
                WxRefreshLayout wxRefreshLayoutB = b((ViewGroup) childAt);
                if (wxRefreshLayoutB != null) {
                    return wxRefreshLayoutB;
                }
            } else if (childAt instanceof WxRefreshLayout) {
                WxRefreshLayout wxRefreshLayout = (WxRefreshLayout) childAt;
                if (viewGroup.getHeight() <= wxRefreshLayout.getHeight()) {
                    return wxRefreshLayout;
                }
            } else {
                continue;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev5) {
        kotlin.jvm.internal.o.g(ev5, "ev");
        int i16 = this.f441221m;
        if (i16 == -1) {
            if (ev5.getAction() == 3 || ev5.getAction() == 1) {
                this.f441221m = 0;
            }
            return super.dispatchTouchEvent(ev5);
        }
        if (i16 == 0) {
            return super.dispatchTouchEvent(ev5);
        }
        if (i16 == 1) {
            if (ev5.getRawY() >= (getContext().getResources().getDisplayMetrics().heightPixels * 3) / 4) {
                this.f441221m = -1;
                return super.dispatchTouchEvent(ev5);
            }
            MotionEvent motionEventObtain = MotionEvent.obtain(ev5);
            motionEventObtain.setAction(3);
            super.dispatchTouchEvent(motionEventObtain);
            MotionEvent motionEventObtain2 = MotionEvent.obtain(ev5);
            motionEventObtain2.setAction(0);
            GestureDetector touchDetector = getTouchDetector();
            ArrayList arrayList = new ArrayList();
            arrayList.add(motionEventObtain2);
            Collections.reverse(arrayList);
            ie0.a.d(touchDetector, arrayList.toArray(), "com/tencent/mm/plugin/finder/animation/GestureFrameLayout", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
            ie0.a.g(touchDetector, touchDetector.onTouchEvent((MotionEvent) arrayList.get(0)), "com/tencent/mm/plugin/finder/animation/GestureFrameLayout", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
            this.f441221m = 2;
        }
        GestureDetector touchDetector2 = getTouchDetector();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(ev5);
        Collections.reverse(arrayList2);
        ie0.a.d(touchDetector2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/animation/GestureFrameLayout", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.g(touchDetector2, touchDetector2.onTouchEvent((MotionEvent) arrayList2.get(0)), "com/tencent/mm/plugin/finder/animation/GestureFrameLayout", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        if (ev5.getAction() != 3 && ev5.getAction() != 1) {
            return true;
        }
        this.f441221m = 0;
        float fA = a4.a.a(1.0f - ((getContentView().getTranslationY() * 1.0f) / getContentView().getHeight()), 0.0f, 1.0f);
        m2.j("GestureFrameLayout", "[onTouchCancel] scale=" + fA, null);
        if (fA <= 0.8f) {
            this.f441219h = true;
            b0 b0Var = this.f441220i;
            if (b0Var != null) {
                ((wd2.f) b0Var).a(true);
            }
            Context context = getContentView().getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).finish();
            return true;
        }
        View contentView = getContentView();
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList3.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList3);
        ie0.a.d(contentView, arrayList3.toArray(), "com/tencent/mm/plugin/finder/animation/GestureFrameLayout", w71.n.NAME, "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        contentView.setAlpha(((Float) arrayList3.get(0)).floatValue());
        ie0.a.f(contentView, "com/tencent/mm/plugin/finder/animation/GestureFrameLayout", w71.n.NAME, "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        this.f441219h = false;
        b0 b0Var2 = this.f441220i;
        if (b0Var2 != null) {
            ((wd2.f) b0Var2).a(false);
        }
        getContentView().animate().setListener(null).setUpdateListener(new l0(this)).translationX(0.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(280L).start();
        HeadFooterLayout headFooterLayoutA = a(this);
        if (headFooterLayoutA == null) {
            return true;
        }
        headFooterLayoutA.setTranslationY(0.0f);
        return true;
    }

    public final View getBgView() {
        return this.f441216e;
    }

    public final View getContentView() {
        View view = this.f441217f;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("contentView");
        throw null;
    }

    public final b0 getDragListener() {
        return this.f441220i;
    }

    public final View getSourceView() {
        return this.f441218g;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        b0 b0Var = this.f441220i;
        if (b0Var == null) {
            return true;
        }
        FinderLiveExitAnimateOpUIC finderLiveExitAnimateOpUIC = ((wd2.f) b0Var).f390865a;
        m2.j(finderLiveExitAnimateOpUIC.f110543d, "onDragDown", null);
        finderLiveExitAnimateOpUIC.getActivity().getWindow().getDecorView().setBackgroundColor(0);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        kotlin.jvm.internal.o.g(e26, "e2");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/animation/GestureFrameLayout", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/animation/GestureFrameLayout", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        kotlin.jvm.internal.o.g(e26, "e2");
        u.f441242d.getClass();
        View contentView = getContentView();
        contentView.setTranslationY(contentView.getTranslationY() - f17);
        View contentView2 = getContentView();
        contentView2.setTranslationX(contentView2.getTranslationX() - f16);
        float fA = a4.a.a(1.0f - ((getContentView().getTranslationY() * 1.0f) / getContentView().getHeight()), 0.0f, 1.0f);
        b0 b0Var = this.f441220i;
        if (b0Var != null) {
            float translationX = getContentView().getTranslationX();
            float translationY = getContentView().getTranslationY();
            String str = ((wd2.f) b0Var).f390865a.f110543d;
            FinderLiveBgPositionChangeEvent finderLiveBgPositionChangeEvent = new FinderLiveBgPositionChangeEvent();
            ob obVar = finderLiveBgPositionChangeEvent.f51630g;
            obVar.f213755a = (int) translationX;
            obVar.f213756b = (int) translationY;
            obVar.f213757c = fA;
            finderLiveBgPositionChangeEvent.e();
        }
        View view = this.f441216e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(fA));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/animation/GestureFrameLayout", "onScroll", "(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/animation/GestureFrameLayout", "onScroll", "(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        getContentView().setScaleX(fA);
        getContentView().setScaleY(fA);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/animation/GestureFrameLayout", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/animation/GestureFrameLayout", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return false;
    }

    public final void setContentView(View view) {
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.f441217f = view;
    }

    public final void setDragListener(b0 b0Var) {
        this.f441220i = b0Var;
    }

    public final void setDragToClose(boolean z16) {
        this.f441219h = z16;
    }

    public final void setSourceView(View view) {
        this.f441218g = view;
    }
}
