package yf3;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import di5.a;

/* loaded from: classes7.dex */
public final class qa extends FrameLayout {

    /* renamed from: d */
    public final a f435858d;

    /* renamed from: e */
    public ViewGroup f435859e;

    /* renamed from: f */
    public View f435860f;

    /* renamed from: g */
    public Activity f435861g;

    /* renamed from: h */
    public androidx.customview.widget.l f435862h;

    /* renamed from: i */
    public float f435863i;

    /* renamed from: m */
    public int f435864m;

    /* renamed from: n */
    public boolean f435865n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa(Activity context, a dragEnableBlock) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(dragEnableBlock, "dragEnableBlock");
        this.f435858d = dragEnableBlock;
        this.f435861g = context;
        this.f435862h = new androidx.customview.widget.l(getContext(), this, new pa(this));
    }

    @Override // android.view.View
    public void computeScroll() {
        androidx.customview.widget.l lVar = this.f435862h;
        if (lVar == null) {
            kotlin.jvm.internal.o.o("mViewDragHelper");
            throw null;
        }
        if (lVar.h(true)) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        if (!((Boolean) this.f435858d.invoke()).booleanValue()) {
            return false;
        }
        androidx.customview.widget.l lVar = this.f435862h;
        if (lVar != null) {
            return lVar.t(event);
        }
        kotlin.jvm.internal.o.o("mViewDragHelper");
        throw null;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        androidx.customview.widget.l lVar = this.f435862h;
        if (lVar != null) {
            lVar.m(event);
            return true;
        }
        kotlin.jvm.internal.o.o("mViewDragHelper");
        throw null;
    }
}
