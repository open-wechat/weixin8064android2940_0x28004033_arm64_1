package z43;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import hl.b1;
import k43.l;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes3.dex */
public final class g extends l implements b, h {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f441929d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f441929d = oh5.h.a(new f(this));
    }

    @Override // k43.l
    public int I3() {
        return R.layout.e_8;
    }

    public final b1 K3() {
        return (b1) ((n) this.f441929d).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        K3().a().a();
    }
}
