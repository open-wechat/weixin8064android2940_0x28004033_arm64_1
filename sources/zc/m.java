package zc;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public boolean f443416d = false;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f443417e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f443418f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w f443419g;

    public m(w wVar, boolean z16, k kVar) {
        this.f443419g = wVar;
        this.f443417e = z16;
        this.f443418f = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        w wVar = this.f443419g;
        com.tencent.mm.plugin.game.luggage.page.e eVar = ((com.tencent.mm.plugin.game.luggage.page.f) wVar).f131470l;
        if (eVar != null) {
            eVar.b();
        }
        if (this.f443416d) {
            return;
        }
        this.f443416d = true;
        Object objPeek = wVar.f443459d.peek();
        boolean z16 = this.f443417e;
        if (objPeek != null && z16) {
            v vVar = wVar.f443459d;
            k kVar = (k) vVar.peek();
            kVar.getClass();
            View view = ((u0) kVar).f443450h;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", 0.0f, -(view.getWidth() * 0.25f));
            objectAnimatorOfFloat.setDuration(250L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationX", 0.0f);
            objectAnimatorOfFloat2.setDuration(0L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.addListener(new i(kVar, null));
            animatorSet.start();
            ((k) vVar.peek()).e();
        }
        k kVar2 = this.f443418f;
        u0 u0Var = (u0) kVar2;
        u0Var.f443450h.bringToFront();
        View view2 = u0Var.f443450h;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/luggage/container/LuggagePageContainer$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/luggage/container/LuggagePageContainer$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        kVar2.h();
        l lVar = new l(this);
        if (!z16) {
            lVar.run();
            return;
        }
        View view3 = ((u0) kVar2).f443450h;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view3, "translationX", view3.getWidth(), 0.0f);
        objectAnimatorOfFloat3.setDuration(250L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view3, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat4.setDuration(166L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        animatorSet2.addListener(new i(kVar2, lVar));
        animatorSet2.start();
    }
}
