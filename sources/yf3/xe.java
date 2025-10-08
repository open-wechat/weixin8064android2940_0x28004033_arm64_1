package yf3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI;

/* loaded from: classes13.dex */
public class xe implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ox0.f0 f436083d;

    public xe(SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI, ox0.f0 f0Var) {
        this.f436083d = f0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        nt0.n8.e().d(this.f436083d);
    }
}
