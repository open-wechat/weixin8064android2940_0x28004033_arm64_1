package yf3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.profile.ui.AddDescriptionUI;

/* loaded from: classes.dex */
public class e implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AddDescriptionUI f435501d;

    public e(AddDescriptionUI addDescriptionUI) {
        this.f435501d = addDescriptionUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        AddDescriptionUI.L6(this.f435501d, true);
    }
}
