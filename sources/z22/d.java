package z22;

import android.animation.Animator;
import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.autogen.events.ActivityToggleAnimEndEvent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f441169d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f441170e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Intent f441171f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f441172g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Activity f441173h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(View view, View view2, Intent intent, View view3, Activity activity) {
        super(1);
        this.f441169d = view;
        this.f441170e = view2;
        this.f441171f = intent;
        this.f441172g = view3;
        this.f441173h = activity;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Animator it = (Animator) obj;
        kotlin.jvm.internal.o.g(it, "it");
        View view = this.f441169d;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/animation/ActivityToggleAnimator$enterAnimation$1$2", "invoke", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/animation/ActivityToggleAnimator$enterAnimation$1$2", "invoke", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.f441170e;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/animation/ActivityToggleAnimator$enterAnimation$1$2", "invoke", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/animation/ActivityToggleAnimator$enterAnimation$1$2", "invoke", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Intent intent = this.f441171f;
        intent.removeExtra("key_intent_animating_flag");
        if (!intent.hasExtra("KEY_INTENT_ENTER_ITEM_ID")) {
            u uVar = u.f441242d;
            View view3 = this.f441172g;
            kotlin.jvm.internal.o.e(view3, "null cannot be cast to non-null type android.view.ViewGroup");
            intent.putExtra("KEY_INTENT_ENTER_ITEM_ID", uVar.fa((ViewGroup) view3));
        }
        ActivityToggleAnimEndEvent activityToggleAnimEndEvent = new ActivityToggleAnimEndEvent();
        activityToggleAnimEndEvent.f51313g.f212876a = this.f441173h.hashCode();
        activityToggleAnimEndEvent.e();
        return oh5.f0.f319900a;
    }
}
