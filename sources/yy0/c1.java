package yy0;

import android.app.Activity;
import android.content.SharedPreferences;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class c1 implements dr.i0 {

    /* renamed from: a, reason: collision with root package name */
    public Runnable f440383a;

    public void a(Activity activity, Runnable runnable) {
        boolean z16 = true;
        if (!r4.G().getBoolean("had_show_permission_guild", true)) {
            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
            if (!pp4.u.h(activity, "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_PHONE_STATE")) {
                tw4.e1.j(activity, R.string.hhk, R.string.hht, R.string.hhl, R.string.f46319sg, new a1(this, activity, runnable), new b1(this));
                z16 = false;
            }
        }
        if (z16) {
            runnable.run();
        }
    }

    public final void b(Activity activity, Runnable runnable) {
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        boolean zA = pp4.u.a(activity, "android.permission.READ_PHONE_STATE", 96, "", "");
        m2.j("MicroMsg.PermissionCheckHelper", "check init, summerper checkPermission checkPhone[%b]", Boolean.valueOf(zA));
        if (!zA) {
            ql3.f.INSTANCE.idkeyStat(462L, 20L, 1L, true);
            this.f440383a = runnable;
            return;
        }
        vn.w0.f384952b.a();
        vn.w0.f384953c.a();
        vn.w0.f384960j.a();
        if (runnable != null) {
            runnable.run();
        }
    }

    public boolean c(Activity activity, int i16, String[] strArr, int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            Object[] objArr = new Object[4];
            objArr[0] = Integer.valueOf(iArr == null ? -1 : iArr.length);
            objArr[1] = Integer.valueOf(i16);
            objArr[2] = strArr;
            boolean z16 = x8.f182599a;
            objArr[3] = new c4();
            m2.s("MicroMsg.PermissionCheckHelper", "onRequestPermissionsResult, grantResults length is:%d requestCode:%d, permissions:%s, stack:%s", objArr);
            return true;
        }
        m2.j("MicroMsg.PermissionCheckHelper", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 32 && i16 != 96) {
            return false;
        }
        if (iArr[0] != 0) {
            SharedPreferences sharedPreferences = activity.getSharedPreferences(a3.e(), 0);
            sharedPreferences.edit().putBoolean(i16 == 32 ? "SP_PERMISSION_HAD_REQUEST_PERMISSION_STORAGE_1" : "SP_PERMISSION_HAD_REQUEST_PERMISSION_PHONE", true).apply();
            sharedPreferences.edit().putInt("SP_PERMISSION_HAD_REQUEST_PERMISSION_UID", a3.f181960a.getApplicationInfo().uid).apply();
        } else if (i16 == 32) {
            ql3.f.INSTANCE.idkeyStat(462L, 19L, 1L, true);
        } else if (i16 == 96) {
            ql3.f.INSTANCE.idkeyStat(462L, 21L, 1L, true);
            vn.w0.f384952b.a();
            vn.w0.f384953c.a();
            vn.w0.f384960j.a();
        }
        if (i16 == 32) {
            b(activity, this.f440383a);
        } else {
            Runnable runnable = this.f440383a;
            if (runnable != null) {
                runnable.run();
            }
        }
        return true;
    }
}
