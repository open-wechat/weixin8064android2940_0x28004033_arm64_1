package yf3;

import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;

/* loaded from: classes.dex */
public final class u3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ContactMoreInfoUI f435982d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(ContactMoreInfoUI contactMoreInfoUI) {
        super(1);
        this.f435982d = contactMoreInfoUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.plugin.profile.half_screen.d1[] savedFlags = (com.tencent.mm.plugin.profile.half_screen.d1[]) obj;
        kotlin.jvm.internal.o.g(savedFlags, "savedFlags");
        int length = savedFlags.length;
        boolean z16 = false;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                break;
            }
            if (savedFlags[i16] == com.tencent.mm.plugin.profile.half_screen.d1.f144668e) {
                z16 = true;
                break;
            }
            i16++;
        }
        if (z16) {
            this.f435982d.onResume();
        }
        return oh5.f0.f319900a;
    }
}
