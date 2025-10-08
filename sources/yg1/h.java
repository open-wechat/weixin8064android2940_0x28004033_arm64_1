package yg1;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import nt0.w6;
import nt0.y7;
import r53.i3;
import rg0.j1;
import vr.z1;
import xu4.a0;

/* loaded from: classes.dex */
public final class h implements y7 {

    /* renamed from: b */
    public static final HashMap f436605b = new HashMap();

    /* renamed from: a */
    public final HashMap f436606a = new HashMap();

    public h() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Cursor cursorA = ((a0) ((u1) ((i3) j1.s(i3.class))).fa().f183662d).a("select username from rcontact", null, 0);
        try {
            int columnIndex = cursorA.getColumnIndex(d4.COL_USERNAME);
            while (cursorA.moveToNext()) {
                HashMap map = this.f436606a;
                String string = cursorA.getString(columnIndex);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                map.put(string, g.f436604d);
            }
            ai5.b.a(cursorA, null);
            m2.j("GetContactHelper", "init size of contactHasGotten is " + this.f436606a.size(), null);
        } finally {
        }
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) {
        if (str == null || str.length() == 0) {
            m2.e("GetContactHelper", "getContactCallBack return a empty username", null);
            return;
        }
        HashMap map = f436605b;
        if (!z16) {
            m2.s("GetContactHelper", "getContactCallBack failed.", null);
            Integer num = (Integer) map.get(str);
            if (num == null) {
                num = 0;
            }
            map.put(str, Integer.valueOf(num.intValue() + 1));
            return;
        }
        HashMap map2 = this.f436606a;
        di5.a aVar = (di5.a) map2.get(str);
        if (aVar != null) {
            aVar.invoke();
        }
        map2.put(str, g.f436604d);
        map.remove(str);
    }

    public final void b(String username, di5.a cb6) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cb6, "cb");
        HashMap map = this.f436606a;
        di5.a aVar = (di5.a) map.get(username);
        if (kotlin.jvm.internal.o.b(aVar, g.f436604d)) {
            cb6.invoke();
            return;
        }
        if (aVar == null) {
            Integer num = (Integer) f436605b.get(username);
            if (num == null) {
                num = 0;
            }
            if (num.intValue() < 3) {
                map.put(username, cb6);
                ((w6) ((su0.p) ((z1) n0.c(z1.class))).aa()).a(username, null, this);
            } else {
                m2.s("GetContactHelper", "Skip getContact of " + username + ", because 3 attempts to get contact failed.", null);
            }
        }
    }

    public final boolean c(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        return kotlin.jvm.internal.o.b(this.f436606a.get(username), g.f436604d);
    }
}
