package yy0;

import android.content.Context;
import android.media.RingtoneManager;
import android.net.Uri;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import java.io.File;

/* loaded from: classes10.dex */
public abstract class z0 {
    public static void a(Context context, String str, boolean z16) {
        Uri defaultUri = str == null ? RingtoneManager.getDefaultUri(2) : z16 ? com.tencent.mm.sdk.platformtools.i1.b(context, r6.j(new File(str))) : Uri.parse(str);
        sn.g gVar = new sn.g();
        try {
            gVar.setDataSource(context, defaultUri);
            gVar.setOnCompletionListener(new y0());
            if (nf1.f.ga(5) != 0) {
                if (nf1.f.sa()) {
                    int iGa = nf1.f.ga(8);
                    nf1.e eVar = nf1.f.f310832h;
                    int iF = eVar.b().f(8);
                    int iGa2 = nf1.f.ga(5);
                    if (iGa2 <= iF) {
                        iF = iGa2;
                    }
                    eVar.b().y(8, iF, 0);
                    gVar.setAudioStreamType(8);
                    gVar.setLooping(true);
                    gVar.prepare();
                    gVar.setLooping(false);
                    gVar.start();
                    eVar.b().y(8, iGa, 0);
                } else {
                    gVar.setAudioStreamType(5);
                    gVar.setLooping(true);
                    gVar.prepare();
                    gVar.setLooping(false);
                    gVar.start();
                }
            }
        } catch (Exception e16) {
            m2.n("MiroMsg.NotificationUtil", e16, "", new Object[0]);
        }
    }
}
