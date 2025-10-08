package yh;

import android.content.Intent;
import android.content.pm.PackageManager;
import bv4.n0;
import co4.q;
import ti1.q0;

/* loaded from: classes11.dex */
public class h implements ie0.b {
    @Override // ie0.b
    public void a(String str, String str2, String str3, String str4, String str5, Object obj, Object obj2) {
    }

    @Override // ie0.b
    public void b(String str, String str2, String str3, String str4, String str5, Object obj, Object[] objArr) throws PackageManager.NameNotFoundException, ClassNotFoundException {
        if (((q0) ((q) n0.c(q.class))).ya()) {
            a.c("bindService", str, str2, str3, str4, str5, obj, objArr);
            for (Object obj2 : objArr) {
                if (obj2 instanceof Intent) {
                    gu4.h0.b(str, (Intent) obj2);
                }
            }
        }
    }
}
