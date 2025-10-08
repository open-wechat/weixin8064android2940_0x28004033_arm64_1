package yf3;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.profile.ui.ContactInfoUI;

/* loaded from: classes3.dex */
public class a1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactInfoUI f435364d;

    public a1(ContactInfoUI contactInfoUI) {
        this.f435364d = contactInfoUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = this.f435364d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
