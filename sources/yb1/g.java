package yb1;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f433591d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f433592e;

    public g(h hVar, Bundle bundle) {
        this.f433592e = hVar;
        this.f433591d = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        String string = this.f433591d.getString("delay_load_img_path");
        h hVar = this.f433592e;
        hVar.f433593a.setImageUrl(string);
        m2.j("MicroMsg.WxaShareMessageService", "onLoadImageFinishedAction(%s)", string);
        hVar.f433595c.da(hVar.f433594b, 0);
    }
}
