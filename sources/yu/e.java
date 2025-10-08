package yu;

import android.view.MenuItem;
import java.util.List;
import tw4.t4;

/* loaded from: classes.dex */
public final class e implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f439701d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f439702e;

    public e(List list, di5.a aVar) {
        this.f439701d = list;
        this.f439702e = aVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        ((a) this.f439701d.get(i16)).f439697b.invoke();
        this.f439702e.invoke();
    }
}
