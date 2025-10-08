package za1;

import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import ya1.m;
import ya1.o;

/* loaded from: classes8.dex */
public class e implements RemoteViewsService.RemoteViewsFactory {

    /* renamed from: a, reason: collision with root package name */
    public final Context f443047a;

    public e(Context context) {
        this.f443047a = context;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public int getCount() {
        List list = o.f433386c.f433387a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public RemoteViews getLoadingView() {
        return new RemoteViews(this.f443047a.getPackageName(), R.layout.f44217hr);
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public RemoteViews getViewAt(int i16) {
        o oVar = o.f433386c;
        List list = oVar.f433387a;
        if (list == null || i16 < 0 || i16 >= list.size()) {
            return null;
        }
        m mVar = (m) oVar.f433387a.get(i16);
        RemoteViews remoteViews = new RemoteViews(this.f443047a.getPackageName(), R.layout.f44217hr);
        remoteViews.setTextViewText(R.id.pmf, mVar.f433383b);
        remoteViews.setImageViewBitmap(R.id.pme, oVar.f433388b[i16]);
        Intent intent = new Intent();
        intent.putExtra("extra_item", mVar.f433382a);
        intent.putExtra("extra_action", "action_click_item");
        remoteViews.setOnClickFillInIntent(R.id.pme, intent);
        remoteViews.setOnClickFillInIntent(R.id.pmf, intent);
        Intent intent2 = new Intent();
        intent2.putExtra("extra_action", "action_click_bg");
        remoteViews.setOnClickFillInIntent(R.id.pmd, intent2);
        return remoteViews;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public int getViewTypeCount() {
        return 1;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public void onCreate() {
        m2.j("MicroMsg.AppBrandOuterWidget", "onCreate", null);
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public void onDataSetChanged() {
        m2.j("MicroMsg.AppBrandOuterWidget", "onDataSetChanged", null);
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public void onDestroy() {
        m2.j("MicroMsg.AppBrandOuterWidget", "onDestroy", null);
        o oVar = o.f433386c;
        if (oVar.f433387a != null) {
            oVar.f433387a = null;
        }
    }
}
