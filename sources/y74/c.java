package y74;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;
import androidx.core.graphics.drawable.IconCompat;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ting.TingNotificationProxy;
import com.tencent.mm.plugin.ting.notification.TingBroadcastReceiver;
import com.tencent.mm.plugin.ting.notification.TingNotificationReceiver;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import eo.g0;
import g70.f;
import gf5.kb0;
import h70.j;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import rd5.t0;
import rd5.u0;
import s3.d0;
import s3.e0;
import s3.j0;

/* loaded from: classes9.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Service f432789a;

    /* renamed from: b, reason: collision with root package name */
    public int f432790b;

    /* renamed from: c, reason: collision with root package name */
    public final g f432791c;

    public c(Service context) {
        o.g(context, "context");
        this.f432789a = context;
        this.f432791c = h.a(new a(this));
        TingNotificationReceiver tingNotificationReceiver = new TingNotificationReceiver();
        if (eo.h.a(33)) {
            a3.f181960a.registerReceiver(tingNotificationReceiver, new IntentFilter("com.tencent.mm.TingNotification"));
        } else {
            a3.f181960a.registerReceiver(tingNotificationReceiver, new IntentFilter("com.tencent.mm.TingNotification"), 2);
        }
    }

    public final void a() {
        try {
            m2.j("MicroMsg.TingNotificationManager", "cancel", null);
            ((NotificationManager) ((n) this.f432791c).getValue()).cancel(8210);
            this.f432789a.stopForeground(true);
        } catch (Exception e16) {
            m2.s("MicroMsg.TingNotificationManager", "cancel failed " + e16.getMessage(), null);
        }
    }

    public final PendingIntent b(int i16) {
        Service service = this.f432789a;
        Intent intent = new Intent(service, (Class<?>) TingBroadcastReceiver.class);
        intent.putExtra("com.tencent.mm.ting.ActionCode", i16);
        PendingIntent broadcast = PendingIntent.getBroadcast(service, i16, intent, 201326592);
        o.f(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    public final void c(kb0 tingItem, int i16, String title, String description, Bitmap bitmap, MediaSessionCompat$Token sessionToken) throws Resources.NotFoundException {
        PendingIntent activity;
        o.g(tingItem, "tingItem");
        o.g(title, "title");
        o.g(description, "description");
        o.g(sessionToken, "sessionToken");
        if (i16 == 0 || i16 == 1) {
            m2.j("MicroMsg.TingNotificationManager", "updateSystemNotification state = " + i16 + ", just cancel", null);
            a();
            return;
        }
        String packageName = this.f432789a.getPackageName();
        o.f(packageName, "getPackageName(...)");
        j0 j0Var = new j0(this.f432789a, packageName);
        j0Var.B.icon = R.drawable.c7v;
        j0Var.f351610t = -1;
        j0Var.h(2, true);
        j0Var.f351600j = 2;
        j0Var.e(false);
        j0Var.C = true;
        j0Var.g(title);
        j0Var.f(description);
        if (bitmap != null) {
            j0Var.j(bitmap);
        }
        f fVar = (f) ((j) n0.c(j.class));
        Service service = this.f432789a;
        if (fVar.ya(service)) {
            int i17 = TingNotificationReceiver.f164730a;
            Intent intent = new Intent("com.tencent.mm.TingNotification");
            intent.putExtra("type", "open_player");
            activity = PendingIntent.getBroadcast(service, 1, intent, g0.a(134217728));
            o.d(activity);
        } else {
            Intent intent2 = new Intent(service, (Class<?>) TingNotificationProxy.class);
            intent2.putExtra("com.tent.mm.ting.NonPlayAppId", "ting");
            activity = PendingIntent.getActivity(service, 52, intent2, g0.a(134217728));
            o.f(activity, "getActivity(...)");
        }
        j0Var.f351597g = activity;
        int i18 = Build.VERSION.SDK_INT;
        PendingIntent pendingIntentB = b(1);
        Service service2 = this.f432789a;
        j0Var.b(new d0(IconCompat.d(service2, R.drawable.c6p), service2.getString(R.string.f48421h51), pendingIntentB).a());
        if (i16 == 3) {
            e0 e0VarA = new d0(IconCompat.d(service2, R.drawable.c6n), service2.getString(R.string.h4z), b(2)).a();
            if (this.f432790b != i16) {
                m2.j("MicroMsg.TingNotificationManager", "setupNotificationAction actionCode = 2, title = " + ((Object) e0VarA.f351573i), null);
            }
            j0Var.b(e0VarA);
        } else {
            e0 e0VarA2 = new d0(IconCompat.d(service2, R.drawable.c6o), service2.getString(R.string.f48420h50), b(4)).a();
            if (this.f432790b != i16) {
                m2.j("MicroMsg.TingNotificationManager", "setupNotificationAction actionCode = 4, title = " + ((Object) e0VarA2.f351573i), null);
            }
            j0Var.b(e0VarA2);
        }
        j0Var.b(new d0(IconCompat.d(service2, R.drawable.c6m), service2.getString(R.string.h4y), b(3)).a());
        w4.b bVar = new w4.b();
        bVar.f388869c = sessionToken;
        bVar.f388868b = new int[]{0, 1, 2};
        j0Var.l(bVar);
        if (i18 >= 26) {
            String packageName2 = this.f432789a.getPackageName();
            o.f(packageName2, "getPackageName(...)");
            j0Var.f351614x = packageName2;
            NotificationManager notificationManager = (NotificationManager) ((n) this.f432791c).getValue();
            String packageName3 = this.f432789a.getPackageName();
            o.f(packageName3, "getPackageName(...)");
            if (notificationManager.getNotificationChannel(packageName3) == null) {
                String packageName4 = this.f432789a.getPackageName();
                o.f(packageName4, "getPackageName(...)");
                String string = this.f432789a.getString(R.string.m_v);
                o.f(string, "getString(...)");
                NotificationChannel notificationChannel = new NotificationChannel(packageName4, string, 2);
                String string2 = this.f432789a.getString(R.string.m_u);
                o.f(string2, "getString(...)");
                notificationChannel.setDescription(string2);
                ((NotificationManager) ((n) this.f432791c).getValue()).createNotificationChannel(notificationChannel);
            }
        }
        if (i16 == 2) {
            j0Var.h(2, false);
            u0 u0Var = t0.f344539d;
            b bVar2 = new b(this);
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            t0Var.z(bVar2, 20L, false);
        }
        Notification notificationC = j0Var.c();
        o.f(notificationC, "build(...)");
        if (i16 != 2) {
            if (i18 >= 30) {
                this.f432789a.startForeground(8210, notificationC, 2);
            } else {
                this.f432789a.startForeground(8210, notificationC);
            }
        }
        ((NotificationManager) ((n) this.f432791c).getValue()).notify(8210, notificationC);
        this.f432790b = i16;
    }
}
