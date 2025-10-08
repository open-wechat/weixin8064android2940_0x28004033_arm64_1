package ys1;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.downloader_app.search.DownloadSearchUI;
import com.tencent.mm.plugin.downloader_app.ui.DownloadMainUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class l implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DownloadMainUI f439174d;

    public l(DownloadMainUI downloadMainUI) {
        this.f439174d = downloadMainUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        DownloadMainUI downloadMainUI = this.f439174d;
        Intent intent = new Intent(this.f439174d, (Class<?>) DownloadSearchUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(downloadMainUI, arrayList.toArray(), "com/tencent/mm/plugin/downloader_app/ui/DownloadMainUI$2", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        downloadMainUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(downloadMainUI, "com/tencent/mm/plugin/downloader_app/ui/DownloadMainUI$2", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        vs1.a.b(10, 1001, 1, 2, "", "", "");
        return true;
    }
}
