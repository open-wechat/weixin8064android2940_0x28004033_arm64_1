package yf3;

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import ob3.a;

/* loaded from: classes3.dex */
public final class wb extends a implements com.tencent.mm.ui.tools.w3 {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f436053d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f436054e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f436053d = oh5.h.a(new sb(this));
        oh5.h.a(new vb(this));
        this.f436054e = oh5.h.a(new tb(activity, this));
    }

    public final com.tencent.mm.ui.tools.z3 I3() {
        return (com.tencent.mm.ui.tools.z3) ((oh5.n) this.f436054e).getValue();
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureKeyboardUIC", "onKeyboardHeightChanged, height:" + i16 + ", isResized:" + z16, null);
        ViewGroup.LayoutParams layoutParams = ((LinearLayout) ((oh5.n) this.f436053d).getValue()).getLayoutParams();
        if (layoutParams != null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(layoutParams.height, i16);
            valueAnimatorOfInt.addUpdateListener(new ub(layoutParams, this));
            valueAnimatorOfInt.setDuration(175L);
            valueAnimatorOfInt.start();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        I3().f197543b = null;
        I3().d();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureKeyboardUIC", "onDestroy, keyboardHeightProvider close", null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        com.tencent.mm.ui.tools.z3 z3VarI3 = I3();
        if (z3VarI3 != null) {
            z3VarI3.d();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureKeyboardUIC", "onPause, keyboardHeightProvider close", null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        com.tencent.mm.ui.tools.z3 z3VarI3 = I3();
        if (z3VarI3 != null) {
            z3VarI3.e();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureKeyboardUIC", "onResume, keyboardHeightProvider start", null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureKeyboardUIC", "onWindowFocusChanged, hasFocus:" + z16, null);
        if (z16) {
            com.tencent.mm.ui.tools.z3 z3VarI3 = I3();
            if (z3VarI3 != null) {
                z3VarI3.e();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureKeyboardUIC", "onWindowFocusChanged, keyboardHeightProvider start", null);
        }
    }
}
