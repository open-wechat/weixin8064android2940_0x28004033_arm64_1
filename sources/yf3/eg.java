package yf3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI3;

/* loaded from: classes13.dex */
public class eg implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ox0.f0 f435527d;

    public eg(SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3, ox0.f0 f0Var) {
        this.f435527d = f0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        nt0.n8.e().d(this.f435527d);
    }
}
