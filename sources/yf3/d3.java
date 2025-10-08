package yf3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class d3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ContactMoreInfoUI f435477d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(ContactMoreInfoUI contactMoreInfoUI) {
        super(2);
        this.f435477d = contactMoreInfoUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String str;
        bg3.c item = (bg3.c) obj;
        com.tencent.mm.storage.d3 contact = (com.tencent.mm.storage.d3) obj2;
        kotlin.jvm.internal.o.g(item, "$this$item");
        kotlin.jvm.internal.o.g(contact, "contact");
        int i16 = ContactMoreInfoUI.A;
        ContactMoreInfoUI contactMoreInfoUI = this.f435477d;
        contactMoreInfoUI.getClass();
        String strOptString = null;
        if (kotlin.jvm.internal.o.b(nt0.w1.s(), contact.h1())) {
            Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_PROFILE_WEIDIANINFO_STRING, null);
            str = objM instanceof String ? (String) objM : null;
        } else {
            str = contact.f248420w1;
        }
        if (str != null && !com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                contactMoreInfoUI.f144945y = jSONObject.optString("ShopUrl");
                strOptString = jSONObject.optString("ShopName");
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ContactMoreInfoUI", e16, "", new Object[0]);
            }
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(contactMoreInfoUI.f144945y)) {
            item.f15681g = strOptString;
            item.f15685n = Integer.valueOf(contactMoreInfoUI.getResources().getColor(R.color.a1u));
            item.f15691t = new v3(contactMoreInfoUI);
        }
        return oh5.f0.f319900a;
    }
}
