package zk2;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class j4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b5 f445578d;

    public j4(b5 b5Var) {
        this.f445578d = b5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel$initOrderSettings$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b5 b5Var = this.f445578d;
        b5.z(b5Var, 1);
        b5.x(b5Var, 0, new i4(b5Var));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel$initOrderSettings$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
