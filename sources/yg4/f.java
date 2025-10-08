package yg4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes9.dex */
public abstract class f {
    public static boolean a() {
        return ((Boolean) j1.u().d().m(y2.USERINFO_WALLETLOCK_GESTURE_IS_OPENED_BOOLEAN_SYNC, Boolean.FALSE)).booleanValue();
    }

    public static void b(boolean z16) {
        m2.j("MicroMsg.GestureGuardManager", "setUserSetGesturePwd: %b", Boolean.valueOf(z16));
        j1.u().d().x(y2.USERINFO_WALLETLOCK_GESTURE_IS_OPENED_BOOLEAN_SYNC, Boolean.valueOf(z16));
        j1.u().d().i(true);
    }
}
