package yp3;

import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.p3;
import java.util.ArrayList;
import nt0.kc;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f438350a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f438351b;

    public final boolean a() {
        Boolean bool = f438351b;
        if (bool != null) {
            return bool.booleanValue();
        }
        Cursor cursorC = ((u1) ((i3) j1.s(i3.class))).ga().C(1, new ArrayList(), "*", true);
        kotlin.jvm.internal.o.f(cursorC, "getNecessaryCursorWithConversation(...)");
        while (cursorC.moveToNext()) {
            p3 p3Var = new p3();
            p3Var.convertFrom(cursorC);
            if (p3Var.F0() > kc.c()) {
                cursorC.close();
                vc5.g.c("MicroMsg.ChatMsgTimeFixer", "[getWrongConversation] collect wrong conversation: " + p3Var.l1() + ' ' + p3Var.F0());
                f438351b = Boolean.TRUE;
                return true;
            }
        }
        cursorC.close();
        f438351b = Boolean.FALSE;
        return false;
    }
}
