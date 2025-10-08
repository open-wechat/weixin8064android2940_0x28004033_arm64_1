package z22;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f441179d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f441180e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Activity f441181f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f441182g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f441183h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ n0 f441184i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f441185m;

    public g(View view, Intent intent, Activity activity, View view2, long j16, n0 n0Var, ViewGroup viewGroup) {
        this.f441179d = view;
        this.f441180e = intent;
        this.f441181f = activity;
        this.f441182g = view2;
        this.f441183h = j16;
        this.f441184i = n0Var;
        this.f441185m = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u uVar = u.f441242d;
        View view = this.f441179d;
        Intent intent = this.f441180e;
        uVar.ma(view, intent);
        View viewAa = uVar.aa(this.f441181f, intent);
        n0 n0Var = this.f441184i;
        n0Var.addView(viewAa, n0Var.indexOfChild(n0Var.getBgView()) + 1);
        Rect rect = new Rect();
        this.f441185m.getDrawingRect(rect);
        Rect rectBa = uVar.Ba(intent);
        float fCa = uVar.Ca(rectBa, rect, false);
        float[] fArrIa = uVar.Ia(rect, rectBa);
        uVar.getClass();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(viewAa, arrayList.toArray(), "com/tencent/mm/plugin/finder/animation/ActivityToggleAnimator$enterAnimation$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewAa.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(viewAa, "com/tencent/mm/plugin/finder/animation/ActivityToggleAnimator$enterAnimation$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        ViewPropertyAnimator viewPropertyAnimatorAnimate = viewAa.animate();
        if (viewPropertyAnimatorAnimate != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        ViewPropertyAnimator updateListener = viewAa.animate().translationX(-fArrIa[0]).translationY(-fArrIa[1]).scaleX(fCa).scaleY(fCa).setUpdateListener(c.f441168d);
        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = viewAa.animate();
        kotlin.jvm.internal.o.f(viewPropertyAnimatorAnimate2, "animate(...)");
        ViewPropertyAnimator listener = updateListener.setListener(new a0(viewPropertyAnimatorAnimate2, new d(this.f441182g, viewAa, this.f441180e, this.f441179d, this.f441181f)));
        long j16 = this.f441183h;
        listener.setDuration(j16).start();
        ViewPropertyAnimator viewPropertyAnimatorAnimate3 = view.animate();
        if (viewPropertyAnimatorAnimate3 != null) {
            viewPropertyAnimatorAnimate3.cancel();
        }
        ViewPropertyAnimator updateListener2 = view.animate().translationX(0.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setUpdateListener(new e(view));
        ViewPropertyAnimator viewPropertyAnimatorAnimate4 = view.animate();
        kotlin.jvm.internal.o.f(viewPropertyAnimatorAnimate4, "animate(...)");
        updateListener2.setListener(new a0(viewPropertyAnimatorAnimate4, new f(view))).setDuration(j16).start();
    }
}
