package yf3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.TalkRoomServerEvent;
import com.tencent.mm.autogen.events.VoipCheckIsDeviceUsingEvent;
import com.tencent.mm.plugin.profile.ui.NormalUserFooterPreference;
import com.tencent.mm.ui.MMActivity;
import dl.v00;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class w8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a9 f436050d;

    public w8(a9 a9Var) {
        this.f436050d = a9Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$BaseHandler$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a9 a9Var = this.f436050d;
        a9Var.getClass();
        VoipCheckIsDeviceUsingEvent voipCheckIsDeviceUsingEvent = new VoipCheckIsDeviceUsingEvent();
        voipCheckIsDeviceUsingEvent.e();
        NormalUserFooterPreference normalUserFooterPreference = a9Var.f435374e;
        String strH1 = normalUserFooterPreference.K.h1();
        v00 v00Var = voipCheckIsDeviceUsingEvent.f52284g;
        boolean zEquals = strH1.equals(v00Var.f214314d);
        MMActivity mMActivity = normalUserFooterPreference.C1;
        if (!zEquals && (v00Var.f214312b || v00Var.f214313c)) {
            co.a.makeText(mMActivity.getContext(), v00Var.f214311a ? R.string.aqg : R.string.aqh, 0).show();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NormalUserFooterPreference", "voip is running, can't do this", null);
        } else if (!gp.b.v(mMActivity) && !gp.b.e(mMActivity)) {
            TalkRoomServerEvent talkRoomServerEvent = new TalkRoomServerEvent();
            talkRoomServerEvent.f52222g.f213549a = true;
            talkRoomServerEvent.e();
            if (com.tencent.mm.sdk.platformtools.x8.K0(talkRoomServerEvent.f52223h.f213620a)) {
                a9Var.l();
            } else {
                tw4.e1.z(mMActivity, mMActivity.getString(R.string.joc), "", mMActivity.getString(R.string.f46478x1), mMActivity.getString(R.string.f46319sg), new g8(a9Var), new h8(a9Var));
            }
        }
        com.tencent.mm.plugin.profile.l1.fa(a9Var.f435374e.C1.getIntent(), 5, 1, a9Var.f435374e.K.h1());
        a.h(this, "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$BaseHandler$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
