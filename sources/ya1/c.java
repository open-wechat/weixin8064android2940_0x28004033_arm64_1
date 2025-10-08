package ya1;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.widget.RemoteViews;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.outerwidget.AppBrandOuterWidget;
import com.tencent.mm.plugin.appbrand.outerwidget.Service.AppBrandWidgetGridService;
import com.tencent.mm.plugin.appbrand.outerwidget.entry.WidgetEntryActivity;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import eo.g0;
import ht4.o0;
import java.util.List;

/* loaded from: classes8.dex */
public class c implements l {
    @Override // ya1.l
    public void a() {
        o0 o0Var = AppBrandOuterWidget.f81251a;
        m2.j("MicroMsg.AppBrandOuterWidget", "refreshGridView", null);
        Context context = a3.f181960a;
        String packageName = context.getPackageName();
        o oVar = o.f433386c;
        List list = oVar.f433387a;
        RemoteViews remoteViews = new RemoteViews(packageName, list == null ? R.layout.f44212hm : n.f433385a[list.size()]);
        if (Build.VERSION.SDK_INT < 36) {
            remoteViews.setRemoteAdapter(R.id.pmb, new Intent(context, (Class<?>) AppBrandWidgetGridService.class));
        } else if (oVar.f433387a != null) {
            za1.e eVar = new za1.e(context);
            RemoteViews.RemoteCollectionItems.Builder builder = new RemoteViews.RemoteCollectionItems.Builder();
            for (int i16 = 0; i16 < oVar.f433387a.size(); i16++) {
                builder.addItem(i16, eVar.getViewAt(i16));
            }
            remoteViews.setRemoteAdapter(R.id.pmb, builder.build());
        }
        remoteViews.setEmptyView(R.id.pmb, R.id.pmc);
        AppBrandOuterWidget.a(remoteViews, R.id.pmg, "action_click_bg", 3);
        remoteViews.setPendingIntentTemplate(R.id.pmb, PendingIntent.getActivity(context, 0, new Intent(context, (Class<?>) WidgetEntryActivity.class), g0.b(134217728)));
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        appWidgetManager.updateAppWidget(appWidgetManager.getAppWidgetIds(new ComponentName(context, (Class<?>) AppBrandOuterWidget.class)), remoteViews);
    }
}
