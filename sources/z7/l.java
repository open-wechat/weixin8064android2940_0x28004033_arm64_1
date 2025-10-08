package z7;

import android.content.Context;
import android.content.res.Configuration;
import android.view.OrientationEventListener;
import android.view.WindowManager;
import com.tencent.wxmm.v2helper;

/* loaded from: classes14.dex */
public class l extends OrientationEventListener {

    /* renamed from: a */
    public final /* synthetic */ n f442262a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(n nVar, Context context, int i16) {
        super(context, i16);
        this.f442262a = nVar;
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i16) {
        h hVar = h.Unknown;
        n nVar = this.f442262a;
        if (i16 == -1) {
            nVar.getClass();
        } else {
            int i17 = i16 + 45;
            Context context = nVar.f442267a;
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            Configuration configuration = context.getResources().getConfiguration();
            int rotation = windowManager.getDefaultDisplay().getRotation();
            if (((((rotation == 0 || rotation == 2) && configuration.orientation == 2) || ((rotation == 1 || rotation == 3) && configuration.orientation == 1)) ? (char) 2 : (char) 1) == 2) {
                i17 += 90;
            }
            int i18 = (i17 % v2helper.VOIP_ENC_HEIGHT_LV1) / 90;
            if (i18 == 0) {
                hVar = h.PortraitUp;
            } else if (i18 == 1) {
                hVar = h.LandscapeRight;
            } else if (i18 == 2) {
                hVar = h.PortraitDown;
            } else if (i18 == 3) {
                hVar = h.LandscapeLeft;
            }
        }
        if (hVar.equals(nVar.f442271e)) {
            return;
        }
        nVar.f442271e = hVar;
        nVar.f442268b.a(hVar);
    }
}
