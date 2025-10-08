package ya5;

import android.view.View;
import com.tencent.mm.zoomimage.subsampling.internal.m0;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes14.dex */
public final class a implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f433470d;

    public a(e eVar) {
        this.f433470d = eVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v16) {
        o.g(v16, "v");
        this.f433470d.a();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v16) {
        o.g(v16, "v");
        e eVar = this.f433470d;
        x0 x0Var = eVar.f433475b;
        if (x0Var == null) {
            return;
        }
        m0 m0Var = eVar.f433476c;
        m0Var.getClass();
        wa5.b.d();
        x0 x0Var2 = m0Var.f201620f;
        if (x0Var2 != null) {
            androidx.lifecycle.o oVar = m0Var.f201634t;
            if (oVar != null) {
                oVar.c(m0Var.f201628n);
            }
            m0Var.b("setCoroutineScope");
            m0Var.c("setCoroutineScope");
            y0.c(x0Var2, null);
            m0Var.f201620f = null;
        }
        y0.d(x0Var, "onDetachFromWindow", null, 2, null);
        eVar.f433475b = null;
    }
}
