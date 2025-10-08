package yy0;

import android.app.Activity;
import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class d1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f440393d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f440394e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Runnable f440395f;

    public d1(int i16, Activity activity, Runnable runnable) {
        this.f440393d = i16;
        this.f440394e = activity;
        this.f440395f = runnable;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = this.f440393d;
        m2.j("MicroMsg.PostLoginUtil", "[cpan] kv report logid:%d scene:%d", 11438, Integer.valueOf(i17));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11438, Integer.valueOf(i17));
        rz0.p0.j(true);
        i1.g(true, false);
        e.a(e.f440397b);
        Runnable runnable = this.f440395f;
        if (runnable != null) {
            runnable.run();
        }
        this.f440394e.getSharedPreferences(a3.e(), 0).edit().putBoolean("login_upload_contacts_already_displayed", true).commit();
    }
}
