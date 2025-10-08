package z25;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import ft4.f;
import hl.i1;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import pb3.u0;
import s25.j;

/* loaded from: classes.dex */
public final class c extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final g f441297d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f441297d = h.a(new b(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        String stringExtra;
        super.onActivityResult(i16, i17, intent);
        if (i17 != -1 || i16 != 1 || intent == null || (stringExtra = intent.getStringExtra("Contact_User")) == null) {
            return;
        }
        WxRecyclerView wxRecyclerViewK = ((i1) ((n) this.f441297d).getValue()).k();
        o.f(wxRecyclerViewK, "getSelectContactRv(...)");
        MvvmList mvvmListA = u0.a(wxRecyclerViewK);
        if (mvvmListA != null) {
            mvvmListA.r(j.G.a(stringExtra, j.V, 0));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        f stateCenter;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new a(this));
    }
}
