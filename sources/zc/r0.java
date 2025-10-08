package zc;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class r0 implements el5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean[] f443444a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u0 f443445b;

    public r0(u0 u0Var, boolean[] zArr) {
        this.f443445b = u0Var;
        this.f443444a = zArr;
    }

    @Override // el5.e
    public void a(MotionEvent motionEvent) {
    }

    @Override // el5.e
    public int b(boolean z16) {
        return 1;
    }

    @Override // el5.e
    public void c(View view, int i16, int i17) {
    }

    @Override // el5.e
    public void d(int i16, float f16) {
        u0 u0Var = this.f443445b;
        u uVar = (u) u0Var.f443408f;
        int iIndexOf = uVar.f443449a.f443459d.indexOf(u0Var);
        w wVar = uVar.f443449a;
        k kVar = iIndexOf >= wVar.f443459d.size() + (-1) ? null : (k) wVar.f443459d.get(iIndexOf + 1);
        if (kVar == null) {
            return;
        }
        if (Float.compare(1.0f, f16) <= 0) {
            boolean[] zArr = this.f443444a;
            if (!zArr[0]) {
                u0Var.getClass();
                View view = ((u0) kVar).f443450h;
                view.clearAnimation();
                view.setTranslationX(0.0f);
                ((u) u0Var.f443408f).f443449a.f(false);
                zArr[0] = true;
            }
        }
        m2.j("", "scrollPercent %f", Float.valueOf(f16));
    }

    @Override // el5.e
    public void e(int i16) {
        u0 u0Var = this.f443445b;
        if (((u) u0Var.f443408f).f443449a.f443459d.size() <= 1) {
            u0Var.f443452m.setEnableGesture(false);
        }
    }

    @Override // el5.e
    public void f() {
    }

    @Override // el5.e
    public boolean g() {
        return false;
    }
}
