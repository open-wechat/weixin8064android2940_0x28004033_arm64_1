package zj4;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class q implements PendingIntent.OnFinished {

    /* renamed from: a, reason: collision with root package name */
    public static final q f445345a = new q();

    @Override // android.app.PendingIntent.OnFinished
    public final void onSendFinished(PendingIntent pendingIntent, Intent intent, int i16, String str, Bundle bundle) {
        m2.j("MicroMsg.BrowserChooseDialogHelper", "onSendFinished resultCode: %d, , resultData: %s", Integer.valueOf(i16), str);
    }
}
