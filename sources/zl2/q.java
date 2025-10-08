package zl2;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes2.dex */
public final class q extends o0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // zl2.o0
    public boolean D3() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.f118958b3).getValue()).p()).intValue() == 1;
    }

    @Override // zl2.o0
    public int E3() {
        return 2;
    }

    @Override // zl2.o0
    public int F3() {
        return 20002;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }
}
