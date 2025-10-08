package zl3;

import androidx.appcompat.app.AppCompatActivity;
import d05.z;

/* loaded from: classes2.dex */
public final class h implements k75.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f446173a;

    public h(m mVar) {
        this.f446173a = mVar;
    }

    @Override // k75.c
    public void a(boolean z16) {
        AppCompatActivity activity = this.f446173a.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        z zVar = z.f207384a;
        b bVar = (b) zVar.a(activity).a(b.class);
        AppCompatActivity activity2 = bVar.getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        q qVar = (q) zVar.a(activity2).a(q.class);
        kotlinx.coroutines.l.d(qVar.getLifecycleScope(), null, null, new p(bVar.f446164f, qVar, null), 3, null);
    }

    @Override // k75.c
    public boolean onLoadMore() {
        AppCompatActivity activity = this.f446173a.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        z zVar = z.f207384a;
        q qVar = (q) zVar.a(activity).a(q.class);
        AppCompatActivity activity2 = qVar.getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        kotlinx.coroutines.l.d(qVar.getLifecycleScope(), null, null, new p(((b) zVar.a(activity2).a(b.class)).f446164f, qVar, null), 3, null);
        return true;
    }
}
