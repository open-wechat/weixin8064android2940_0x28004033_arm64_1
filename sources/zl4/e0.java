package zl4;

import android.R;
import android.os.Bundle;
import com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pl4.i f446203d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f446204e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f446205f;

    public e0(f0 f0Var, pl4.i iVar, Bundle bundle) {
        this.f446205f = f0Var;
        this.f446203d = iVar;
        this.f446204e = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        f0 f0Var = this.f446205f;
        WXRTEditText wXRTEditText = f0Var.f446206f;
        pl4.i iVar = this.f446203d;
        wXRTEditText.setRichTextEditing(iVar.f328407s);
        f0Var.f446206f.v();
        WXRTEditText wXRTEditText2 = f0Var.f446206f;
        synchronized (wXRTEditText2) {
            wXRTEditText2.f177924w = true;
        }
        WXRTEditText wXRTEditText3 = f0Var.f446206f;
        x90.r rVar = com.tencent.mm.pluginsdk.ui.span.a0.f180720c;
        int i16 = f0Var.f446193d.f365683q;
        com.tencent.mm.pluginsdk.ui.span.a0.q(wXRTEditText3, this.f446204e, rVar, i16 == 2 ? 9 : i16 == 1 ? 8 : 0);
        WXRTEditText wXRTEditText4 = f0Var.f446206f;
        synchronized (wXRTEditText4) {
            wXRTEditText4.f177924w = false;
        }
        f0Var.f446206f.B();
        if (iVar.f328356b) {
            int i17 = iVar.f328357c;
            if (i17 == -1 || i17 >= f0Var.f446206f.getText().toString().length()) {
                WXRTEditText wXRTEditText5 = f0Var.f446206f;
                wXRTEditText5.setSelection(wXRTEditText5.getText().toString().length());
            } else {
                f0Var.f446206f.setSelection(iVar.f328357c);
            }
            f0Var.f446206f.requestFocus();
            x3.i(new d0(this), 500L);
        } else if (f0Var.f446206f.hasFocus()) {
            f0Var.f446206f.clearFocus();
        }
        if (iVar.f328364j) {
            iVar.f328364j = false;
            WXRTEditText wXRTEditText6 = f0Var.f446206f;
            wXRTEditText6.E = true;
            wXRTEditText6.onTextContextMenuItem(R.id.paste);
        }
    }
}
