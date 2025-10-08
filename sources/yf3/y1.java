package yf3;

import android.content.Intent;
import com.tencent.mm.plugin.profile.ui.CommonChatroomInfoUI;
import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;
import di5.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class y1 extends kotlin.jvm.internal.q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f436087d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ContactMoreInfoUI f436088e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.d3 f436089f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(int i16, ContactMoreInfoUI contactMoreInfoUI, com.tencent.mm.storage.d3 d3Var) {
        super(0);
        this.f436087d = i16;
        this.f436088e = contactMoreInfoUI;
        this.f436089f = d3Var;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = this.f436087d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSReportApiLogic", "reportCommonChatroom: %d %d", 14731, Integer.valueOf(i16));
        ql3.f.INSTANCE.c(14731, Integer.valueOf(i16));
        if (i16 > 0) {
            ContactMoreInfoUI contactMoreInfoUI = this.f436088e;
            com.tencent.mm.plugin.profile.l1.fa(contactMoreInfoUI.getIntent(), 44, 1, this.f436089f.h1());
            Intent intent = new Intent(contactMoreInfoUI, (Class<?>) CommonChatroomInfoUI.class);
            intent.putExtra("Select_Talker_Name", contactMoreInfoUI.f144929f);
            ContactMoreInfoUI contactMoreInfoUI2 = this.f436088e;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(contactMoreInfoUI2, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/ContactMoreInfoUI$initCommonChatroom$1$1", "invoke", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            contactMoreInfoUI2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(contactMoreInfoUI2, "com/tencent/mm/plugin/profile/ui/ContactMoreInfoUI$initCommonChatroom$1$1", "invoke", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        return oh5.f0.f319900a;
    }
}
