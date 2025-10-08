package zk2;

import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import tw4.u7;

/* loaded from: classes.dex */
public final class b4 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b5 f445415d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(b5 b5Var) {
        super(2);
        this.f445415d = b5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        b5 b5Var = this.f445415d;
        if (zBooleanValue) {
            MMSwitchBtn mMSwitchBtn = b5Var.f445419n;
            if (mMSwitchBtn == null) {
                kotlin.jvm.internal.o.o("askForPromoteSwitchBtn");
                throw null;
            }
            mMSwitchBtn.setCheck(zBooleanValue2);
        } else {
            MMSwitchBtn mMSwitchBtn2 = b5Var.f445419n;
            if (mMSwitchBtn2 == null) {
                kotlin.jvm.internal.o.o("askForPromoteSwitchBtn");
                throw null;
            }
            mMSwitchBtn2.setCheck(!zBooleanValue2);
            MMActivity mMActivity = b5Var.f445416h;
            u7.g(mMActivity, mMActivity.getString(R.string.f47666e75));
        }
        return oh5.f0.f319900a;
    }
}
