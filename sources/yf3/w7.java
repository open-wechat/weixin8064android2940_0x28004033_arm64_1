package yf3;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.NormalProfileHeaderPreference;

/* loaded from: classes7.dex */
public class w7 implements View.OnCreateContextMenuListener {

    /* renamed from: d */
    public final /* synthetic */ NormalProfileHeaderPreference f436049d;

    public w7(NormalProfileHeaderPreference normalProfileHeaderPreference) {
        this.f436049d = normalProfileHeaderPreference;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(this.f436049d.P.getString(R.string.sr));
    }
}
