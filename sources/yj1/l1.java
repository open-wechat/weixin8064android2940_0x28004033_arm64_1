package yj1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.brandservice.conversation.ui.BizFansSettingUI;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes4.dex */
public final class l1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizFansSettingUI f437224d;

    public l1(BizFansSettingUI bizFansSettingUI) {
        this.f437224d = bizFansSettingUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        this.f437224d.finish();
    }
}
