package yj1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.brandservice.conversation.ui.BizFansSettingUI;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes4.dex */
public final class p1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizFansSettingUI f437239d;

    public p1(BizFansSettingUI bizFansSettingUI) {
        this.f437239d = bizFansSettingUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        this.f437239d.finish();
    }
}
