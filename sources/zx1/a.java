package zx1;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class a implements ie0.b {
    @Override // ie0.b
    public void a(String str, String str2, String str3, String str4, String str5, Object obj, Object obj2) {
    }

    @Override // ie0.b
    public void b(String str, String str2, String str3, String str4, String str5, Object obj, Object[] objArr) {
        if (obj != null) {
            if (((obj instanceof Activity) || (obj instanceof Fragment) || (obj instanceof android.app.Fragment)) && objArr != null && objArr.length >= 2) {
                Object obj2 = objArr[1];
                o.e(obj2, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) obj2).intValue();
                b.f447884a = iIntValue;
                m2.j("HABBYGE-MALI.PermissionMonitor", "PermissionListener, args: %d", Integer.valueOf(iIntValue));
                b.f447886c = true;
            }
        }
    }
}
