package ye2;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;

/* loaded from: classes2.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f435140d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(p0 p0Var) {
        super(0);
        this.f435140d = p0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Activity context = this.f435140d.f435180a;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}
