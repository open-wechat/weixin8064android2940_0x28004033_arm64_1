package z22;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;

/* loaded from: classes2.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f441233d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f441234e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f441235f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f441236g;

    public r(kotlin.jvm.internal.h0 h0Var, RecyclerView recyclerView, kotlin.jvm.internal.f0 f0Var, di5.l lVar) {
        this.f441233d = h0Var;
        this.f441234e = recyclerView;
        this.f441235f = f0Var;
        this.f441236g = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h3 h3VarO0 = this.f441234e.o0(this.f441235f.f292775d);
        View view = h3VarO0 != null ? h3VarO0.itemView : null;
        kotlin.jvm.internal.h0 h0Var = this.f441233d;
        h0Var.f292782d = view;
        this.f441236g.invoke(h0Var.f292782d);
    }
}
