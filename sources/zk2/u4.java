package zk2;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import tw4.u7;

/* loaded from: classes3.dex */
public final class u4 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b5 f445814d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f445815e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(b5 b5Var, View view) {
        super(3);
        this.f445814d = b5Var;
        this.f445815e = view;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Number) obj2).intValue();
        ((Number) obj3).intValue();
        if (zBooleanValue) {
            b5 b5Var = this.f445814d;
            View view = b5Var.f445422q;
            if (view == null) {
                kotlin.jvm.internal.o.o("autoChooseIcon");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel$initReplaySettings$1$3$1", "invoke", "(ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel$initReplaySettings$1$3$1", "invoke", "(ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = b5Var.f445423r;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("manualChooseIcon");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel$initReplaySettings$1$3$1", "invoke", "(ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel$initReplaySettings$1$3$1", "invoke", "(ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view3 = this.f445815e;
            u7.g(view3.getContext(), view3.getContext().getString(R.string.f47666e75));
        }
        return oh5.f0.f319900a;
    }
}
