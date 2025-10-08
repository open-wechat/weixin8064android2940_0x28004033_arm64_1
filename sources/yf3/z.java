package yf3;

import android.view.MenuItem;
import com.tencent.mm.plugin.profile.ui.BizBindWxaInfoUI;

/* loaded from: classes8.dex */
public class z implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizBindWxaInfoUI f436107d;

    public z(BizBindWxaInfoUI bizBindWxaInfoUI) {
        this.f436107d = bizBindWxaInfoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f436107d.finish();
        return false;
    }
}
