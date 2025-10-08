package z15;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public final class b extends k43.k implements q43.d {

    /* renamed from: d, reason: collision with root package name */
    public final i f441090d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f441090d = new i();
    }

    @Override // q43.d
    public q43.c create() {
        return new e(getActivity(), this.f441090d);
    }
}
