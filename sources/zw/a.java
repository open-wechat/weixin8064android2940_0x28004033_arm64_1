package zw;

import com.tencent.mm.pluginsdk.ui.applet.ContactListExpandPreference;
import com.tencent.mm.storage.d3;
import xp4.t1;

/* loaded from: classes7.dex */
public abstract class a {
    public static String a(ContactListExpandPreference contactListExpandPreference, int i16) {
        f fVar = contactListExpandPreference.L;
        if (fVar == null) {
            return "";
        }
        t1 t1Var = (t1) fVar;
        return t1Var.f426119f.g(i16) ? ((d3) t1Var.f426119f.getItem(i16)).S0() : "";
    }

    public static String b(ContactListExpandPreference contactListExpandPreference, int i16) {
        f fVar = contactListExpandPreference.L;
        if (fVar == null) {
            return "";
        }
        t1 t1Var = (t1) fVar;
        return t1Var.f426119f.g(i16) ? ((d3) t1Var.f426119f.getItem(i16)).F0() : "";
    }

    public static String c(ContactListExpandPreference contactListExpandPreference, int i16) {
        f fVar = contactListExpandPreference.L;
        if (fVar == null) {
            return "";
        }
        t1 t1Var = (t1) fVar;
        return t1Var.f426119f.g(i16) ? ((d3) t1Var.f426119f.getItem(i16)).h1() : "";
    }
}
