package yv2;

import android.database.DataSetObserver;
import com.tencent.mm.plugin.game.ui.tab.GameTabWidget;

/* loaded from: classes6.dex */
public class l extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GameTabWidget f440026a;

    public l(GameTabWidget gameTabWidget) {
        this.f440026a = gameTabWidget;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        GameTabWidget.a(this.f440026a);
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        GameTabWidget.a(this.f440026a);
    }
}
