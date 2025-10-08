package yf5;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class c0 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f436222d;

    public c0(a1 a1Var) {
        this.f436222d = a1Var;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        a1 a1Var = this.f436222d;
        if (!a1Var.M) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        if (action == 1) {
            a1Var.T = 0;
        } else if (action != 5) {
            if (action == 6) {
                a1Var.T = 0;
            }
        } else if (motionEvent.getPointerCount() == 2) {
            a1Var.T = 1;
        }
        if (motionEvent.getAction() == 1 && a1Var.f436204y1 == 3 && !a1Var.m(a1Var.N)) {
            double d16 = (a1Var.N * a1Var.f436178l1) / 100.0d;
            a1Var.w(new f0(a1Var, true, d16));
            a1Var.a(d16);
            a1Var.f436204y1 = 0;
        }
        if (a1Var.T == 1) {
            return a1Var.L.onTouchEvent(motionEvent);
        }
        GestureDetector gestureDetector = a1Var.K;
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Collections.reverse(arrayList);
        ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/xweb/extension/video/XWebNativeInterface$2", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        boolean zOnTouchEvent = gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0));
        ie0.a.g(gestureDetector, zOnTouchEvent, "com/tencent/xweb/extension/video/XWebNativeInterface$2", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        return zOnTouchEvent;
    }
}
