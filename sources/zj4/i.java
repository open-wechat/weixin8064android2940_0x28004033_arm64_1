package zj4;

import android.content.DialogInterface;
import android.view.KeyEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class i implements DialogInterface.OnKeyListener {

    /* renamed from: d */
    public final /* synthetic */ dk4.b f445328d;

    /* renamed from: e */
    public final /* synthetic */ p f445329e;

    public i(dk4.b bVar, p pVar) {
        this.f445328d = bVar;
        this.f445329e = pVar;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i16, KeyEvent keyEvent) {
        StringBuilder sb6 = new StringBuilder("browserChooseDialog keyCode: ");
        sb6.append(i16);
        sb6.append(", event: ");
        sb6.append(keyEvent != null ? Integer.valueOf(keyEvent.getAction()) : null);
        m2.j("MicroMsg.BrowserChooseController", sb6.toString(), null);
        if (i16 != 4) {
            return false;
        }
        this.f445328d.setOnDismissListener(new h(this.f445329e));
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        return true;
    }
}
