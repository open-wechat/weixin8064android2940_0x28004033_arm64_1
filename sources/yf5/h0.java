package yf5;

import android.view.View;
import gg5.w3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f436244d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ double f436245e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f436246f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a1 f436247g;

    public h0(a1 a1Var, double d16, double d17, boolean z16) {
        this.f436247g = a1Var;
        this.f436244d = d16;
        this.f436245e = d17;
        this.f436246f = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = (int) this.f436244d;
        int i17 = (int) this.f436245e;
        a1 a1Var = this.f436247g;
        a1Var.u(i16, i17);
        if (!this.f436246f) {
            a1Var.f436177i.setBackgroundColor(0);
            a1Var.f436176h.setBackgroundColor(-16777216);
            return;
        }
        if (a1Var.m(a1Var.N)) {
            w3.f("XWebNativeInterface", "onVideoEnterFullscreen, maybe live video");
            View view = a1Var.f436182p;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/xweb/extension/video/XWebNativeInterface$34", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/xweb/extension/video/XWebNativeInterface$34", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            a1Var.B.setVisibility(8);
        } else {
            View view2 = a1Var.f436182p;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/xweb/extension/video/XWebNativeInterface$34", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/xweb/extension/video/XWebNativeInterface$34", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (a1Var.f436174f.isXWalkKernel() && a1Var.r(a1Var.f436179m) == null && a1Var.s(a1Var.f436179m) == null) {
            w3.f("XWebNativeInterface", "onVideoEnterFullscreen, xwalk kernel and video view has no surface view or texture view");
            a1Var.f436177i.setBackgroundColor(0);
            a1Var.w(new w(a1Var));
        } else {
            a1Var.f436177i.setBackgroundColor(-16777216);
            a1Var.f436176h.setBackgroundColor(0);
            a1Var.w(new w(a1Var));
        }
    }
}
