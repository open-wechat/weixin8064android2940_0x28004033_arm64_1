package yy0;

import android.app.Activity;
import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes6.dex */
public class a1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Activity f440376d;

    /* renamed from: e */
    public final /* synthetic */ Runnable f440377e;

    /* renamed from: f */
    public final /* synthetic */ c1 f440378f;

    public a1(c1 c1Var, Activity activity, Runnable runnable) {
        this.f440378f = c1Var;
        this.f440376d = activity;
        this.f440377e = runnable;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        r4.G().putBoolean("had_show_permission_guild", true);
        Activity activity = this.f440376d;
        c1 c1Var = this.f440378f;
        c1Var.getClass();
        boolean zGa = ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ga(activity, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 32, "", "");
        m2.j("MicroMsg.PermissionCheckHelper", "check init, summerper checkPermission checkStorage[%b]", Boolean.valueOf(zGa));
        Runnable runnable = this.f440377e;
        if (zGa) {
            c1Var.b(activity, runnable);
        } else {
            ql3.f.INSTANCE.idkeyStat(462L, 18L, 1L, true);
            c1Var.f440383a = runnable;
        }
    }
}
