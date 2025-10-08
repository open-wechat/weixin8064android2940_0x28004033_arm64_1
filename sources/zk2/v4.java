package zk2;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class v4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b5 f445823d;

    public v4(b5 b5Var) {
        this.f445823d = b5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel$initReplaySettings$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.h0.dd((yc2.h0) mVarC, 1, 1, 0L, 0, 12, null);
        b5 b5Var = this.f445823d;
        b5.y(b5Var, 1, 1, new u4(b5Var, view));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel$initReplaySettings$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
