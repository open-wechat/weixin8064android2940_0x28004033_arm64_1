package yf3;

import android.view.MenuItem;
import com.tencent.mm.plugin.profile.ui.SayHiPictureUI;

/* loaded from: classes.dex */
public final class xb implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SayHiPictureUI f436077d;

    public xb(SayHiPictureUI sayHiPictureUI) {
        this.f436077d = sayHiPictureUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f436077d.finish();
        return true;
    }
}
