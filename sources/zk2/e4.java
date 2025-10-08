package zk2;

import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import tw4.u7;
import wq4.wx0;

/* loaded from: classes3.dex */
public final class e4 implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b5 f445488a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ wx0 f445489b;

    public e4(b5 b5Var, wx0 wx0Var) {
        this.f445488a = b5Var;
        this.f445489b = wx0Var;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        MMActivity mMActivity;
        int i16;
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FLASH_SALE_ENABLED_BOOLEAN_SYNC, Boolean.valueOf(z16));
        b5 b5Var = this.f445488a;
        if (z16) {
            mMActivity = b5Var.f445416h;
            i16 = R.string.lqv;
        } else {
            mMActivity = b5Var.f445416h;
            i16 = R.string.lqu;
        }
        String string = mMActivity.getString(i16);
        kotlin.jvm.internal.o.d(string);
        u7.i(b5Var.f445416h, string, R.raw.icons_filled_done);
        b5Var.A(z16, this.f445489b);
    }
}
