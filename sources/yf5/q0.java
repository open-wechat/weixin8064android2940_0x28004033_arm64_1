package yf5;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f436261d;

    public q0(a1 a1Var) {
        this.f436261d = a1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.f436261d.f436179m;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/xweb/extension/video/XWebNativeInterface$41", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/xweb/extension/video/XWebNativeInterface$41", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
