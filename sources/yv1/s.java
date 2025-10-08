package yv1;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.exdevice.service.ExDeviceService;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.k2;

/* loaded from: classes9.dex */
public abstract class s {
    public static boolean a(Context context) {
        if (k2.c(context)) {
            m2.j("MicroMsg.exdevice.ExDeviceServiceHelper", "fully exited, no need to start service", null);
            return false;
        }
        Intent intent = new Intent(context, (Class<?>) ExDeviceService.class);
        intent.setFlags(268435456);
        gu4.f0.e(intent, "exdevice", true, oq4.l.e("exdevice"));
        return true;
    }
}
