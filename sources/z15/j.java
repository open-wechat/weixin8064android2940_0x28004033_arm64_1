package z15;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import d05.a0;
import k43.u;
import k43.y;
import k43.z;
import kotlin.jvm.internal.i0;

/* loaded from: classes3.dex */
public final class j extends k43.j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // k43.j
    public void M3() {
        m2.j("LegoBaseUI", "Importing implementation: " + u.class.getSimpleName() + " for interface: " + k43.i.class.getSimpleName(), null);
        if (!k43.i.class.isAssignableFrom(u.class)) {
            throw new IllegalArgumentException((u.class.getSimpleName() + " does not implement " + k43.i.class.getSimpleName()).toString());
        }
        J3(R.id.f40735ss1, u.class);
        a0.b(u.class, k43.i.class);
        N3(this, R.id.l3x, i0.a(y.class));
        L3(this, i0.a(z.class));
        m2.j("LegoBaseUI", "Importing implementation: " + a.class.getSimpleName() + " for interface: " + o43.b.class.getSimpleName(), null);
        if (!o43.b.class.isAssignableFrom(a.class)) {
            throw new IllegalArgumentException((a.class.getSimpleName() + " does not implement " + o43.b.class.getSimpleName()).toString());
        }
        K3(a.class);
        a0.b(a.class, o43.b.class);
        m2.j("LegoBaseUI", "Importing implementation: " + l43.g.class.getSimpleName() + " for interface: " + l43.m.class.getSimpleName(), null);
        if (!l43.m.class.isAssignableFrom(l43.g.class)) {
            throw new IllegalArgumentException((l43.g.class.getSimpleName() + " does not implement " + l43.m.class.getSimpleName()).toString());
        }
        K3(l43.g.class);
        a0.b(l43.g.class, l43.m.class);
        m2.j("LegoBaseUI", "Importing implementation: " + f.class.getSimpleName() + " for interface: " + q43.e.class.getSimpleName(), null);
        if (!q43.e.class.isAssignableFrom(f.class)) {
            throw new IllegalArgumentException((f.class.getSimpleName() + " does not implement " + q43.e.class.getSimpleName()).toString());
        }
        K3(f.class);
        a0.b(f.class, q43.e.class);
        m2.j("LegoBaseUI", "Importing implementation: " + b.class.getSimpleName() + " for interface: " + q43.d.class.getSimpleName(), null);
        if (q43.d.class.isAssignableFrom(b.class)) {
            K3(b.class);
            a0.b(b.class, q43.d.class);
        } else {
            throw new IllegalArgumentException((b.class.getSimpleName() + " does not implement " + q43.d.class.getSimpleName()).toString());
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.e__;
    }
}
