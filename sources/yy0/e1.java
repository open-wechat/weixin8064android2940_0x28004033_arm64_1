package yy0;

import android.app.Activity;
import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes7.dex */
public class e1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f440400d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f440401e;

    public e1(Runnable runnable, Activity activity) {
        this.f440400d = runnable;
        this.f440401e = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        rz0.p0.j(false);
        i1.g(false, false);
        Runnable runnable = this.f440400d;
        if (runnable != null) {
            runnable.run();
        }
        this.f440401e.getSharedPreferences(a3.e(), 0).edit().putBoolean("login_upload_contacts_already_displayed", true).commit();
    }
}
