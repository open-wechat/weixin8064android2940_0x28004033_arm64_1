package ya1;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.outerwidget.AppBrandOuterWidget;

/* loaded from: classes8.dex */
public class a implements l {

    /* renamed from: a */
    public final /* synthetic */ AppWidgetManager f433370a;

    /* renamed from: b */
    public final /* synthetic */ Context f433371b;

    public a(b bVar, AppWidgetManager appWidgetManager, Context context) {
        this.f433370a = appWidgetManager;
        this.f433371b = context;
    }

    @Override // ya1.l
    public void a() {
        ComponentName componentName = new ComponentName(this.f433371b, (Class<?>) AppBrandOuterWidget.class);
        AppWidgetManager appWidgetManager = this.f433370a;
        appWidgetManager.notifyAppWidgetViewDataChanged(appWidgetManager.getAppWidgetIds(componentName), R.id.pmb);
    }
}
