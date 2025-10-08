package zj2;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.View;
import android.view.ViewGroup;
import bk2.u0;
import bk2.u1;
import bk2.y0;
import bv4.n0;
import d72.c0;
import ek2.a0;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import yc2.f3;
import yc2.h0;
import yc2.x0;
import zd2.v0;

/* loaded from: classes3.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f445227d;

    public e(f fVar) {
        this.f445227d = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        dk2.j jVar;
        a0 a0Var;
        a0 a0Var2;
        f fVar = this.f445227d;
        fVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR", true);
        WeakReference weakReference = fVar.f445228d;
        h hVar = (h) weakReference.get();
        if (hVar != null) {
            ((v0) hVar.business(v0.class)).D1 = true;
            hVar.L3(aj0.b.S2, bundle);
        }
        h hVar2 = (h) weakReference.get();
        if (hVar2 != null) {
            hVar2.f445242s = true;
            c0 c0Var = hVar2.f445237n;
            View view = c0Var != null ? c0Var.f208507a : null;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup != null) {
                viewGroup.requestDisallowInterceptTouchEvent(true);
            }
            c0 c0Var2 = hVar2.f445237n;
            if (c0Var2 != null) {
                c0Var2.c(0);
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(hVar2.f445238o, "alpha", 0.1f, 0.8f);
            objectAnimatorOfFloat.setDuration(250L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(hVar2.f445238o, "alpha", 0.8f, 0.1f);
            objectAnimatorOfFloat2.setDuration(250L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(hVar2.f445239p, "alpha", 0.1f, 0.8f);
            objectAnimatorOfFloat3.setDuration(250L);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(hVar2.f445239p, "alpha", 0.8f, 0.1f);
            objectAnimatorOfFloat4.setDuration(250L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorOfFloat);
            animatorSet.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).after(objectAnimatorOfFloat);
            animatorSet.play(objectAnimatorOfFloat4).after(objectAnimatorOfFloat2);
            animatorSet.addListener(new g(hVar2));
            animatorSet.start();
            hVar2.f445240q = animatorSet;
            y0 y0Var = (y0) hVar2.controller(y0.class);
            if (y0Var != null) {
                if (((dk2.j) y0Var.business(dk2.j.class)).B == 2.0f) {
                    u1 u1Var = (u1) y0Var.E3(u1.class);
                    if (u1Var != null && (a0Var2 = u1Var.f16795q) != null) {
                        a0Var2.f221889a.setPlaySpeed(3.0f);
                    }
                } else {
                    u1 u1Var2 = (u1) y0Var.E3(u1.class);
                    if (u1Var2 != null && (a0Var = u1Var2.f16795q) != null) {
                        a0Var.f221889a.setPlaySpeed(2.0f);
                    }
                }
            }
            u0 u0Var = (u0) hVar2.E3(u0.class);
            if (u0Var != null) {
                u0Var.f16791q = true;
            }
        }
        Vibrator vibrator = fVar.f445230f;
        if (vibrator != null) {
            vibrator.vibrate(10L);
        }
        JSONObject jSONObjectB = x0.b(x0.f434680a, null, 1, null);
        h hVar3 = (h) weakReference.get();
        jSONObjectB.put("press_before_type", Float.valueOf((hVar3 == null || (jVar = (dk2.j) hVar3.business(dk2.j.class)) == null) ? 1.0f : jVar.B));
        qa qaVar = (qa) n0.c(qa.class);
        f3[] f3VarArr = f3.f433863d;
        String string = jSONObjectB.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        ((h0) qaVar).sd("watch_live_speed_press", string);
    }
}
