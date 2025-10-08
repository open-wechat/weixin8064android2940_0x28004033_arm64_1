package zn2;

import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;

/* loaded from: classes2.dex */
public final class d implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f446368a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o3 f446369b;

    public d(a aVar, o3 o3Var) {
        this.f446368a = aVar;
        this.f446369b = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        l3 l3Var = this.f446368a.f446363d;
        if (l3Var != null) {
            l3Var.a();
        }
        this.f446369b.z();
    }
}
