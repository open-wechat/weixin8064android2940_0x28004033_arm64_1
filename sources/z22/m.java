package z22;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f441203d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f441204e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f441205f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f441206g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ImageView f441207h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Activity f441208i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.a f441209m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ n0 f441210n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f441211o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Intent intent, di5.p pVar, View view, long j16, ImageView imageView, Activity activity, di5.a aVar, n0 n0Var, long j17) {
        super(1);
        this.f441203d = intent;
        this.f441204e = pVar;
        this.f441205f = view;
        this.f441206g = j16;
        this.f441207h = imageView;
        this.f441208i = activity;
        this.f441209m = aVar;
        this.f441210n = n0Var;
        this.f441211o = j17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        long j16 = this.f441206g;
        ImageView imageView = this.f441207h;
        View view2 = this.f441205f;
        Intent intent = this.f441203d;
        if (view != null) {
            String stringExtra = intent.getStringExtra("key_anim_intent_id");
            if (stringExtra == null) {
                stringExtra = "";
            }
            BitmapDrawable bitmapDrawable = new BitmapDrawable(view.getResources(), x.a(view));
            view.setTag(R.id.ehp, this.f441204e);
            u uVar = u.f441242d;
            uVar.getClass();
            u.f441243e.put(stringExtra, new p0(bitmapDrawable, new WeakReference(view)));
            intent.putExtra("key_intent_source_rect", x.d(view));
            uVar.ma(view2, intent);
            Rect rect = (Rect) intent.getParcelableExtra("key_intent_source_rect");
            if (rect == null) {
                rect = new Rect();
            }
            intent.putExtra("KEY_INTENT_ENTER_ITEM_ID", j16);
            imageView.setImageDrawable(bitmapDrawable);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(rect.width(), rect.height());
            layoutParams.topMargin = rect.top;
            layoutParams.leftMargin = rect.left;
            imageView.setLayoutParams(layoutParams);
        }
        Activity activity = this.f441208i;
        if (j16 != activity.getIntent().getLongExtra("KEY_INTENT_ENTER_ITEM_ID", -1L)) {
            this.f441209m.invoke();
            activity.overridePendingTransition(R.anim.f34630bc, R.anim.f34631bd);
        } else {
            intent.putExtra("key_intent_animating_flag", 2);
            u uVar2 = u.f441242d;
            View viewFa = uVar2.Fa(intent);
            Rect rect2 = new Rect();
            view2.getDrawingRect(rect2);
            Rect rectBa = uVar2.Ba(intent);
            float fCa = uVar2.Ca(rect2, rectBa, true);
            float[] fArrIa = uVar2.Ia(rect2, rectBa);
            View view3 = this.f441205f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/finder/animation/ActivityToggleAnimator$exitAnimation$1", "invoke", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/animation/ActivityToggleAnimator$exitAnimation$1", "invoke", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            n0 n0Var = this.f441210n;
            float alpha = n0Var.getBgView().getAlpha();
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            if (viewPropertyAnimatorAnimate != null) {
                viewPropertyAnimatorAnimate.cancel();
            }
            ViewPropertyAnimator viewPropertyAnimatorScaleY = view2.animate().translationX(fArrIa[0]).translationY(fArrIa[1]).scaleX(fCa).scaleY(fCa);
            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view2.animate();
            kotlin.jvm.internal.o.f(viewPropertyAnimatorAnimate2, "animate(...)");
            ViewPropertyAnimator updateListener = viewPropertyAnimatorScaleY.setListener(new a0(viewPropertyAnimatorAnimate2, h.f441187d)).setUpdateListener(new i(n0Var, alpha));
            long j17 = this.f441211o;
            updateListener.setDuration(j17).start();
            Rect rectD = x.d(view2);
            float fCa2 = uVar2.Ca(rectBa, rectD, false);
            float[] fArrIa2 = uVar2.Ia(rectD, rectBa);
            imageView.setVisibility(0);
            imageView.setTranslationX(-fArrIa2[0]);
            imageView.setTranslationY(-fArrIa2[1]);
            imageView.setScaleX(fCa2);
            imageView.setScaleY(fCa2);
            imageView.setAlpha(1.0f);
            ViewPropertyAnimator viewPropertyAnimatorAnimate3 = imageView.animate();
            if (viewPropertyAnimatorAnimate3 != null) {
                viewPropertyAnimatorAnimate3.cancel();
            }
            ViewPropertyAnimator updateListener2 = imageView.animate().scaleX(1.0f).scaleY(1.0f).translationY(1.0f).translationX(1.0f).setUpdateListener(j.f441192d);
            ViewPropertyAnimator viewPropertyAnimatorAnimate4 = view2.animate();
            kotlin.jvm.internal.o.f(viewPropertyAnimatorAnimate4, "animate(...)");
            updateListener2.setListener(new a0(viewPropertyAnimatorAnimate4, new l(viewFa, this.f441207h, this.f441209m, this.f441208i, this.f441203d))).setDuration(j17).start();
        }
        return oh5.f0.f319900a;
    }
}
