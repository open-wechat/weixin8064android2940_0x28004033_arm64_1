package zl2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.tools.z3;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class x0 extends UIComponent implements w3 {

    /* renamed from: d, reason: collision with root package name */
    public z3 f446149d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f446150e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f446150e = new ArrayList();
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        Iterator it = new ArrayList(this.f446150e).iterator();
        while (it.hasNext()) {
            ((w3) it.next()).n2(i16, z16);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        z3 z3Var = new z3(getActivity());
        this.f446149d = z3Var;
        z3Var.f197543b = this;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        z3 z3Var = this.f446149d;
        if (z3Var != null) {
            z3Var.d();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        z3 z3Var = this.f446149d;
        if (z3Var != null) {
            z3Var.e();
        }
    }
}
