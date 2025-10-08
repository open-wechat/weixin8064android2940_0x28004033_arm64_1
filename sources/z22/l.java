package z22;

import android.animation.Animator;
import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f441197d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f441198e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f441199f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Activity f441200g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Intent f441201h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(View view, ImageView imageView, di5.a aVar, Activity activity, Intent intent) {
        super(1);
        this.f441197d = view;
        this.f441198e = imageView;
        this.f441199f = aVar;
        this.f441200g = activity;
        this.f441201h = intent;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Animator it = (Animator) obj;
        kotlin.jvm.internal.o.g(it, "it");
        View view = this.f441197d;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/animation/ActivityToggleAnimator$exitAnimation$1$6", "invoke", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/animation/ActivityToggleAnimator$exitAnimation$1$6", "invoke", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        di5.a aVar = this.f441199f;
        ImageView imageView = this.f441198e;
        imageView.post(new k(imageView, aVar, this.f441200g, this.f441201h));
        m2.j("ActivityToggleAnimator", "[exitAnimation] end", null);
        return oh5.f0.f319900a;
    }
}
