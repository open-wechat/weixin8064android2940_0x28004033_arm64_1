package zk2;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopHotSellView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f445805d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f445806e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShopHotSellView f445807f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q0 f445808g;

    public u0(TextView textView, View view, FinderLiveShopHotSellView finderLiveShopHotSellView, q0 q0Var) {
        this.f445805d = textView;
        this.f445806e = view;
        this.f445807f = finderLiveShopHotSellView;
        this.f445808g = q0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f445805d.setVisibility(0);
        View view = this.f445806e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShopHotSellView$bgEnterAnim$2$1$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShopHotSellView$bgEnterAnim$2$1$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        float e_a = this.f445807f.getE_A();
        View view2 = this.f445806e;
        view2.setTranslationY(e_a);
        ViewPropertyAnimator viewPropertyAnimatorTranslationY = view2.animate().translationY(0.0f);
        q0 q0Var = this.f445808g;
        int i16 = q0Var.f445728a - q0Var.f445729b;
        if (i16 < 100) {
            i16 = 100;
        }
        viewPropertyAnimatorTranslationY.setDuration(i16).start();
    }
}
