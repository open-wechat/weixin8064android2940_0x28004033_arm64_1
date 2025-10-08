package zv2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.GetUnreadGameMsgCountEvent;
import com.tencent.mm.game.report.l;
import com.tencent.mm.plugin.game.luggage.page.u;
import com.tencent.mm.plugin.game.luggage.page.x0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.gk;
import dl.vg;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import rd5.t0;
import u3.j;
import zv2.b;

/* loaded from: classes6.dex */
public final class f extends u {

    /* renamed from: w1, reason: collision with root package name */
    public static final /* synthetic */ int f447635w1 = 0;
    public final x0 V;
    public final Bundle W;

    /* renamed from: l1, reason: collision with root package name */
    public boolean f447636l1;

    /* renamed from: p0, reason: collision with root package name */
    public ImageView f447637p0;

    /* renamed from: p1, reason: collision with root package name */
    public int f447638p1;

    /* renamed from: q1, reason: collision with root package name */
    public boolean f447639q1;

    /* renamed from: r1, reason: collision with root package name */
    public int f447640r1;

    /* renamed from: s1, reason: collision with root package name */
    public boolean f447641s1;

    /* renamed from: t1, reason: collision with root package name */
    public boolean f447642t1;

    /* renamed from: u1, reason: collision with root package name */
    public String f447643u1;

    /* renamed from: v1, reason: collision with root package name */
    public final IListener f447644v1;

    /* renamed from: x0, reason: collision with root package name */
    public TextView f447645x0;

    /* renamed from: y0, reason: collision with root package name */
    public final ArrayList f447646y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(x0 page, Bundle params) {
        super(page);
        o.g(page, "page");
        o.g(params, "params");
        this.V = page;
        this.W = params;
        this.f447646y0 = new ArrayList();
        final b0 b0Var = b0.f50648d;
        this.f447644v1 = new IListener<GetUnreadGameMsgCountEvent>(b0Var) { // from class: com.tencent.mm.plugin.game.ui.web.GameWebSettingActionBar$getUnreadGameMsgListener$1
            {
                this.__eventId = 98332773;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                GetUnreadGameMsgCountEvent event = (GetUnreadGameMsgCountEvent) iEvent;
                o.g(event, "event");
                vg vgVar = event.f51766g;
                int i16 = vgVar.f214354a;
                int i17 = vgVar.f214356c;
                int i18 = vgVar.f214355b;
                boolean z16 = vgVar.f214357d;
                ((t0) t0.f344539d).B(new b(this.f133384d, i16, i18, i17, z16));
                return false;
            }
        };
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.u, com.tencent.mm.plugin.webview.luggage.y1
    public void d() {
        super.d();
        this.f447644v1.dead();
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.u, com.tencent.mm.plugin.webview.luggage.y1
    public void e(boolean z16) {
        int iA;
        super.e(z16);
        for (ImageView imageView : this.f447646y0) {
            Drawable drawable = imageView.getDrawable();
            if (drawable != null) {
                if (z16) {
                    Context context = getContext();
                    Object obj = j.f369215a;
                    iA = u3.f.a(context, R.color.aaz);
                } else {
                    Context context2 = getContext();
                    Object obj2 = j.f369215a;
                    iA = u3.f.a(context2, R.color.f35554f7);
                }
                gk.f(drawable, iA);
                imageView.setImageDrawable(drawable);
            }
        }
    }

    public final IListener<?> getGetUnreadGameMsgListener() {
        return this.f447644v1;
    }

    public final x0 getPage() {
        return this.V;
    }

    public final Bundle getParams() {
        return this.W;
    }

    public final void m(ImageView imageView, int i16) {
        Context context = getContext();
        Object obj = j.f369215a;
        Drawable drawableB = u3.e.b(context, i16);
        if (drawableB != null) {
            gk.f(drawableB, u3.f.a(getContext(), R.color.f35552f5));
            imageView.setImageDrawable(drawableB);
        }
    }

    public final long n(Uri uri, String str) {
        try {
            return Long.parseLong(uri.getQueryParameter(str));
        } catch (NumberFormatException unused) {
            m2.e("GameWebSettingActionBar", "gamelog parse long error key = " + str + " uri = " + uri, null);
            return 0L;
        }
    }

    public final void o(boolean z16, String str) throws JSONException {
        if (str == null) {
            str = this.W.getString("game_tab_key");
        }
        HashMap map = new HashMap();
        map.put("isred", this.f447639q1 ? "1" : "2");
        map.put("TotalNum", String.valueOf(this.f447640r1));
        map.put(WxaLiteAppInfo.KEY_PAGE, String.valueOf(str));
        Context context = getContext();
        int i16 = z16 ? 6 : 1;
        l.c(context, 37, 3701, z16 ? 1 : 0, i16, this.f447638p1, l.b(map));
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.u, com.tencent.mm.plugin.webview.luggage.y1, android.view.View
    public void setAlpha(float f16) throws Resources.NotFoundException {
        super.setAlpha(f16);
        if (f16 == 0.0f) {
            f16 = 1.0f;
        }
        if (f16 < 0.0f || f16 > 1.0f) {
            return;
        }
        int i16 = (int) (f16 * 255);
        Iterator it = this.f447646y0.iterator();
        while (it.hasNext()) {
            ((ImageView) it.next()).setImageAlpha(i16);
        }
    }
}
