package ya1;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import com.tencent.mm.plugin.appbrand.outerwidget.AppBrandOuterWidget;
import com.tencent.mm.sdk.platformtools.a3;
import ht4.o0;
import ht4.u0;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes8.dex */
public class b implements o0 {
    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) throws NoSuchAlgorithmException {
        Context context = a3.f181960a;
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        if (Build.VERSION.SDK_INT >= 36) {
            AppBrandOuterWidget.c(context, appWidgetManager, appWidgetManager.getAppWidgetIds(new ComponentName(context, (Class<?>) AppBrandOuterWidget.class)));
        } else {
            AppBrandOuterWidget.d(new a(this, appWidgetManager, context));
        }
    }
}
