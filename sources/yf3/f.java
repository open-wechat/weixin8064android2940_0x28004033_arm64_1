package yf3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.profile.ui.AddDescriptionUI;

/* loaded from: classes.dex */
public class f implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AddDescriptionUI f435528d;

    public f(AddDescriptionUI addDescriptionUI) {
        this.f435528d = addDescriptionUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        AddDescriptionUI addDescriptionUI = this.f435528d;
        addDescriptionUI.f144898u.clear();
        addDescriptionUI.f144898u.addAll(addDescriptionUI.f144897t);
        addDescriptionUI.Q6();
        addDescriptionUI.finish();
    }
}
