package zk2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.ArrayList;
import java.util.Collections;
import tw4.u7;
import wq4.zk2;

/* loaded from: classes3.dex */
public final class q4 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ b5 f445744d;

    /* renamed from: e */
    public final /* synthetic */ zk2 f445745e;

    /* renamed from: f */
    public final /* synthetic */ r4 f445746f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4(b5 b5Var, zk2 zk2Var, r4 r4Var) {
        super(3);
        this.f445744d = b5Var;
        this.f445745e = zk2Var;
        this.f445746f = r4Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        b5 b5Var = this.f445744d;
        if (zBooleanValue) {
            boolean z16 = iIntValue == 1;
            MMSwitchBtn mMSwitchBtn = b5Var.f445418m;
            if (mMSwitchBtn == null) {
                kotlin.jvm.internal.o.o("productReplaySwitchBtn");
                throw null;
            }
            mMSwitchBtn.setCheck(z16);
            View view = b5Var.f445421p;
            if (view == null) {
                kotlin.jvm.internal.o.o("optionParent");
                throw null;
            }
            int i16 = z16 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel$initReplaySettings$1$1$onStatusChange$1", "invoke", "(ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel$initReplaySettings$1$1$onStatusChange$1", "invoke", "(ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = b5Var.f445422q;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("autoChooseIcon");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel$initReplaySettings$1$1$onStatusChange$1", "invoke", "(ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel$initReplaySettings$1$1$onStatusChange$1", "invoke", "(ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = b5Var.f445423r;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("manualChooseIcon");
                throw null;
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel$initReplaySettings$1$1$onStatusChange$1", "invoke", "(ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel$initReplaySettings$1$1$onStatusChange$1", "invoke", "(ZII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            Integer numValueOf = Integer.valueOf(iIntValue);
            zk2 zk2Var = this.f445745e;
            zk2Var.set(0, numValueOf);
            zk2Var.set(1, Integer.valueOf(iIntValue2));
        } else {
            MMSwitchBtn mMSwitchBtn2 = b5Var.f445418m;
            if (mMSwitchBtn2 == null) {
                kotlin.jvm.internal.o.o("productReplaySwitchBtn");
                throw null;
            }
            mMSwitchBtn2.setSwitchListener(null);
            MMSwitchBtn mMSwitchBtn3 = b5Var.f445418m;
            if (mMSwitchBtn3 == null) {
                kotlin.jvm.internal.o.o("productReplaySwitchBtn");
                throw null;
            }
            mMSwitchBtn3.setCheck(!mMSwitchBtn3.f197967x);
            MMActivity mMActivity = b5Var.f445416h;
            u7.g(mMActivity, mMActivity.getString(R.string.e75));
            MMSwitchBtn mMSwitchBtn4 = b5Var.f445418m;
            if (mMSwitchBtn4 == null) {
                kotlin.jvm.internal.o.o("productReplaySwitchBtn");
                throw null;
            }
            mMSwitchBtn4.postDelayed(new p4(b5Var, this.f445746f), 100L);
        }
        return oh5.f0.f319900a;
    }
}
