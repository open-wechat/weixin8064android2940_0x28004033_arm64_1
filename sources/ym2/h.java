package ym2;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class h implements RecyclerView.a {

    /* renamed from: d */
    public boolean f437798d = true;

    /* renamed from: e */
    public final /* synthetic */ RecyclerView f437799e;

    /* renamed from: f */
    public final /* synthetic */ n f437800f;

    public h(RecyclerView recyclerView, n nVar) {
        this.f437799e = recyclerView;
        this.f437800f = nVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public void V1(View view) {
        kotlin.jvm.internal.o.g(view, "view");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public void h2(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        if (this.f437798d) {
            this.f437798d = false;
            n nVar = this.f437800f;
            RecyclerView recyclerView = this.f437799e;
            recyclerView.post(new g(nVar, recyclerView));
        }
    }
}
