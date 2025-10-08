package yd4;

import android.graphics.drawable.Drawable;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.InputStream;
import java.net.URL;

/* loaded from: classes13.dex */
public class l extends de5.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f434994e;

    public l(n nVar) {
        this.f434994e = nVar;
    }

    @Override // de5.g
    public String getKey() {
        return "VOIPCS_netPic";
    }

    @Override // java.lang.Runnable
    public void run() {
        Drawable drawableCreateFromStream;
        n nVar = this.f434994e;
        try {
            drawableCreateFromStream = Drawable.createFromStream((InputStream) new URL(nVar.Q).getContent(), "urlDrawable");
        } catch (Exception unused) {
            m2.e("MicroMsg.voipcs.VoipCSViewManager", "parse Drawable faill!", null);
            drawableCreateFromStream = null;
        }
        nVar.R = drawableCreateFromStream;
        Message message = new Message();
        message.what = 12;
        nVar.f435016x.sendMessage(message);
        nVar.P.b();
    }
}
