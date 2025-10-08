package z85;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.RemoteViews;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.voip.widget.VoipNewForegroundService;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import ed3.g;
import eo.h;
import g70.f;
import h70.j;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import nt0.x1;
import oh5.f0;
import p53.u0;
import pp4.u;
import r53.i3;
import rg0.j1;
import rt.c0;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f442851b;

    /* renamed from: c, reason: collision with root package name */
    public static int f442852c;

    /* renamed from: d, reason: collision with root package name */
    public static Intent f442853d;

    /* renamed from: e, reason: collision with root package name */
    public static long f442854e;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f442855f;

    /* renamed from: a, reason: collision with root package name */
    public static final b f442850a = new b();

    /* renamed from: g, reason: collision with root package name */
    public static final a f442856g = new a();

    public final void a() {
        m2.j("MicroMsg.VoIPMPVoIPNotificationHelper", "cancelNotify: ", null);
        f442855f = false;
        ((x) g.f220516a).f(41);
        f442856g.dead();
    }

    public final RemoteViews b(String str, boolean z16, boolean z17) throws Resources.NotFoundException {
        RemoteViews remoteViews;
        String string = a3.f181964e.getString(z16 ? R.string.f49214kc3 : R.string.f49213kc2);
        o.f(string, "getString(...)");
        if (!ho.b.a()) {
            if (!h.c(31) || a3.f181960a.getApplicationInfo().targetSdkVersion < 31) {
                remoteViews = new RemoteViews(a3.f181961b, R.layout.d4p);
                remoteViews.setTextViewText(R.id.pjm, a3.f181964e.getString(R.string.f46466wp));
                remoteViews.setTextViewText(R.id.kfu, string);
            } else if (z17) {
                remoteViews = new RemoteViews(a3.f181961b, R.layout.f45587ed1);
                remoteViews.setTextViewText(R.id.kfu, string);
            } else {
                remoteViews = new RemoteViews(a3.f181961b, R.layout.f45586ed0);
                remoteViews.setTextViewText(R.id.pjm, a3.f181964e.getString(R.string.f46466wp));
                remoteViews.setTextViewText(R.id.kfu, string);
            }
            return remoteViews;
        }
        RemoteViews remoteViews2 = new RemoteViews(a3.f181961b, R.layout.d4o);
        u0 u0Var = (u0) n0.c(u0.class);
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
        String strH1 = d3VarN != null ? d3VarN.h1() : null;
        ((o53.a) u0Var).getClass();
        String strC = x1.c(strH1);
        ((w) ((c0) n0.c(c0.class))).getClass();
        Bitmap bitmapB = com.tencent.mm.modelavatar.g.b(str, false, 20, null);
        remoteViews2.setTextViewText(R.id.f42515kg0, strC);
        remoteViews2.setTextViewText(R.id.kg7, string);
        remoteViews2.setImageViewBitmap(R.id.kfq, bitmapB);
        remoteViews2.setImageViewResource(R.id.pjk, R.drawable.btt);
        remoteViews2.setImageViewResource(R.id.kfv, z16 ? R.drawable.btp : R.drawable.btq);
        return remoteViews2;
    }

    public final void c(boolean z16) {
        String string;
        Bundle extras;
        Bundle extras2;
        Bundle extras3;
        Intent intent = f442853d;
        if (intent == null) {
            m2.e("MicroMsg.VoIPMPVoIPNotificationHelper", "refreshService: serviceIntent is null", null);
            return;
        }
        if (intent == null || (extras3 = intent.getExtras()) == null || (string = extras3.getString("Voip_User")) == null) {
            string = "";
        }
        Intent intent2 = f442853d;
        boolean z17 = false;
        boolean z18 = (intent2 == null || (extras2 = intent2.getExtras()) == null) ? false : extras2.getBoolean("Voip_VideoCall", false);
        Intent intent3 = f442853d;
        if (intent3 != null && (extras = intent3.getExtras()) != null) {
            z17 = extras.getBoolean("Voip_CallInMulti", false);
        }
        d(string, z18, z17, z16);
    }

    public final void d(String username, boolean z16, boolean z17, boolean z18) {
        Object objM311constructorimpl;
        Object objM311constructorimpl2;
        String string;
        Bundle extras;
        Bundle extras2;
        o.g(username, "username");
        m2.o("MicroMsg.VoIPMPVoIPNotificationHelper", "startFGS isBindVoIPForegroundService " + f442851b + " username\uff1a" + username + " videoCall:" + z16, new Object[0]);
        if (h.c(26)) {
            if (f442851b) {
                Intent intent = f442853d;
                if (intent == null || (extras2 = intent.getExtras()) == null || (string = extras2.getString("Voip_User")) == null) {
                    string = "";
                }
                Intent intent2 = f442853d;
                if (!((o.b(string, username) && z16 == ((intent2 == null || (extras = intent2.getExtras()) == null) ? false : extras.getBoolean("Voip_VideoCall", false)) && f442853d != null) ? false : true) && !z18) {
                    return;
                }
            }
            Intent intent3 = new Intent(a3.f181960a, (Class<?>) VoipNewForegroundService.class);
            intent3.putExtra("Voip_User", username);
            intent3.putExtra("Voip_VideoCall", z16);
            intent3.putExtra("is_ilink_voip", true);
            intent3.putExtra("Voip_CallInMulti", z17);
            f442853d = intent3;
            if (z16) {
                ((f) ((j) n0.c(j.class))).getClass();
                if (!u.h(a3.f181960a, "android.permission.CAMERA", "android.permission.RECORD_AUDIO")) {
                    return;
                }
            }
            if (!z16) {
                ((f) ((j) n0.c(j.class))).getClass();
                if (!u.h(a3.f181960a, "android.permission.RECORD_AUDIO")) {
                    return;
                }
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                a3.f181960a.startService(intent3);
                f442851b = true;
                objM311constructorimpl = Result.m311constructorimpl(Boolean.TRUE);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
            if (thM314exceptionOrNullimpl == null) {
                return;
            }
            m2.e("MicroMsg.VoIPMPVoIPNotificationHelper", "bindServiceIfNeed: startService err", thM314exceptionOrNullimpl);
            try {
                a3.f181960a.startForegroundService(intent3);
                f442851b = true;
                objM311constructorimpl2 = Result.m311constructorimpl(f0.f319900a);
            } catch (Throwable th7) {
                Result.Companion companion3 = Result.INSTANCE;
                objM311constructorimpl2 = Result.m311constructorimpl(ResultKt.createFailure(th7));
            }
            Throwable thM314exceptionOrNullimpl2 = Result.m314exceptionOrNullimpl(objM311constructorimpl2);
            if (thM314exceptionOrNullimpl2 != null) {
                m2.e("MicroMsg.VoIPMPVoIPNotificationHelper", "bindServiceIfNeed: startForegroundService err", thM314exceptionOrNullimpl2);
            }
            f442851b = false;
        }
    }
}
