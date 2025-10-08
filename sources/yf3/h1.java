package yf3;

import android.util.ArrayMap;
import com.tencent.mm.plugin.profile.ui.ContactInfoUI;
import java.util.Map;
import tq1.a;

/* loaded from: classes7.dex */
public class h1 implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ContactInfoUI f435599a;

    public h1(ContactInfoUI contactInfoUI) {
        this.f435599a = contactInfoUI;
    }

    @Override // tq1.a
    public Map b(String str) {
        ContactInfoUI contactInfoUI = this.f435599a;
        if (contactInfoUI.f144916o == null) {
            return null;
        }
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("page_type", Integer.valueOf(contactInfoUI.f144916o.o2() ? 0 : !contactInfoUI.f144916o.u2() ? com.tencent.mm.storage.d3.d4(contactInfoUI.f144916o.h1()) ? 1 : 2 : contactInfoUI.f144916o.u2() ? com.tencent.mm.storage.d3.d4(contactInfoUI.f144916o.h1()) ? 3 : 4 : -1));
        return arrayMap;
    }
}
