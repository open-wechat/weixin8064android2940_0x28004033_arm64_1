package yj1;

import android.view.MenuItem;
import com.tencent.mm.plugin.brandservice.conversation.ui.BizFansSettingUI;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes4.dex */
public final class f1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BizFansSettingUI f437202d;

    public f1(BizFansSettingUI bizFansSettingUI) {
        this.f437202d = bizFansSettingUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(it, "it");
        this.f437202d.finish();
        return true;
    }
}
