package zn2;

import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;

/* loaded from: classes2.dex */
public final class b implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f446364a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o3 f446365b;

    public b(a aVar, o3 o3Var) {
        this.f446364a = aVar;
        this.f446365b = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        l3 l3Var = this.f446364a.f446363d;
        if (l3Var != null) {
            l3Var.a();
        }
        this.f446365b.z();
    }
}
