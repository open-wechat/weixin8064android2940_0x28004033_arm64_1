package z22;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC;
import s65.l1;

/* loaded from: classes3.dex */
public final class h0 implements l1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f441188d;

    public h0(n0 n0Var) {
        this.f441188d = n0Var;
    }

    @Override // s65.l1
    public boolean a(int i16, int i17, int i18, boolean z16, boolean z17) {
        if (i17 >= 0) {
            return false;
        }
        n0 n0Var = this.f441188d;
        if (n0Var.f441221m != 0) {
            return false;
        }
        n0Var.f441221m = 1;
        Context context = n0Var.getContentView().getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        f11.a aVar = (f11.a) zVar.a((AppCompatActivity) context).d(f11.a.class);
        if (aVar == null) {
            return false;
        }
        ((FinderBulletUIC) aVar).E3();
        return false;
    }

    @Override // s65.l1
    public void e(int i16) {
    }

    @Override // s65.l1
    public boolean f(int i16, int i17, int i18, boolean z16, boolean z17) {
        return false;
    }
}
