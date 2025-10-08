package yj1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.brandservice.conversation.ui.BizFansSettingUI;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes4.dex */
public final class n1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizFansSettingUI f437231d;

    public n1(BizFansSettingUI bizFansSettingUI) {
        this.f437231d = bizFansSettingUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        this.f437231d.finish();
    }
}
