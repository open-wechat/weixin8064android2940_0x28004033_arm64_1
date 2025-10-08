package z12;

import android.view.MenuItem;
import com.tencent.mm.R;
import tw4.t4;
import tw4.u7;

/* loaded from: classes2.dex */
public final class b implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f441030d;

    public b(g gVar) {
        this.f441030d = gVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        g gVar = this.f441030d;
        if (itemId == 20002) {
            if (gVar.m()) {
                u7.makeText(gVar.f441035d, R.string.f3u, 0).show();
                return;
            } else {
                gVar.p();
                return;
            }
        }
        if (itemId == 20003) {
            if (gVar.m()) {
                u7.makeText(gVar.f441035d, R.string.f3v, 0).show();
                return;
            } else {
                gVar.r();
                return;
            }
        }
        if (itemId != 20010) {
            return;
        }
        if (gVar.m()) {
            u7.makeText(gVar.f441035d, R.string.f47922ns4, 0).show();
        } else {
            gVar.q();
        }
    }
}
