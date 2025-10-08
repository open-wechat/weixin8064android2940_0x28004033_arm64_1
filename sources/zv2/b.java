package zv2;

import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.tb;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f447623d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f447624e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f447625f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f447626g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f447627h;

    public b(f fVar, int i16, int i17, int i18, boolean z16) {
        this.f447623d = fVar;
        this.f447624e = i16;
        this.f447625f = i17;
        this.f447626g = i18;
        this.f447627h = z16;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        ImageView imageView;
        int i16 = f.f447635w1;
        f fVar = this.f447623d;
        fVar.getClass();
        int i17 = this.f447624e;
        Integer numValueOf = Integer.valueOf(i17);
        int i18 = this.f447625f;
        Integer numValueOf2 = Integer.valueOf(i18);
        int i19 = this.f447626g;
        Integer numValueOf3 = Integer.valueOf(i19);
        boolean z16 = this.f447627h;
        m2.j("GameWebSettingActionBar", "get chat unread count: %d,  notifyUnreadCount:%d,gameLifeUnreadCount:%d, hasChatRoomUnreadMsg:%b", numValueOf, numValueOf2, numValueOf3, Boolean.valueOf(z16));
        int i26 = i17 + i19;
        boolean z17 = i26 + i18 > 0 || z16;
        if (z17) {
            TextView textView = fVar.f447645x0;
            if (textView != null) {
                textView.setVisibility(0);
            }
            ImageView imageView2 = fVar.f447637p0;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            if (i26 > 0) {
                ImageView imageView3 = fVar.f447637p0;
                if (imageView3 != null) {
                    imageView3.setVisibility(8);
                }
                TextView textView2 = fVar.f447645x0;
                if (textView2 != null) {
                    if (i26 >= 100) {
                        textView2.setText("99+");
                        textView2.setBackgroundResource(tb.b(fVar.getContext(), i26));
                        textView2.setTextSize(0, is4.a.f(fVar.getContext(), R.dimen.f36452bc) * is4.a.m(fVar.getContext()));
                        textView2.setVisibility(0);
                    } else {
                        textView2.setText(String.valueOf(i26));
                        textView2.setBackgroundResource(tb.b(fVar.getContext(), i26));
                        textView2.setTextSize(0, is4.a.f(fVar.getContext(), R.dimen.f36452bc) * is4.a.m(fVar.getContext()));
                        textView2.setVisibility(0);
                    }
                }
            } else {
                TextView textView3 = fVar.f447645x0;
                if (textView3 != null) {
                    textView3.setVisibility(8);
                }
                if ((z17 || i18 > 0) && (imageView = fVar.f447637p0) != null) {
                    imageView.setVisibility(0);
                }
            }
        } else {
            TextView textView4 = fVar.f447645x0;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            ImageView imageView4 = fVar.f447637p0;
            if (imageView4 != null) {
                imageView4.setVisibility(8);
            }
        }
        if (fVar.f447642t1) {
            return;
        }
        fVar.f447639q1 = z17;
        fVar.f447640r1 = i17 + i18 + i19;
        fVar.f447642t1 = true;
        if (!fVar.f447641s1 || fVar.f447636l1) {
            return;
        }
        fVar.f447636l1 = true;
        fVar.o(false, fVar.f447643u1);
    }
}
