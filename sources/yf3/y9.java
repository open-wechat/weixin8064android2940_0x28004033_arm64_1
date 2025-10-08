package yf3;

import android.view.MenuItem;
import com.tencent.mm.plugin.profile.ui.OpenIMKefuProfileSettingUI;

/* loaded from: classes4.dex */
public final class y9 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ OpenIMKefuProfileSettingUI f436099d;

    public y9(OpenIMKefuProfileSettingUI openIMKefuProfileSettingUI) {
        this.f436099d = openIMKefuProfileSettingUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f436099d.finish();
        return false;
    }
}
